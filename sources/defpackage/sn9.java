package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public abstract class sn9 {
    public static ArrayList a(int i, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            b((wjc) obj, linkedHashSet);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashSet.size());
        gg7 w1 = gg7.w1(i);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            l.getClass();
            s8d b2 = w1.b2(l);
            if (b2 != null) {
                w7c u1 = w1.u1(b2);
                if (!(u1 instanceof y7c)) {
                    arrayList2.add(u1);
                }
            }
        }
        return arrayList2;
    }

    public static void b(wjc wjcVar, LinkedHashSet linkedHashSet) {
        ArrayList<kmc> arrayList;
        if (wjcVar != null) {
            d(wjcVar.text, linkedHashSet);
            ylc ylcVar = wjcVar.caption;
            if (ylcVar != null) {
                d(ylcVar.text, linkedHashSet);
                d(ylcVar.credit, linkedHashSet);
            }
            int i = 0;
            if (wjcVar instanceof hkc) {
                ArrayList<TL_keyboard.PageButton> arrayList2 = ((hkc) wjcVar).buttons;
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    while (i < size) {
                        TL_keyboard.PageButton pageButton = arrayList2.get(i);
                        i++;
                        TL_keyboard.PageButton pageButton2 = pageButton;
                        if (pageButton2 != null) {
                            TL_keyboard.InlineButtonType inlineButtonType = pageButton2.type;
                            if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                                long j = ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id;
                                if (j != 0) {
                                    linkedHashSet.add(Long.valueOf(j));
                                }
                            }
                            d(pageButton2.text, linkedHashSet);
                        }
                    }
                }
            } else if (wjcVar instanceof dkc) {
                d(((dkc) wjcVar).caption_text, linkedHashSet);
            } else if (wjcVar instanceof mlc) {
                d(((mlc) wjcVar).caption_text, linkedHashSet);
            } else if (wjcVar instanceof ekc) {
                ekc ekcVar = (ekc) wjcVar;
                d(ekcVar.caption_text, linkedHashSet);
                c(ekcVar.blocks, linkedHashSet);
            } else if (wjcVar instanceof mkc) {
                mkc mkcVar = (mkc) wjcVar;
                d(mkcVar.title, linkedHashSet);
                c(mkcVar.blocks, linkedHashSet);
            } else if (wjcVar instanceof dlc) {
                ArrayList<zlc> arrayList3 = ((dlc) wjcVar).items;
                if (arrayList3 != null) {
                    int size2 = arrayList3.size();
                    while (i < size2) {
                        zlc zlcVar = arrayList3.get(i);
                        i++;
                        zlc zlcVar2 = zlcVar;
                        if (zlcVar2 instanceof cmc) {
                            d(((cmc) zlcVar2).text, linkedHashSet);
                        } else if (zlcVar2 instanceof amc) {
                            c(((amc) zlcVar2).blocks, linkedHashSet);
                        }
                    }
                }
            } else if (wjcVar instanceof glc) {
                ArrayList<emc> arrayList4 = ((glc) wjcVar).items;
                if (arrayList4 != null) {
                    int size3 = arrayList4.size();
                    while (i < size3) {
                        emc emcVar = arrayList4.get(i);
                        i++;
                        emc emcVar2 = emcVar;
                        if (emcVar2 instanceof hmc) {
                            d(((hmc) emcVar2).text, linkedHashSet);
                        } else if (emcVar2 instanceof fmc) {
                            c(((fmc) emcVar2).blocks, linkedHashSet);
                        }
                    }
                }
            } else if (wjcVar instanceof slc) {
                slc slcVar = (slc) wjcVar;
                d(slcVar.title, linkedHashSet);
                ArrayList<lmc> arrayList5 = slcVar.rows;
                if (arrayList5 != null) {
                    int size4 = arrayList5.size();
                    int i2 = 0;
                    while (i2 < size4) {
                        lmc lmcVar = arrayList5.get(i2);
                        i2++;
                        lmc lmcVar2 = lmcVar;
                        if (lmcVar2 != null && (arrayList = lmcVar2.cells) != null) {
                            int size5 = arrayList.size();
                            int i3 = 0;
                            while (i3 < size5) {
                                kmc kmcVar = arrayList.get(i3);
                                i3++;
                                kmc kmcVar2 = kmcVar;
                                if (kmcVar2 != null) {
                                    d(kmcVar2.text, linkedHashSet);
                                }
                            }
                        }
                    }
                }
            } else if (wjcVar instanceof jkc) {
                c(((jkc) wjcVar).items, linkedHashSet);
            } else if (wjcVar instanceof olc) {
                c(((olc) wjcVar).items, linkedHashSet);
            } else if (wjcVar instanceof qkc) {
                c(((qkc) wjcVar).blocks, linkedHashSet);
            } else if (wjcVar instanceof lkc) {
                b(((lkc) wjcVar).cover, linkedHashSet);
            } else if (wjcVar instanceof nlc) {
                d(((nlc) wjcVar).title, linkedHashSet);
            }
        }
    }

    public static void c(ArrayList arrayList, LinkedHashSet linkedHashSet) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                b((wjc) obj, linkedHashSet);
            }
        }
    }

    public static void d(urc urcVar, LinkedHashSet linkedHashSet) {
        if (urcVar != null) {
            if (urcVar instanceof TL_iv.textButton) {
                TL_keyboard.InlineButtonType inlineButtonType = ((TL_iv.textButton) urcVar).type;
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    long j = ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id;
                    if (j != 0) {
                        linkedHashSet.add(Long.valueOf(j));
                    }
                }
            } else if (urcVar instanceof gsc) {
                d(((gsc) urcVar).old_text, linkedHashSet);
            }
            d(urcVar.text, linkedHashSet);
            ArrayList<urc> arrayList = urcVar.texts;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    urc urcVar2 = arrayList.get(i);
                    i++;
                    d(urcVar2, linkedHashSet);
                }
            }
        }
    }
}
