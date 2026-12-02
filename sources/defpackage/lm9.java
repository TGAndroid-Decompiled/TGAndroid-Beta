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
public final class lm9 {
    public final v59 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final ua9 g = new ua9(this, (byte) 12);
    public km9 d = b();

    public lm9(v59 v59Var) {
        this.a = v59Var;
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

    public final void a(defpackage.km9 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lm9.a(km9):void");
    }

    public final km9 b() {
        im9 im9Var;
        uk9 uk9Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        jm9[] jm9VarArr;
        v59 v59Var = this.a;
        ArrayList arrayList3 = ((yn9) v59Var.b).t3;
        HashMap hashMap = new HashMap();
        km9 km9Var = this.d;
        if (km9Var != null) {
            for (jm9 jm9Var : km9Var.a) {
                hashMap.put(Long.valueOf(jm9Var.a), jm9Var);
            }
        }
        jm9[] jm9VarArr2 = new jm9[arrayList3.size()];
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
            jm9 jm9Var2 = (jm9) hashMap.get(Long.valueOf(jl0Var.a));
            if (jm9Var2 != null && jm9Var2.c == jl0Var.c && jm9Var2.d == jl0Var.d && jm9Var2.e == jl0Var.e && jm9Var2.f == jl0Var.f && jm9Var2.g == jl0Var.i && jm9Var2.h == jl0Var.g) {
                ArrayList arrayList5 = jm9Var2.i;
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
                if (jm9Var2.j.equals(arrayList4) && Arrays.equals(jm9Var2.b, byteArray)) {
                    jm9VarArr2[i2] = jm9Var2;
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
            n47 n47Var = jl0Var.g;
            if (jl0Var.h != null) {
                arrayList2 = new ArrayList(jl0Var.h);
            } else {
                arrayList2 = null;
            }
            jm9VarArr2[i2] = new jm9(j, byteArray, i4, i5, z, z2, z3, n47Var, arrayList2, new ArrayList(arrayList4));
            i2++;
            arrayList3 = arrayList;
        }
        View findFocus = ((yn9) v59Var.b).findFocus();
        if (findFocus instanceof nl9) {
            nl9 nl9Var = (nl9) findFocus;
            int selectionStart = nl9Var.getSelectionStart();
            int selectionEnd = nl9Var.getSelectionEnd();
            hr9 X2 = yn9.X2(nl9Var);
            if (X2 != null && X2.getRow() != null) {
                if (nl9Var == X2.getTitleEditText()) {
                    im9Var = new im9(0, selectionStart, selectionEnd, X2.getRow().a);
                } else {
                    kr9 q = X2.q(nl9Var);
                    if (q != null) {
                        i = X2.l(q.b);
                    } else {
                        i = -1;
                    }
                    im9Var = new im9(i, selectionStart, selectionEnd, X2.getRow().a);
                }
            } else {
                if (nl9Var instanceof uk9) {
                    uk9Var = (uk9) nl9Var;
                } else {
                    ViewParent parent = nl9Var.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof uk9) {
                                uk9Var = (uk9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            uk9Var = null;
                            break;
                        }
                    }
                }
                if (uk9Var != null && uk9Var.getRow() != null) {
                    im9Var = new im9(-1, selectionStart, selectionEnd, uk9Var.getRow().a);
                } else {
                    while (nl9Var != 0 && !(nl9Var instanceof ur9)) {
                        ViewParent parent2 = nl9Var.getParent();
                        if (parent2 instanceof View) {
                            nl9Var = (View) parent2;
                        } else {
                            nl9Var = 0;
                        }
                    }
                    if (nl9Var instanceof ur9) {
                        ur9 ur9Var = (ur9) nl9Var;
                        if (ur9Var.getRow() != null) {
                            im9Var = new im9(-1, selectionStart, selectionEnd, ur9Var.getRow().a);
                        }
                    }
                }
            }
            return new km9(jm9VarArr2, im9Var);
        }
        im9Var = im9.e;
        return new km9(jm9VarArr2, im9Var);
    }

    public final void c() {
        ol.r(this.g);
        if (this.e && !this.f) {
            km9 b = b();
            this.e = false;
            km9 km9Var = this.d;
            if (km9Var != null) {
                jm9[] jm9VarArr = km9Var.a;
                jm9[] jm9VarArr2 = b.a;
                if (jm9VarArr.length == jm9VarArr2.length) {
                    for (int i = 0; i < jm9VarArr.length; i++) {
                        if (jm9VarArr[i] == jm9VarArr2[i]) {
                        }
                    }
                    return;
                }
            }
            km9 km9Var2 = this.d;
            ArrayDeque arrayDeque = this.b;
            arrayDeque.addLast(km9Var2);
            while (arrayDeque.size() > 150) {
                arrayDeque.removeFirst();
            }
            this.c.clear();
            this.d = b;
            ((yn9) this.a.b).p3.L();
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
        ua9 ua9Var = this.g;
        ol.r(ua9Var);
        ol.e3(ua9Var, 800L);
        ((yn9) this.a.b).p3.L();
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
        km9 km9Var = (km9) arrayDeque.removeLast();
        this.d = km9Var;
        a(km9Var);
    }

    public final void j() {
        ol.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((yn9) this.a.b).p3.L();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        km9 km9Var = (km9) arrayDeque.removeLast();
        this.d = km9Var;
        a(km9Var);
    }
}
