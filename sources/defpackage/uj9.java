package defpackage;

import android.view.View;
import android.view.ViewParent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class uj9 {
    public final e29 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final j89 g = new j89(this, (byte) 10);
    public tj9 d = b();

    public uj9(e29 e29Var) {
        this.a = e29Var;
    }

    public static void e(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            if (pageBlock.text == null) {
                pageBlock.text = new TL_iv.textEmpty();
            }
            if (pageBlock.caption == null) {
                TL_iv.PageCaption pageCaption = new TL_iv.PageCaption();
                pageCaption.text = new TL_iv.textEmpty();
                pageCaption.credit = new TL_iv.textEmpty();
                pageBlock.caption = pageCaption;
            }
            int i = 0;
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
                if (pageblockblockquote.caption == null) {
                    pageblockblockquote.caption = new TL_iv.textEmpty();
                }
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                ArrayList<TL_iv.PageBlock> arrayList = pageblockblockquoteblocks.blocks;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    pageblockblockquoteblocks.blocks = arrayList;
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    TL_iv.PageBlock pageBlock2 = arrayList.get(i2);
                    i2++;
                    e(pageBlock2);
                }
                if (pageblockblockquoteblocks.caption == null) {
                    pageblockblockquoteblocks.caption = new TL_iv.textEmpty();
                }
            } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                if (pageblockpullquote.caption == null) {
                    pageblockpullquote.caption = new TL_iv.textEmpty();
                }
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (pageblockpreformatted.language == null) {
                    pageblockpreformatted.language = "";
                }
            } else if (pageBlock instanceof TL_iv.pageBlockMath) {
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                if (pageblockmath.source == null) {
                    pageblockmath.source = "";
                }
            } else if (pageBlock instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
                if (pageblockmap.geo == null) {
                    pageblockmap.geo = new TLRPC.TL_geoPointEmpty();
                }
            } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock;
                if (pageblocktable.title == null) {
                    pageblocktable.title = new TL_iv.textEmpty();
                }
                ArrayList<TL_iv.pageTableRow> arrayList2 = pageblocktable.rows;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    pageblocktable.rows = arrayList2;
                }
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    TL_iv.pageTableRow pagetablerow = arrayList2.get(i3);
                    i3++;
                    TL_iv.pageTableRow pagetablerow2 = pagetablerow;
                    if (pagetablerow2 != null) {
                        ArrayList<TL_iv.pageTableCell> arrayList3 = pagetablerow2.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            pagetablerow2.cells = arrayList3;
                        }
                        int size3 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            TL_iv.pageTableCell pagetablecell = arrayList3.get(i4);
                            i4++;
                            TL_iv.pageTableCell pagetablecell2 = pagetablecell;
                            if (pagetablecell2 != null && pagetablecell2.text == null) {
                                pagetablecell2.text = new TL_iv.textEmpty();
                            }
                        }
                    }
                }
            } else if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                ArrayList<TL_keyboard.PageButton> arrayList4 = pageblockbuttonrow.buttons;
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList<>();
                    pageblockbuttonrow.buttons = arrayList4;
                }
                int size4 = arrayList4.size();
                while (i < size4) {
                    TL_keyboard.PageButton pageButton = arrayList4.get(i);
                    i++;
                    TL_keyboard.PageButton pageButton2 = pageButton;
                    if (pageButton2 != null && pageButton2.text == null) {
                        pageButton2.text = new TL_iv.textEmpty();
                    }
                }
            } else if (pageBlock instanceof TL_iv.pageBlockCollage) {
                TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                ArrayList<TL_iv.PageBlock> arrayList5 = pageblockcollage.items;
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList<>();
                    pageblockcollage.items = arrayList5;
                }
                int size5 = arrayList5.size();
                while (i < size5) {
                    TL_iv.PageBlock pageBlock3 = arrayList5.get(i);
                    i++;
                    e(pageBlock3);
                }
            } else if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                ArrayList<TL_iv.PageBlock> arrayList6 = pageblockslideshow.items;
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList<>();
                    pageblockslideshow.items = arrayList6;
                }
                int size6 = arrayList6.size();
                while (i < size6) {
                    TL_iv.PageBlock pageBlock4 = arrayList6.get(i);
                    i++;
                    e(pageBlock4);
                }
            }
        }
    }

    public final void a(defpackage.tj9 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj9.a(tj9):void");
    }

    public final tj9 b() {
        rj9 rj9Var;
        bi9 bi9Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        sj9[] sj9VarArr;
        e29 e29Var = this.a;
        ArrayList arrayList3 = ((hl9) e29Var.b).t3;
        HashMap hashMap = new HashMap();
        tj9 tj9Var = this.d;
        if (tj9Var != null) {
            for (sj9 sj9Var : tj9Var.a) {
                hashMap.put(Long.valueOf(sj9Var.a), sj9Var);
            }
        }
        sj9[] sj9VarArr2 = new sj9[arrayList3.size()];
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            ml0 ml0Var = (ml0) arrayList3.get(i2);
            TL_iv.PageBlock pageBlock = ml0Var.b;
            ArrayList arrayList4 = ml0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            sj9 sj9Var2 = (sj9) hashMap.get(Long.valueOf(ml0Var.a));
            if (sj9Var2 != null && sj9Var2.c == ml0Var.c && sj9Var2.d == ml0Var.d && sj9Var2.e == ml0Var.e && sj9Var2.f == ml0Var.f && sj9Var2.g == ml0Var.i && sj9Var2.h == ml0Var.g) {
                ArrayList arrayList5 = sj9Var2.i;
                ArrayList arrayList6 = ml0Var.h;
                if (arrayList5 != arrayList6) {
                    if (arrayList5 != null && arrayList6 != null && arrayList5.size() == arrayList6.size()) {
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            if (arrayList5.get(i3) != arrayList6.get(i3)) {
                                break;
                            }
                        }
                    }
                }
                if (sj9Var2.j.equals(arrayList4) && Arrays.equals(sj9Var2.b, byteArray)) {
                    sj9VarArr2[i2] = sj9Var2;
                    arrayList = arrayList3;
                    i2++;
                    arrayList3 = arrayList;
                }
            }
            long j = ml0Var.a;
            int i4 = ml0Var.c;
            int i5 = ml0Var.d;
            boolean z = ml0Var.e;
            boolean z2 = ml0Var.f;
            boolean z3 = ml0Var.i;
            arrayList = arrayList3;
            n27 n27Var = ml0Var.g;
            if (ml0Var.h != null) {
                arrayList2 = new ArrayList(ml0Var.h);
            } else {
                arrayList2 = null;
            }
            sj9VarArr2[i2] = new sj9(j, byteArray, i4, i5, z, z2, z3, n27Var, arrayList2, new ArrayList(arrayList4));
            i2++;
            arrayList3 = arrayList;
        }
        View findFocus = ((hl9) e29Var.b).findFocus();
        if (findFocus instanceof vi9) {
            vi9 vi9Var = (vi9) findFocus;
            int selectionStart = vi9Var.getSelectionStart();
            int selectionEnd = vi9Var.getSelectionEnd();
            po9 S2 = hl9.S2(vi9Var);
            if (S2 != null && S2.getRow() != null) {
                if (vi9Var == S2.getTitleEditText()) {
                    rj9Var = new rj9(0, selectionStart, selectionEnd, S2.getRow().a);
                } else {
                    so9 q = S2.q(vi9Var);
                    if (q != null) {
                        i = S2.m(q.b);
                    } else {
                        i = -1;
                    }
                    rj9Var = new rj9(i, selectionStart, selectionEnd, S2.getRow().a);
                }
            } else {
                if (vi9Var instanceof bi9) {
                    bi9Var = (bi9) vi9Var;
                } else {
                    ViewParent parent = vi9Var.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof bi9) {
                                bi9Var = (bi9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            bi9Var = null;
                            break;
                        }
                    }
                }
                if (bi9Var != null && bi9Var.getRow() != null) {
                    rj9Var = new rj9(-1, selectionStart, selectionEnd, bi9Var.getRow().a);
                } else {
                    while (vi9Var != 0 && !(vi9Var instanceof cp9)) {
                        ViewParent parent2 = vi9Var.getParent();
                        if (parent2 instanceof View) {
                            vi9Var = (View) parent2;
                        } else {
                            vi9Var = 0;
                        }
                    }
                    if (vi9Var instanceof cp9) {
                        cp9 cp9Var = (cp9) vi9Var;
                        if (cp9Var.getRow() != null) {
                            rj9Var = new rj9(-1, selectionStart, selectionEnd, cp9Var.getRow().a);
                        }
                    }
                }
            }
            return new tj9(sj9VarArr2, rj9Var);
        }
        rj9Var = rj9.e;
        return new tj9(sj9VarArr2, rj9Var);
    }

    public final void c() {
        hm.r(this.g);
        if (this.e && !this.f) {
            tj9 b = b();
            this.e = false;
            tj9 tj9Var = this.d;
            if (tj9Var != null) {
                sj9[] sj9VarArr = tj9Var.a;
                sj9[] sj9VarArr2 = b.a;
                if (sj9VarArr.length == sj9VarArr2.length) {
                    for (int i = 0; i < sj9VarArr.length; i++) {
                        if (sj9VarArr[i] == sj9VarArr2[i]) {
                        }
                    }
                    return;
                }
            }
            tj9 tj9Var2 = this.d;
            ArrayDeque arrayDeque = this.b;
            arrayDeque.addLast(tj9Var2);
            while (arrayDeque.size() > 150) {
                arrayDeque.removeFirst();
            }
            this.c.clear();
            this.d = b;
            ((hl9) this.a.b).p3.N();
        }
    }

    public final void d() {
        hm.r(this.g);
        c();
    }

    public final void f(int i, int i2) {
        if (!this.f) {
            if (i <= 16 && i2 <= 16) {
                return;
            }
            d();
        }
    }

    public final void g() {
        if (this.f) {
            return;
        }
        this.e = true;
        j89 j89Var = this.g;
        hm.r(j89Var);
        hm.d3(j89Var, 800L);
        ((hl9) this.a.b).p3.N();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        hm.r(this.g);
        this.e = true;
        c();
    }

    public final void i() {
        d();
        ArrayDeque arrayDeque = this.c;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.b.addLast(this.d);
        tj9 tj9Var = (tj9) arrayDeque.removeLast();
        this.d = tj9Var;
        a(tj9Var);
    }

    public final void j() {
        hm.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((hl9) this.a.b).p3.N();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        tj9 tj9Var = (tj9) arrayDeque.removeLast();
        this.d = tj9Var;
        a(tj9Var);
    }
}
