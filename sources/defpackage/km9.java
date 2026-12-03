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
public final class km9 {
    public final u59 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final ta9 g = new ta9(this, (byte) 12);
    public jm9 d = b();

    public km9(u59 u59Var) {
        this.a = u59Var;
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

    public final void a(defpackage.jm9 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km9.a(jm9):void");
    }

    public final jm9 b() {
        hm9 hm9Var;
        tk9 tk9Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        im9[] im9VarArr;
        u59 u59Var = this.a;
        ArrayList arrayList3 = ((xn9) u59Var.b).t3;
        HashMap hashMap = new HashMap();
        jm9 jm9Var = this.d;
        if (jm9Var != null) {
            for (im9 im9Var : jm9Var.a) {
                hashMap.put(Long.valueOf(im9Var.a), im9Var);
            }
        }
        im9[] im9VarArr2 = new im9[arrayList3.size()];
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            jl0 jl0Var = (jl0) arrayList3.get(i2);
            TL_iv.PageBlock pageBlock = jl0Var.b;
            ArrayList arrayList4 = jl0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            im9 im9Var2 = (im9) hashMap.get(Long.valueOf(jl0Var.a));
            if (im9Var2 != null && im9Var2.c == jl0Var.c && im9Var2.d == jl0Var.d && im9Var2.e == jl0Var.e && im9Var2.f == jl0Var.f && im9Var2.g == jl0Var.i && im9Var2.h == jl0Var.g) {
                ArrayList arrayList5 = im9Var2.i;
                ArrayList arrayList6 = jl0Var.h;
                if (arrayList5 != arrayList6) {
                    if (arrayList5 != null && arrayList6 != null && arrayList5.size() == arrayList6.size()) {
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            if (arrayList5.get(i3) != arrayList6.get(i3)) {
                                break;
                            }
                        }
                    }
                }
                if (im9Var2.j.equals(arrayList4) && Arrays.equals(im9Var2.b, byteArray)) {
                    im9VarArr2[i2] = im9Var2;
                    arrayList = arrayList3;
                    i2++;
                    arrayList3 = arrayList;
                }
            }
            long j = jl0Var.a;
            int i4 = jl0Var.c;
            int i5 = jl0Var.d;
            boolean z = jl0Var.e;
            boolean z2 = jl0Var.f;
            boolean z3 = jl0Var.i;
            arrayList = arrayList3;
            m47 m47Var = jl0Var.g;
            if (jl0Var.h != null) {
                arrayList2 = new ArrayList(jl0Var.h);
            } else {
                arrayList2 = null;
            }
            im9VarArr2[i2] = new im9(j, byteArray, i4, i5, z, z2, z3, m47Var, arrayList2, new ArrayList(arrayList4));
            i2++;
            arrayList3 = arrayList;
        }
        View findFocus = ((xn9) u59Var.b).findFocus();
        if (findFocus instanceof ml9) {
            ml9 ml9Var = (ml9) findFocus;
            int selectionStart = ml9Var.getSelectionStart();
            int selectionEnd = ml9Var.getSelectionEnd();
            gr9 X2 = xn9.X2(ml9Var);
            if (X2 != null && X2.getRow() != null) {
                if (ml9Var == X2.getTitleEditText()) {
                    hm9Var = new hm9(0, selectionStart, selectionEnd, X2.getRow().a);
                } else {
                    jr9 q = X2.q(ml9Var);
                    if (q != null) {
                        i = X2.l(q.b);
                    } else {
                        i = -1;
                    }
                    hm9Var = new hm9(i, selectionStart, selectionEnd, X2.getRow().a);
                }
            } else {
                if (ml9Var instanceof tk9) {
                    tk9Var = (tk9) ml9Var;
                } else {
                    ViewParent parent = ml9Var.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof tk9) {
                                tk9Var = (tk9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            tk9Var = null;
                            break;
                        }
                    }
                }
                if (tk9Var != null && tk9Var.getRow() != null) {
                    hm9Var = new hm9(-1, selectionStart, selectionEnd, tk9Var.getRow().a);
                } else {
                    while (ml9Var != 0 && !(ml9Var instanceof tr9)) {
                        ViewParent parent2 = ml9Var.getParent();
                        if (parent2 instanceof View) {
                            ml9Var = (View) parent2;
                        } else {
                            ml9Var = 0;
                        }
                    }
                    if (ml9Var instanceof tr9) {
                        tr9 tr9Var = (tr9) ml9Var;
                        if (tr9Var.getRow() != null) {
                            hm9Var = new hm9(-1, selectionStart, selectionEnd, tr9Var.getRow().a);
                        }
                    }
                }
            }
            return new jm9(im9VarArr2, hm9Var);
        }
        hm9Var = hm9.e;
        return new jm9(im9VarArr2, hm9Var);
    }

    public final void c() {
        ol.r(this.g);
        if (this.e && !this.f) {
            jm9 b = b();
            this.e = false;
            jm9 jm9Var = this.d;
            if (jm9Var != null) {
                im9[] im9VarArr = jm9Var.a;
                im9[] im9VarArr2 = b.a;
                if (im9VarArr.length == im9VarArr2.length) {
                    for (int i = 0; i < im9VarArr.length; i++) {
                        if (im9VarArr[i] == im9VarArr2[i]) {
                        }
                    }
                    return;
                }
            }
            jm9 jm9Var2 = this.d;
            ArrayDeque arrayDeque = this.b;
            arrayDeque.addLast(jm9Var2);
            while (arrayDeque.size() > 150) {
                arrayDeque.removeFirst();
            }
            this.c.clear();
            this.d = b;
            ((xn9) this.a.b).p3.L();
        }
    }

    public final void d() {
        ol.r(this.g);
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
        ta9 ta9Var = this.g;
        ol.r(ta9Var);
        ol.e3(ta9Var, 800L);
        ((xn9) this.a.b).p3.L();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        ol.r(this.g);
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
        jm9 jm9Var = (jm9) arrayDeque.removeLast();
        this.d = jm9Var;
        a(jm9Var);
    }

    public final void j() {
        ol.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((xn9) this.a.b).p3.L();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        jm9 jm9Var = (jm9) arrayDeque.removeLast();
        this.d = jm9Var;
        a(jm9Var);
    }
}
