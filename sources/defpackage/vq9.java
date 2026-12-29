package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class vq9 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;

    public static void a(TL_iv.RichText richText, int i, vq9 vq9Var) {
        if (richText != null) {
            vq9Var.a = dw9.l(richText).length() + vq9Var.a;
            int c = c(richText) + i;
            if (c > vq9Var.c) {
                vq9Var.c = c;
            }
        }
    }

    public static void b(TL_iv.PageBlock pageBlock, int i, vq9 vq9Var) {
        int i2;
        if (pageBlock != null) {
            if (i > vq9Var.c) {
                vq9Var.c = i;
            }
            a(pageBlock.text, i, vq9Var);
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                a(((TL_iv.pageBlockBlockquote) pageBlock).caption, i, vq9Var);
            } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                a(((TL_iv.pageBlockPullquote) pageBlock).caption, i, vq9Var);
            } else {
                int i3 = 0;
                if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                    TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                    a(pageblockblockquoteblocks.caption, i, vq9Var);
                    vq9Var.b = pageblockblockquoteblocks.blocks.size() + vq9Var.b;
                    while (i3 < pageblockblockquoteblocks.blocks.size()) {
                        b(pageblockblockquoteblocks.blocks.get(i3), i + 1, vq9Var);
                        i3++;
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                    TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                    a(pageblockdetails.title, i, vq9Var);
                    vq9Var.b = pageblockdetails.blocks.size() + vq9Var.b;
                    while (i3 < pageblockdetails.blocks.size()) {
                        b(pageblockdetails.blocks.get(i3), i + 1, vq9Var);
                        i3++;
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockList) {
                    TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                    vq9Var.b = pageblocklist.items.size() + vq9Var.b;
                    for (int i4 = 0; i4 < pageblocklist.items.size(); i4++) {
                        zjc zjcVar = pageblocklist.items.get(i4);
                        int i5 = i + 1;
                        if (zjcVar instanceof ckc) {
                            a(((ckc) zjcVar).text, i5, vq9Var);
                        } else if (zjcVar instanceof akc) {
                            ArrayList<TL_iv.PageBlock> arrayList = ((akc) zjcVar).blocks;
                            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                b(arrayList.get(i6), i5, vq9Var);
                            }
                        }
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                    TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
                    vq9Var.b = pageblockorderedlist.items.size() + vq9Var.b;
                    for (int i7 = 0; i7 < pageblockorderedlist.items.size(); i7++) {
                        ekc ekcVar = pageblockorderedlist.items.get(i7);
                        int i8 = i + 1;
                        if (ekcVar instanceof gkc) {
                            a(((gkc) ekcVar).text, i8, vq9Var);
                        } else if (ekcVar instanceof fkc) {
                            ArrayList<TL_iv.PageBlock> arrayList2 = ((fkc) ekcVar).blocks;
                            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                                b(arrayList2.get(i9), i8, vq9Var);
                            }
                        }
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                    TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock;
                    a(pageblocktable.title, i, vq9Var);
                    ArrayList<jkc> arrayList3 = pageblocktable.rows;
                    if (arrayList3 != null) {
                        vq9Var.b = arrayList3.size() + vq9Var.b;
                        for (int i10 = 0; i10 < pageblocktable.rows.size(); i10++) {
                            jkc jkcVar = pageblocktable.rows.get(i10);
                            if (jkcVar.cells != null) {
                                i2 = 0;
                                for (int i11 = 0; i11 < jkcVar.cells.size(); i11++) {
                                    ikc ikcVar = jkcVar.cells.get(i11);
                                    i2 += dhe.n(ikcVar);
                                    a(ikcVar.text, i + 1, vq9Var);
                                }
                            } else {
                                i2 = 0;
                            }
                            if (i2 > vq9Var.e) {
                                vq9Var.e = i2;
                            }
                        }
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                    ArrayList<TL_keyboard.PageButton> arrayList4 = ((TL_iv.pageBlockButtonRow) pageBlock).buttons;
                    if (arrayList4 != null) {
                        int size = arrayList4.size();
                        while (i3 < size) {
                            TL_keyboard.PageButton pageButton = arrayList4.get(i3);
                            i3++;
                            TL_keyboard.PageButton pageButton2 = pageButton;
                            if (pageButton2 != null) {
                                a(pageButton2.text, i + 1, vq9Var);
                            }
                        }
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    yjc yjcVar = pageBlock.caption;
                    if (yjcVar != null) {
                        a(yjcVar.text, i, vq9Var);
                        a(yjcVar.credit, i, vq9Var);
                    }
                    ArrayList<TL_iv.PageBlock> arrayList5 = ((TL_iv.pageBlockCollage) pageBlock).items;
                    while (i3 < arrayList5.size()) {
                        b(arrayList5.get(i3), i + 1, vq9Var);
                        i3++;
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                    yjc yjcVar2 = pageBlock.caption;
                    if (yjcVar2 != null) {
                        a(yjcVar2.text, i, vq9Var);
                        a(yjcVar2.credit, i, vq9Var);
                    }
                    ArrayList<TL_iv.PageBlock> arrayList6 = ((TL_iv.pageBlockSlideshow) pageBlock).items;
                    while (i3 < arrayList6.size()) {
                        b(arrayList6.get(i3), i + 1, vq9Var);
                        i3++;
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockMath) {
                    String str = ((TL_iv.pageBlockMath) pageBlock).source;
                    if (str != null) {
                        vq9Var.a = str.length() + vq9Var.a;
                    }
                } else {
                    yjc yjcVar3 = pageBlock.caption;
                    if (yjcVar3 == null) {
                        return;
                    }
                    a(yjcVar3.text, i, vq9Var);
                    a(yjcVar3.credit, i, vq9Var);
                }
            }
        }
    }

    public static int c(TL_iv.RichText richText) {
        int i = 0;
        if (richText == null || (richText instanceof TL_iv.textEmpty) || (richText instanceof TL_iv.textPlain) || (richText instanceof TL_iv.textCustomEmoji)) {
            return 0;
        }
        if (richText instanceof TL_iv.textConcat) {
            ArrayList<TL_iv.RichText> arrayList = ((TL_iv.textConcat) richText).texts;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_iv.RichText richText2 = arrayList.get(i2);
                i2++;
                i = Math.max(i, c(richText2));
            }
            return i;
        }
        return c(richText.text) + 1;
    }
}
