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
public final class rn9 {
    public final ct8 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final l79 g = new l79(this, (byte) 17);
    public qn9 d = b();

    public rn9(ct8 ct8Var) {
        this.a = ct8Var;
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

    public final void a(defpackage.qn9 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rn9.a(qn9):void");
    }

    public final qn9 b() {
        on9 on9Var;
        am9 am9Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        pn9[] pn9VarArr;
        ct8 ct8Var = this.a;
        ArrayList arrayList3 = ((dp9) ct8Var.b).t3;
        HashMap hashMap = new HashMap();
        qn9 qn9Var = this.d;
        if (qn9Var != null) {
            for (pn9 pn9Var : qn9Var.a) {
                hashMap.put(Long.valueOf(pn9Var.a), pn9Var);
            }
        }
        pn9[] pn9VarArr2 = new pn9[arrayList3.size()];
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            kl0 kl0Var = (kl0) arrayList3.get(i2);
            TL_iv.PageBlock pageBlock = kl0Var.b;
            ArrayList arrayList4 = kl0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            pn9 pn9Var2 = (pn9) hashMap.get(Long.valueOf(kl0Var.a));
            if (pn9Var2 != null && pn9Var2.c == kl0Var.c && pn9Var2.d == kl0Var.d && pn9Var2.e == kl0Var.e && pn9Var2.f == kl0Var.f && pn9Var2.g == kl0Var.i && pn9Var2.h == kl0Var.g) {
                ArrayList arrayList5 = pn9Var2.i;
                ArrayList arrayList6 = kl0Var.h;
                if (arrayList5 != arrayList6) {
                    if (arrayList5 != null && arrayList6 != null && arrayList5.size() == arrayList6.size()) {
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            if (arrayList5.get(i3) != arrayList6.get(i3)) {
                                break;
                            }
                        }
                    }
                }
                if (pn9Var2.j.equals(arrayList4) && Arrays.equals(pn9Var2.b, byteArray)) {
                    pn9VarArr2[i2] = pn9Var2;
                    arrayList = arrayList3;
                    i2++;
                    arrayList3 = arrayList;
                }
            }
            long j = kl0Var.a;
            int i4 = kl0Var.c;
            int i5 = kl0Var.d;
            boolean z = kl0Var.e;
            boolean z2 = kl0Var.f;
            boolean z3 = kl0Var.i;
            arrayList = arrayList3;
            y47 y47Var = kl0Var.g;
            if (kl0Var.h != null) {
                arrayList2 = new ArrayList(kl0Var.h);
            } else {
                arrayList2 = null;
            }
            pn9VarArr2[i2] = new pn9(j, byteArray, i4, i5, z, z2, z3, y47Var, arrayList2, new ArrayList(arrayList4));
            i2++;
            arrayList3 = arrayList;
        }
        View findFocus = ((dp9) ct8Var.b).findFocus();
        if (findFocus instanceof tm9) {
            tm9 tm9Var = (tm9) findFocus;
            int selectionStart = tm9Var.getSelectionStart();
            int selectionEnd = tm9Var.getSelectionEnd();
            ls9 W2 = dp9.W2(tm9Var);
            if (W2 != null && W2.getRow() != null) {
                if (tm9Var == W2.getTitleEditText()) {
                    on9Var = new on9(0, selectionStart, selectionEnd, W2.getRow().a);
                } else {
                    os9 q = W2.q(tm9Var);
                    if (q != null) {
                        i = W2.l(q.b);
                    } else {
                        i = -1;
                    }
                    on9Var = new on9(i, selectionStart, selectionEnd, W2.getRow().a);
                }
            } else {
                if (tm9Var instanceof am9) {
                    am9Var = (am9) tm9Var;
                } else {
                    ViewParent parent = tm9Var.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof am9) {
                                am9Var = (am9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            am9Var = null;
                            break;
                        }
                    }
                }
                if (am9Var != null && am9Var.getRow() != null) {
                    on9Var = new on9(-1, selectionStart, selectionEnd, am9Var.getRow().a);
                } else {
                    while (tm9Var != 0 && !(tm9Var instanceof zs9)) {
                        ViewParent parent2 = tm9Var.getParent();
                        if (parent2 instanceof View) {
                            tm9Var = (View) parent2;
                        } else {
                            tm9Var = 0;
                        }
                    }
                    if (tm9Var instanceof zs9) {
                        zs9 zs9Var = (zs9) tm9Var;
                        if (zs9Var.getRow() != null) {
                            on9Var = new on9(-1, selectionStart, selectionEnd, zs9Var.getRow().a);
                        }
                    }
                }
            }
            return new qn9(pn9VarArr2, on9Var);
        }
        on9Var = on9.e;
        return new qn9(pn9VarArr2, on9Var);
    }

    public final void c() {
        pl.r(this.g);
        if (this.e && !this.f) {
            qn9 b = b();
            this.e = false;
            qn9 qn9Var = this.d;
            if (qn9Var != null) {
                pn9[] pn9VarArr = qn9Var.a;
                pn9[] pn9VarArr2 = b.a;
                if (pn9VarArr.length == pn9VarArr2.length) {
                    for (int i = 0; i < pn9VarArr.length; i++) {
                        if (pn9VarArr[i] == pn9VarArr2[i]) {
                        }
                    }
                    return;
                }
            }
            qn9 qn9Var2 = this.d;
            ArrayDeque arrayDeque = this.b;
            arrayDeque.addLast(qn9Var2);
            while (arrayDeque.size() > 150) {
                arrayDeque.removeFirst();
            }
            this.c.clear();
            this.d = b;
            ((dp9) this.a.b).p3.E();
        }
    }

    public final void d() {
        pl.r(this.g);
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
        l79 l79Var = this.g;
        pl.r(l79Var);
        pl.f3(l79Var, 800L);
        ((dp9) this.a.b).p3.E();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        pl.r(this.g);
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
        qn9 qn9Var = (qn9) arrayDeque.removeLast();
        this.d = qn9Var;
        a(qn9Var);
    }

    public final void j() {
        pl.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((dp9) this.a.b).p3.E();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        qn9 qn9Var = (qn9) arrayDeque.removeLast();
        this.d = qn9Var;
        a(qn9Var);
    }
}
