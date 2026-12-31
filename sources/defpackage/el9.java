package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_keyboard;
public final class el9 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;

    public static void a(urc urcVar, int i, el9 el9Var) {
        if (urcVar != null) {
            el9Var.a = eq9.l(urcVar).length() + el9Var.a;
            int c = c(urcVar) + i;
            if (c > el9Var.c) {
                el9Var.c = c;
            }
        }
    }

    public static void b(wjc wjcVar, int i, el9 el9Var) {
        int i2;
        if (wjcVar != null) {
            if (i > el9Var.c) {
                el9Var.c = i;
            }
            a(wjcVar.text, i, el9Var);
            if (wjcVar instanceof dkc) {
                a(((dkc) wjcVar).caption_text, i, el9Var);
            } else if (wjcVar instanceof mlc) {
                a(((mlc) wjcVar).caption_text, i, el9Var);
            } else {
                int i3 = 0;
                if (wjcVar instanceof ekc) {
                    ekc ekcVar = (ekc) wjcVar;
                    a(ekcVar.caption_text, i, el9Var);
                    el9Var.b = ekcVar.blocks.size() + el9Var.b;
                    while (i3 < ekcVar.blocks.size()) {
                        b(ekcVar.blocks.get(i3), i + 1, el9Var);
                        i3++;
                    }
                } else if (wjcVar instanceof mkc) {
                    mkc mkcVar = (mkc) wjcVar;
                    a(mkcVar.title, i, el9Var);
                    el9Var.b = mkcVar.blocks.size() + el9Var.b;
                    while (i3 < mkcVar.blocks.size()) {
                        b(mkcVar.blocks.get(i3), i + 1, el9Var);
                        i3++;
                    }
                } else if (wjcVar instanceof dlc) {
                    dlc dlcVar = (dlc) wjcVar;
                    el9Var.b = dlcVar.items.size() + el9Var.b;
                    for (int i4 = 0; i4 < dlcVar.items.size(); i4++) {
                        zlc zlcVar = dlcVar.items.get(i4);
                        int i5 = i + 1;
                        if (zlcVar instanceof cmc) {
                            a(((cmc) zlcVar).text, i5, el9Var);
                        } else if (zlcVar instanceof amc) {
                            ArrayList<wjc> arrayList = ((amc) zlcVar).blocks;
                            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                b(arrayList.get(i6), i5, el9Var);
                            }
                        }
                    }
                } else if (wjcVar instanceof glc) {
                    glc glcVar = (glc) wjcVar;
                    el9Var.b = glcVar.items.size() + el9Var.b;
                    for (int i7 = 0; i7 < glcVar.items.size(); i7++) {
                        emc emcVar = glcVar.items.get(i7);
                        int i8 = i + 1;
                        if (emcVar instanceof hmc) {
                            a(((hmc) emcVar).text, i8, el9Var);
                        } else if (emcVar instanceof fmc) {
                            ArrayList<wjc> arrayList2 = ((fmc) emcVar).blocks;
                            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                                b(arrayList2.get(i9), i8, el9Var);
                            }
                        }
                    }
                } else if (wjcVar instanceof slc) {
                    slc slcVar = (slc) wjcVar;
                    a(slcVar.title, i, el9Var);
                    ArrayList<lmc> arrayList3 = slcVar.rows;
                    if (arrayList3 != null) {
                        el9Var.b = arrayList3.size() + el9Var.b;
                        for (int i10 = 0; i10 < slcVar.rows.size(); i10++) {
                            lmc lmcVar = slcVar.rows.get(i10);
                            if (lmcVar.cells != null) {
                                i2 = 0;
                                for (int i11 = 0; i11 < lmcVar.cells.size(); i11++) {
                                    kmc kmcVar = lmcVar.cells.get(i11);
                                    i2 += gqe.n(kmcVar);
                                    a(kmcVar.text, i + 1, el9Var);
                                }
                            } else {
                                i2 = 0;
                            }
                            if (i2 > el9Var.e) {
                                el9Var.e = i2;
                            }
                        }
                    }
                } else if (wjcVar instanceof hkc) {
                    ArrayList<TL_keyboard.PageButton> arrayList4 = ((hkc) wjcVar).buttons;
                    if (arrayList4 != null) {
                        int size = arrayList4.size();
                        while (i3 < size) {
                            TL_keyboard.PageButton pageButton = arrayList4.get(i3);
                            i3++;
                            TL_keyboard.PageButton pageButton2 = pageButton;
                            if (pageButton2 != null) {
                                a(pageButton2.text, i + 1, el9Var);
                            }
                        }
                    }
                } else if (wjcVar instanceof jkc) {
                    ylc ylcVar = wjcVar.caption;
                    if (ylcVar != null) {
                        a(ylcVar.text, i, el9Var);
                        a(ylcVar.credit, i, el9Var);
                    }
                    ArrayList<wjc> arrayList5 = ((jkc) wjcVar).items;
                    while (i3 < arrayList5.size()) {
                        b(arrayList5.get(i3), i + 1, el9Var);
                        i3++;
                    }
                } else if (wjcVar instanceof olc) {
                    ylc ylcVar2 = wjcVar.caption;
                    if (ylcVar2 != null) {
                        a(ylcVar2.text, i, el9Var);
                        a(ylcVar2.credit, i, el9Var);
                    }
                    ArrayList<wjc> arrayList6 = ((olc) wjcVar).items;
                    while (i3 < arrayList6.size()) {
                        b(arrayList6.get(i3), i + 1, el9Var);
                        i3++;
                    }
                } else if (wjcVar instanceof flc) {
                    String str = ((flc) wjcVar).source;
                    if (str != null) {
                        el9Var.a = str.length() + el9Var.a;
                    }
                } else {
                    ylc ylcVar3 = wjcVar.caption;
                    if (ylcVar3 == null) {
                        return;
                    }
                    a(ylcVar3.text, i, el9Var);
                    a(ylcVar3.credit, i, el9Var);
                }
            }
        }
    }

    public static int c(urc urcVar) {
        int i = 0;
        if (urcVar == null || (urcVar instanceof isc) || (urcVar instanceof ssc) || (urcVar instanceof esc)) {
            return 0;
        }
        if (urcVar instanceof dsc) {
            ArrayList<urc> arrayList = ((dsc) urcVar).texts;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                urc urcVar2 = arrayList.get(i2);
                i2++;
                i = Math.max(i, c(urcVar2));
            }
            return i;
        }
        return c(urcVar.text) + 1;
    }
}
