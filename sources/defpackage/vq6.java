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
public final class vq6 extends ozd {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final cr6 e = new cr6(new kjf((byte) 20), new pl2((byte) 28));
    public final ArrayDeque f;

    public vq6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof tq6) {
                list.add(((tq6) obj).a);
            } else if (obj instanceof uq6) {
                C((uq6) obj, list, i);
            }
        }
    }

    public static int B(vo6 vo6Var) {
        etb etbVar;
        String str;
        vo6 vo6Var2 = (vo6) vo6Var.c;
        if (vo6Var2 instanceof v58) {
            vo6 vo6Var3 = (vo6) vo6Var2.c;
            if ((vo6Var3 instanceof etb) && (str = (etbVar = (etb) vo6Var3).g) != null) {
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
                        etbVar.g = str.substring(i);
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

    public static void C(uq6 uq6Var, List list, int i) {
        String lowerCase;
        String str;
        boolean z;
        TL_iv.RichText l;
        un5 un5Var = uq6Var.a;
        ArrayList arrayList = uq6Var.c;
        String str2 = un5Var.a;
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
                    Map map = un5Var.c;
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
                        boolean z2 = obj instanceof uq6;
                        if (z2) {
                            uq6 uq6Var2 = (uq6) obj;
                            if ("summary".equalsIgnoreCase(uq6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, uq6Var2.c);
                                String trim = sb.toString().trim();
                                if (trim.isEmpty()) {
                                    l = new TL_iv.textEmpty();
                                } else {
                                    l = zq6.l(trim);
                                }
                                pageblockdetails.title = l;
                            }
                        }
                        if (obj instanceof tq6) {
                            arrayList2.add(((tq6) obj).a);
                        } else if (z2) {
                            C((uq6) obj, arrayList2, i + 1);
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
            if (obj instanceof tq6) {
                TL_iv.PageBlock pageBlock = ((tq6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(zq6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(zq6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(zq6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof uq6) {
                w(sb, ((uq6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        List unmodifiableList;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            un5 un5Var = (un5) it.next();
            arrayList.add(un5Var);
            ArrayList arrayList2 = un5Var.f;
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
        for (TL_iv.RichText richText : zq6.p(zq6.n(sl0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override
    public final void b(p21 p21Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (vo6 vo6Var = (vo6) p21Var.c; vo6Var != null; vo6Var = (vo6) vo6Var.f) {
            if (vo6Var instanceof cd6) {
                int B = B(vo6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    boolean z = true;
                    tL_pageListItemText.checkbox = true;
                    if (B != 1) {
                        z = false;
                    }
                    tL_pageListItemText.checked = z;
                }
                tL_pageListItemText.text = zq6.b(zq6.n(vo6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override
    public final void f(yd4 yd4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = zq6.b(zq6.l(yd4Var.k));
        String str = yd4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override
    public final void g(bl5 bl5Var) {
        TL_iv.RichText b = zq6.b(zq6.n(bl5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (bl5Var.g) {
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
    public final void h(rn5 rn5Var) {
        StringBuilder sb = this.d;
        String str = rn5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            mf4.g(th, true);
            sb.append(str);
        }
    }

    @Override
    public final void j(xu5 xu5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = zq6.b(zq6.l(xu5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override
    public final void k(vc6 vc6Var) {
        boolean z;
        if (vc6Var instanceof nqb) {
            TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
            pageblocktable.bordered = true;
            pageblocktable.title = new TL_iv.textEmpty();
            for (vo6 vo6Var = (vo6) ((nqb) vc6Var).c; vo6Var != null; vo6Var = (vo6) vo6Var.f) {
                boolean z2 = vo6Var instanceof yqb;
                if (z2 || (vo6Var instanceof pqb)) {
                    for (vo6 vo6Var2 = (vo6) vo6Var.c; vo6Var2 != null; vo6Var2 = (vo6) vo6Var2.f) {
                        if (vo6Var2 instanceof prb) {
                            ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                            TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                            for (vo6 vo6Var3 = (vo6) ((prb) vo6Var2).c; vo6Var3 != null; vo6Var3 = (vo6) vo6Var3.f) {
                                if (vo6Var3 instanceof wqb) {
                                    ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                    wqb wqbVar = (wqb) vo6Var3;
                                    TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                    if (!z2 && !wqbVar.g) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    pagetablecell.header = z;
                                    uqb uqbVar = wqbVar.h;
                                    if (uqbVar == uqb.b) {
                                        pagetablecell.align_center = true;
                                    } else if (uqbVar == uqb.c) {
                                        pagetablecell.align_right = true;
                                    }
                                    pagetablecell.text = zq6.b(zq6.n(wqbVar, null));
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
        } else if (vc6Var instanceof k06) {
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = zq6.h(((k06) vc6Var).g);
            x(pageblockparagraph);
        } else {
            v(vc6Var);
        }
    }

    @Override
    public final void m(defpackage.v18 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vq6.m(v18):void");
    }

    @Override
    public final void n(v58 v58Var) {
        for (TL_iv.RichText richText : zq6.p(zq6.n(v58Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override
    public final void p(wvb wvbVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new tq6(length, pageBlock));
    }

    public final void y() {
        List unmodifiableList;
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            cr6 cr6Var = this.e;
            int length = sb.length();
            un5 un5Var = cr6Var.b;
            while (true) {
                un5 un5Var2 = un5Var.e;
                if (un5Var2 == null) {
                    break;
                }
                un5Var = un5Var2;
            }
            if (length > -1) {
                un5Var.b(length);
            }
            ArrayList arrayList2 = un5Var.f;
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
            cr6Var.b = new un5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            mf4.g(th, true);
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
            tq6 tq6Var = (tq6) obj;
            hashMap.put(Integer.valueOf(tq6Var.b), tq6Var);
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
            un5 un5Var3 = (un5) obj2;
            treeSet.add(Integer.valueOf(un5Var3.b));
            treeSet.add(Integer.valueOf(un5Var3.d));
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
                    arrayList5.add((tq6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = zq6.b(zq6.l(trim));
                        arrayList5.add(new tq6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new we6((byte) 3));
        uq6 uq6Var = new uq6(null, Integer.MAX_VALUE);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(uq6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            tq6 tq6Var2 = (tq6) obj3;
            while (i3 < arrayList3.size() && ((un5) arrayList3.get(i3)).b <= tq6Var2.b) {
                int i5 = i3 + 1;
                un5 un5Var4 = (un5) arrayList3.get(i3);
                int i6 = un5Var4.d;
                int i7 = un5Var4.b;
                if (i6 >= tq6Var2.b) {
                    while (arrayDeque.peek() != uq6Var && ((uq6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    uq6 uq6Var2 = new uq6(un5Var4, un5Var4.d);
                    ((uq6) arrayDeque.peek()).c.add(uq6Var2);
                    arrayDeque.push(uq6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != uq6Var && ((uq6) arrayDeque.peek()).b <= tq6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = tq6Var2.a;
            ((uq6) arrayDeque.peek()).c.add(tq6Var2);
        }
        A(uq6Var.c, this.a, 0);
    }
}
