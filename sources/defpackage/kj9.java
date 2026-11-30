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
public final class kj9 {
    public final t29 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final d89 g = new d89(this, (byte) 9);
    public jj9 d = b();

    public kj9(t29 t29Var) {
        this.a = t29Var;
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

    public final void a(defpackage.jj9 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kj9.a(jj9):void");
    }

    public final jj9 b() {
        hj9 hj9Var;
        th9 th9Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        ij9[] ij9VarArr;
        t29 t29Var = this.a;
        ArrayList arrayList3 = ((xk9) t29Var.b).t3;
        HashMap hashMap = new HashMap();
        jj9 jj9Var = this.d;
        if (jj9Var != null) {
            for (ij9 ij9Var : jj9Var.a) {
                hashMap.put(Long.valueOf(ij9Var.a), ij9Var);
            }
        }
        ij9[] ij9VarArr2 = new ij9[arrayList3.size()];
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            mk0 mk0Var = (mk0) arrayList3.get(i2);
            TL_iv.PageBlock pageBlock = mk0Var.b;
            ArrayList arrayList4 = mk0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            ij9 ij9Var2 = (ij9) hashMap.get(Long.valueOf(mk0Var.a));
            if (ij9Var2 != null && ij9Var2.c == mk0Var.c && ij9Var2.d == mk0Var.d && ij9Var2.e == mk0Var.e && ij9Var2.f == mk0Var.f && ij9Var2.g == mk0Var.i && ij9Var2.h == mk0Var.g) {
                ArrayList arrayList5 = ij9Var2.i;
                ArrayList arrayList6 = mk0Var.h;
                if (arrayList5 != arrayList6) {
                    if (arrayList5 != null && arrayList6 != null && arrayList5.size() == arrayList6.size()) {
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            if (arrayList5.get(i3) != arrayList6.get(i3)) {
                                break;
                            }
                        }
                    }
                }
                if (ij9Var2.j.equals(arrayList4) && Arrays.equals(ij9Var2.b, byteArray)) {
                    ij9VarArr2[i2] = ij9Var2;
                    arrayList = arrayList3;
                    i2++;
                    arrayList3 = arrayList;
                }
            }
            long j = mk0Var.a;
            int i4 = mk0Var.c;
            int i5 = mk0Var.d;
            boolean z = mk0Var.e;
            boolean z2 = mk0Var.f;
            boolean z3 = mk0Var.i;
            arrayList = arrayList3;
            t17 t17Var = mk0Var.g;
            if (mk0Var.h != null) {
                arrayList2 = new ArrayList(mk0Var.h);
            } else {
                arrayList2 = null;
            }
            ij9VarArr2[i2] = new ij9(j, byteArray, i4, i5, z, z2, z3, t17Var, arrayList2, new ArrayList(arrayList4));
            i2++;
            arrayList3 = arrayList;
        }
        View findFocus = ((xk9) t29Var.b).findFocus();
        if (findFocus instanceof mi9) {
            mi9 mi9Var = (mi9) findFocus;
            int selectionStart = mi9Var.getSelectionStart();
            int selectionEnd = mi9Var.getSelectionEnd();
            fo9 T2 = xk9.T2(mi9Var);
            if (T2 != null && T2.getRow() != null) {
                if (mi9Var == T2.getTitleEditText()) {
                    hj9Var = new hj9(0, selectionStart, selectionEnd, T2.getRow().a);
                } else {
                    io9 q = T2.q(mi9Var);
                    if (q != null) {
                        i = T2.m(q.b);
                    } else {
                        i = -1;
                    }
                    hj9Var = new hj9(i, selectionStart, selectionEnd, T2.getRow().a);
                }
            } else {
                if (mi9Var instanceof th9) {
                    th9Var = (th9) mi9Var;
                } else {
                    ViewParent parent = mi9Var.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof th9) {
                                th9Var = (th9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            th9Var = null;
                            break;
                        }
                    }
                }
                if (th9Var != null && th9Var.getRow() != null) {
                    hj9Var = new hj9(-1, selectionStart, selectionEnd, th9Var.getRow().a);
                } else {
                    while (mi9Var != 0 && !(mi9Var instanceof so9)) {
                        ViewParent parent2 = mi9Var.getParent();
                        if (parent2 instanceof View) {
                            mi9Var = (View) parent2;
                        } else {
                            mi9Var = 0;
                        }
                    }
                    if (mi9Var instanceof so9) {
                        so9 so9Var = (so9) mi9Var;
                        if (so9Var.getRow() != null) {
                            hj9Var = new hj9(-1, selectionStart, selectionEnd, so9Var.getRow().a);
                        }
                    }
                }
            }
            return new jj9(ij9VarArr2, hj9Var);
        }
        hj9Var = hj9.e;
        return new jj9(ij9VarArr2, hj9Var);
    }

    public final void c() {
        gl.r(this.g);
        if (this.e && !this.f) {
            jj9 b = b();
            this.e = false;
            jj9 jj9Var = this.d;
            if (jj9Var != null) {
                ij9[] ij9VarArr = jj9Var.a;
                ij9[] ij9VarArr2 = b.a;
                if (ij9VarArr.length == ij9VarArr2.length) {
                    for (int i = 0; i < ij9VarArr.length; i++) {
                        if (ij9VarArr[i] == ij9VarArr2[i]) {
                        }
                    }
                    return;
                }
            }
            jj9 jj9Var2 = this.d;
            ArrayDeque arrayDeque = this.b;
            arrayDeque.addLast(jj9Var2);
            while (arrayDeque.size() > 150) {
                arrayDeque.removeFirst();
            }
            this.c.clear();
            this.d = b;
            ((xk9) this.a.b).p3.R();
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
        d89 d89Var = this.g;
        gl.r(d89Var);
        gl.e3(d89Var, 800L);
        ((xk9) this.a.b).p3.R();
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
        jj9 jj9Var = (jj9) arrayDeque.removeLast();
        this.d = jj9Var;
        a(jj9Var);
    }

    public final void j() {
        gl.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((xk9) this.a.b).p3.R();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        jj9 jj9Var = (jj9) arrayDeque.removeLast();
        this.d = jj9Var;
        a(jj9Var);
    }
}
