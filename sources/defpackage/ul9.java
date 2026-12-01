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
public final class ul9 {
    public final qu8 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final ba9 g = new ba9(this, (byte) 11);
    public tl9 d = b();

    public ul9(qu8 qu8Var) {
        this.a = qu8Var;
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

    public final void a(defpackage.tl9 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ul9.a(tl9):void");
    }

    public final tl9 b() {
        rl9 rl9Var;
        dk9 dk9Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        sl9[] sl9VarArr;
        qu8 qu8Var = this.a;
        ArrayList arrayList3 = ((hn9) qu8Var.b).t3;
        HashMap hashMap = new HashMap();
        tl9 tl9Var = this.d;
        if (tl9Var != null) {
            for (sl9 sl9Var : tl9Var.a) {
                hashMap.put(Long.valueOf(sl9Var.a), sl9Var);
            }
        }
        sl9[] sl9VarArr2 = new sl9[arrayList3.size()];
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            xk0 xk0Var = (xk0) arrayList3.get(i2);
            TL_iv.PageBlock pageBlock = xk0Var.b;
            ArrayList arrayList4 = xk0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            sl9 sl9Var2 = (sl9) hashMap.get(Long.valueOf(xk0Var.a));
            if (sl9Var2 != null && sl9Var2.c == xk0Var.c && sl9Var2.d == xk0Var.d && sl9Var2.e == xk0Var.e && sl9Var2.f == xk0Var.f && sl9Var2.g == xk0Var.i && sl9Var2.h == xk0Var.g) {
                ArrayList arrayList5 = sl9Var2.i;
                ArrayList arrayList6 = xk0Var.h;
                if (arrayList5 != arrayList6) {
                    if (arrayList5 != null && arrayList6 != null && arrayList5.size() == arrayList6.size()) {
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            if (arrayList5.get(i3) != arrayList6.get(i3)) {
                                break;
                            }
                        }
                    }
                }
                if (sl9Var2.j.equals(arrayList4) && Arrays.equals(sl9Var2.b, byteArray)) {
                    sl9VarArr2[i2] = sl9Var2;
                    arrayList = arrayList3;
                    i2++;
                    arrayList3 = arrayList;
                }
            }
            long j = xk0Var.a;
            int i4 = xk0Var.c;
            int i5 = xk0Var.d;
            boolean z = xk0Var.e;
            boolean z2 = xk0Var.f;
            boolean z3 = xk0Var.i;
            arrayList = arrayList3;
            u37 u37Var = xk0Var.g;
            if (xk0Var.h != null) {
                arrayList2 = new ArrayList(xk0Var.h);
            } else {
                arrayList2 = null;
            }
            sl9VarArr2[i2] = new sl9(j, byteArray, i4, i5, z, z2, z3, u37Var, arrayList2, new ArrayList(arrayList4));
            i2++;
            arrayList3 = arrayList;
        }
        View findFocus = ((hn9) qu8Var.b).findFocus();
        if (findFocus instanceof wk9) {
            wk9 wk9Var = (wk9) findFocus;
            int selectionStart = wk9Var.getSelectionStart();
            int selectionEnd = wk9Var.getSelectionEnd();
            qq9 W2 = hn9.W2(wk9Var);
            if (W2 != null && W2.getRow() != null) {
                if (wk9Var == W2.getTitleEditText()) {
                    rl9Var = new rl9(0, selectionStart, selectionEnd, W2.getRow().a);
                } else {
                    tq9 q = W2.q(wk9Var);
                    if (q != null) {
                        i = W2.m(q.b);
                    } else {
                        i = -1;
                    }
                    rl9Var = new rl9(i, selectionStart, selectionEnd, W2.getRow().a);
                }
            } else {
                if (wk9Var instanceof dk9) {
                    dk9Var = (dk9) wk9Var;
                } else {
                    ViewParent parent = wk9Var.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof dk9) {
                                dk9Var = (dk9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            dk9Var = null;
                            break;
                        }
                    }
                }
                if (dk9Var != null && dk9Var.getRow() != null) {
                    rl9Var = new rl9(-1, selectionStart, selectionEnd, dk9Var.getRow().a);
                } else {
                    while (wk9Var != 0 && !(wk9Var instanceof dr9)) {
                        ViewParent parent2 = wk9Var.getParent();
                        if (parent2 instanceof View) {
                            wk9Var = (View) parent2;
                        } else {
                            wk9Var = 0;
                        }
                    }
                    if (wk9Var instanceof dr9) {
                        dr9 dr9Var = (dr9) wk9Var;
                        if (dr9Var.getRow() != null) {
                            rl9Var = new rl9(-1, selectionStart, selectionEnd, dr9Var.getRow().a);
                        }
                    }
                }
            }
            return new tl9(sl9VarArr2, rl9Var);
        }
        rl9Var = rl9.e;
        return new tl9(sl9VarArr2, rl9Var);
    }

    public final void c() {
        gl.r(this.g);
        if (this.e && !this.f) {
            tl9 b = b();
            this.e = false;
            tl9 tl9Var = this.d;
            if (tl9Var != null) {
                sl9[] sl9VarArr = tl9Var.a;
                sl9[] sl9VarArr2 = b.a;
                if (sl9VarArr.length == sl9VarArr2.length) {
                    for (int i = 0; i < sl9VarArr.length; i++) {
                        if (sl9VarArr[i] == sl9VarArr2[i]) {
                        }
                    }
                    return;
                }
            }
            tl9 tl9Var2 = this.d;
            ArrayDeque arrayDeque = this.b;
            arrayDeque.addLast(tl9Var2);
            while (arrayDeque.size() > 150) {
                arrayDeque.removeFirst();
            }
            this.c.clear();
            this.d = b;
            ((hn9) this.a.b).p3.E();
        }
    }

    public final void d() {
        gl.r(this.g);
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
        ba9 ba9Var = this.g;
        gl.r(ba9Var);
        gl.e3(ba9Var, 800L);
        ((hn9) this.a.b).p3.E();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        gl.r(this.g);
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
        tl9 tl9Var = (tl9) arrayDeque.removeLast();
        this.d = tl9Var;
        a(tl9Var);
    }

    public final void j() {
        gl.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((hn9) this.a.b).p3.E();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        tl9 tl9Var = (tl9) arrayDeque.removeLast();
        this.d = tl9Var;
        a(tl9Var);
    }
}
