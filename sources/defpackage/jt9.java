package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public abstract class jt9 {
    public static ArrayList a(int i, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            b((TL_iv.PageBlock) obj, linkedHashSet);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashSet.size());
        mk7 w1 = mk7.w1(i);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            l.getClass();
            k2d b2 = w1.b2(l);
            if (b2 != null) {
                sbc u1 = w1.u1(b2);
                if (!(u1 instanceof ubc)) {
                    arrayList2.add(u1);
                }
            }
        }
        return arrayList2;
    }

    public static void b(TL_iv.PageBlock pageBlock, LinkedHashSet linkedHashSet) {
        ArrayList<ikc> arrayList;
        if (pageBlock != null) {
            d(pageBlock.text, linkedHashSet);
            yjc yjcVar = pageBlock.caption;
            if (yjcVar != null) {
                d(yjcVar.text, linkedHashSet);
                d(yjcVar.credit, linkedHashSet);
            }
            int i = 0;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                ArrayList<TL_keyboard.PageButton> arrayList2 = ((TL_iv.pageBlockButtonRow) pageBlock).buttons;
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
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                d(((TL_iv.pageBlockBlockquote) pageBlock).caption, linkedHashSet);
            } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                d(((TL_iv.pageBlockPullquote) pageBlock).caption, linkedHashSet);
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                d(pageblockblockquoteblocks.caption, linkedHashSet);
                c(pageblockblockquoteblocks.blocks, linkedHashSet);
            } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                d(pageblockdetails.title, linkedHashSet);
                c(pageblockdetails.blocks, linkedHashSet);
            } else if (pageBlock instanceof TL_iv.pageBlockList) {
                ArrayList<zjc> arrayList3 = ((TL_iv.pageBlockList) pageBlock).items;
                if (arrayList3 != null) {
                    int size2 = arrayList3.size();
                    while (i < size2) {
                        zjc zjcVar = arrayList3.get(i);
                        i++;
                        zjc zjcVar2 = zjcVar;
                        if (zjcVar2 instanceof ckc) {
                            d(((ckc) zjcVar2).text, linkedHashSet);
                        } else if (zjcVar2 instanceof akc) {
                            c(((akc) zjcVar2).blocks, linkedHashSet);
                        }
                    }
                }
            } else if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                ArrayList<ekc> arrayList4 = ((TL_iv.pageBlockOrderedList) pageBlock).items;
                if (arrayList4 != null) {
                    int size3 = arrayList4.size();
                    while (i < size3) {
                        ekc ekcVar = arrayList4.get(i);
                        i++;
                        ekc ekcVar2 = ekcVar;
                        if (ekcVar2 instanceof gkc) {
                            d(((gkc) ekcVar2).text, linkedHashSet);
                        } else if (ekcVar2 instanceof fkc) {
                            c(((fkc) ekcVar2).blocks, linkedHashSet);
                        }
                    }
                }
            } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock;
                d(pageblocktable.title, linkedHashSet);
                ArrayList<jkc> arrayList5 = pageblocktable.rows;
                if (arrayList5 != null) {
                    int size4 = arrayList5.size();
                    int i2 = 0;
                    while (i2 < size4) {
                        jkc jkcVar = arrayList5.get(i2);
                        i2++;
                        jkc jkcVar2 = jkcVar;
                        if (jkcVar2 != null && (arrayList = jkcVar2.cells) != null) {
                            int size5 = arrayList.size();
                            int i3 = 0;
                            while (i3 < size5) {
                                ikc ikcVar = arrayList.get(i3);
                                i3++;
                                ikc ikcVar2 = ikcVar;
                                if (ikcVar2 != null) {
                                    d(ikcVar2.text, linkedHashSet);
                                }
                            }
                        }
                    }
                }
            } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                c(((TL_iv.pageBlockCollage) pageBlock).items, linkedHashSet);
            } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                c(((TL_iv.pageBlockSlideshow) pageBlock).items, linkedHashSet);
            } else if (pageBlock instanceof TL_iv.pageBlockEmbedPost) {
                c(((TL_iv.pageBlockEmbedPost) pageBlock).blocks, linkedHashSet);
            } else if (pageBlock instanceof TL_iv.pageBlockCover) {
                b(((TL_iv.pageBlockCover) pageBlock).cover, linkedHashSet);
            } else if (pageBlock instanceof TL_iv.pageBlockRelatedArticles) {
                d(((TL_iv.pageBlockRelatedArticles) pageBlock).title, linkedHashSet);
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
                b((TL_iv.PageBlock) obj, linkedHashSet);
            }
        }
    }

    public static void d(TL_iv.RichText richText, LinkedHashSet linkedHashSet) {
        if (richText != null) {
            if (richText instanceof TL_iv.textButton) {
                TL_keyboard.InlineButtonType inlineButtonType = ((TL_iv.textButton) richText).type;
                if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
                    long j = ((TL_keyboard.TL_inlineButtonTypeUserProfile) inlineButtonType).user_id;
                    if (j != 0) {
                        linkedHashSet.add(Long.valueOf(j));
                    }
                }
            } else if (richText instanceof TL_iv.textDiff) {
                d(((TL_iv.textDiff) richText).old_text, linkedHashSet);
            }
            d(richText.text, linkedHashSet);
            ArrayList<TL_iv.RichText> arrayList = richText.texts;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    TL_iv.RichText richText2 = arrayList.get(i);
                    i++;
                    d(richText2, linkedHashSet);
                }
            }
        }
    }
}
