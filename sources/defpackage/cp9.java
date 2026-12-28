package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class cp9 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;

    public static void a(TL_iv.RichText richText, int i, cp9 cp9Var) {
        if (richText != null) {
            cp9Var.a = ju9.l(richText).length() + cp9Var.a;
            int c = c(richText) + i;
            if (c > cp9Var.c) {
                cp9Var.c = c;
            }
        }
    }

    public static void b(TL_iv.PageBlock pageBlock, int i, cp9 cp9Var) {
        int i2;
        if (pageBlock != null) {
            if (i > cp9Var.c) {
                cp9Var.c = i;
            }
            a(pageBlock.text, i, cp9Var);
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                a(((TL_iv.pageBlockBlockquote) pageBlock).caption, i, cp9Var);
            } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                a(((TL_iv.pageBlockPullquote) pageBlock).caption, i, cp9Var);
            } else {
                int i3 = 0;
                if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                    TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                    a(pageblockblockquoteblocks.caption, i, cp9Var);
                    cp9Var.b = pageblockblockquoteblocks.blocks.size() + cp9Var.b;
                    while (i3 < pageblockblockquoteblocks.blocks.size()) {
                        b(pageblockblockquoteblocks.blocks.get(i3), i + 1, cp9Var);
                        i3++;
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                    TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                    a(pageblockdetails.title, i, cp9Var);
                    cp9Var.b = pageblockdetails.blocks.size() + cp9Var.b;
                    while (i3 < pageblockdetails.blocks.size()) {
                        b(pageblockdetails.blocks.get(i3), i + 1, cp9Var);
                        i3++;
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockList) {
                    TL_iv.pageBlockList pageblocklist = (TL_iv.pageBlockList) pageBlock;
                    cp9Var.b = pageblocklist.items.size() + cp9Var.b;
                    for (int i4 = 0; i4 < pageblocklist.items.size(); i4++) {
                        hhc hhcVar = pageblocklist.items.get(i4);
                        int i5 = i + 1;
                        if (hhcVar instanceof khc) {
                            a(((khc) hhcVar).text, i5, cp9Var);
                        } else if (hhcVar instanceof ihc) {
                            ArrayList<TL_iv.PageBlock> arrayList = ((ihc) hhcVar).blocks;
                            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                b(arrayList.get(i6), i5, cp9Var);
                            }
                        }
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockOrderedList) {
                    TL_iv.pageBlockOrderedList pageblockorderedlist = (TL_iv.pageBlockOrderedList) pageBlock;
                    cp9Var.b = pageblockorderedlist.items.size() + cp9Var.b;
                    for (int i7 = 0; i7 < pageblockorderedlist.items.size(); i7++) {
                        mhc mhcVar = pageblockorderedlist.items.get(i7);
                        int i8 = i + 1;
                        if (mhcVar instanceof ohc) {
                            a(((ohc) mhcVar).text, i8, cp9Var);
                        } else if (mhcVar instanceof nhc) {
                            ArrayList<TL_iv.PageBlock> arrayList2 = ((nhc) mhcVar).blocks;
                            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                                b(arrayList2.get(i9), i8, cp9Var);
                            }
                        }
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                    TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock;
                    a(pageblocktable.title, i, cp9Var);
                    ArrayList<rhc> arrayList3 = pageblocktable.rows;
                    if (arrayList3 != null) {
                        cp9Var.b = arrayList3.size() + cp9Var.b;
                        for (int i10 = 0; i10 < pageblocktable.rows.size(); i10++) {
                            rhc rhcVar = pageblocktable.rows.get(i10);
                            if (rhcVar.cells != null) {
                                i2 = 0;
                                for (int i11 = 0; i11 < rhcVar.cells.size(); i11++) {
                                    qhc qhcVar = rhcVar.cells.get(i11);
                                    i2 += hee.n(qhcVar);
                                    a(qhcVar.text, i + 1, cp9Var);
                                }
                            } else {
                                i2 = 0;
                            }
                            if (i2 > cp9Var.e) {
                                cp9Var.e = i2;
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
                                a(pageButton2.text, i + 1, cp9Var);
                            }
                        }
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                    ghc ghcVar = pageBlock.caption;
                    if (ghcVar != null) {
                        a(ghcVar.text, i, cp9Var);
                        a(ghcVar.credit, i, cp9Var);
                    }
                    ArrayList<TL_iv.PageBlock> arrayList5 = ((TL_iv.pageBlockCollage) pageBlock).items;
                    while (i3 < arrayList5.size()) {
                        b(arrayList5.get(i3), i + 1, cp9Var);
                        i3++;
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                    ghc ghcVar2 = pageBlock.caption;
                    if (ghcVar2 != null) {
                        a(ghcVar2.text, i, cp9Var);
                        a(ghcVar2.credit, i, cp9Var);
                    }
                    ArrayList<TL_iv.PageBlock> arrayList6 = ((TL_iv.pageBlockSlideshow) pageBlock).items;
                    while (i3 < arrayList6.size()) {
                        b(arrayList6.get(i3), i + 1, cp9Var);
                        i3++;
                    }
                } else if (pageBlock instanceof TL_iv.pageBlockMath) {
                    String str = ((TL_iv.pageBlockMath) pageBlock).source;
                    if (str != null) {
                        cp9Var.a = str.length() + cp9Var.a;
                    }
                } else {
                    ghc ghcVar3 = pageBlock.caption;
                    if (ghcVar3 == null) {
                        return;
                    }
                    a(ghcVar3.text, i, cp9Var);
                    a(ghcVar3.credit, i, cp9Var);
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
