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
public final class oo9 {
    public final fu8 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final b59 g = new b59(this, (byte) 21);
    public no9 d = b();

    public oo9(fu8 fu8Var) {
        this.a = fu8Var;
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

    public final void a(defpackage.no9 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oo9.a(no9):void");
    }

    public final no9 b() {
        lo9 lo9Var;
        wm9 wm9Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        mo9[] mo9VarArr;
        fu8 fu8Var = this.a;
        ArrayList arrayList3 = ((cq9) fu8Var.b).u3;
        HashMap hashMap = new HashMap();
        no9 no9Var = this.d;
        if (no9Var != null) {
            for (mo9 mo9Var : no9Var.a) {
                hashMap.put(Long.valueOf(mo9Var.a), mo9Var);
            }
        }
        mo9[] mo9VarArr2 = new mo9[arrayList3.size()];
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            wl0 wl0Var = (wl0) arrayList3.get(i2);
            TL_iv.PageBlock pageBlock = wl0Var.b;
            ArrayList arrayList4 = wl0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            mo9 mo9Var2 = (mo9) hashMap.get(Long.valueOf(wl0Var.a));
            if (mo9Var2 != null && mo9Var2.c == wl0Var.c && mo9Var2.d == wl0Var.d && mo9Var2.e == wl0Var.e && mo9Var2.f == wl0Var.f && mo9Var2.g == wl0Var.i && mo9Var2.h == wl0Var.g) {
                ArrayList arrayList5 = mo9Var2.i;
                ArrayList arrayList6 = wl0Var.h;
                if (arrayList5 != arrayList6) {
                    if (arrayList5 != null && arrayList6 != null && arrayList5.size() == arrayList6.size()) {
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            if (arrayList5.get(i3) != arrayList6.get(i3)) {
                                break;
                            }
                        }
                    }
                }
                if (mo9Var2.j.equals(arrayList4) && Arrays.equals(mo9Var2.b, byteArray)) {
                    mo9VarArr2[i2] = mo9Var2;
                    arrayList = arrayList3;
                    i2++;
                    arrayList3 = arrayList;
                }
            }
            long j = wl0Var.a;
            int i4 = wl0Var.c;
            int i5 = wl0Var.d;
            boolean z = wl0Var.e;
            boolean z2 = wl0Var.f;
            boolean z3 = wl0Var.i;
            arrayList = arrayList3;
            w57 w57Var = wl0Var.g;
            if (wl0Var.h != null) {
                arrayList2 = new ArrayList(wl0Var.h);
            } else {
                arrayList2 = null;
            }
            mo9VarArr2[i2] = new mo9(j, byteArray, i4, i5, z, z2, z3, w57Var, arrayList2, new ArrayList(arrayList4));
            i2++;
            arrayList3 = arrayList;
        }
        View findFocus = ((cq9) fu8Var.b).findFocus();
        if (findFocus instanceof pn9) {
            pn9 pn9Var = (pn9) findFocus;
            int selectionStart = pn9Var.getSelectionStart();
            int selectionEnd = pn9Var.getSelectionEnd();
            kt9 X2 = cq9.X2(pn9Var);
            if (X2 != null && X2.getRow() != null) {
                if (pn9Var == X2.getTitleEditText()) {
                    lo9Var = new lo9(0, selectionStart, selectionEnd, X2.getRow().a);
                } else {
                    nt9 q = X2.q(pn9Var);
                    if (q != null) {
                        i = X2.l(q.b);
                    } else {
                        i = -1;
                    }
                    lo9Var = new lo9(i, selectionStart, selectionEnd, X2.getRow().a);
                }
            } else {
                if (pn9Var instanceof wm9) {
                    wm9Var = (wm9) pn9Var;
                } else {
                    ViewParent parent = pn9Var.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof wm9) {
                                wm9Var = (wm9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            wm9Var = null;
                            break;
                        }
                    }
                }
                if (wm9Var != null && wm9Var.getRow() != null) {
                    lo9Var = new lo9(-1, selectionStart, selectionEnd, wm9Var.getRow().a);
                } else {
                    while (pn9Var != 0 && !(pn9Var instanceof xt9)) {
                        ViewParent parent2 = pn9Var.getParent();
                        if (parent2 instanceof View) {
                            pn9Var = (View) parent2;
                        } else {
                            pn9Var = 0;
                        }
                    }
                    if (pn9Var instanceof xt9) {
                        xt9 xt9Var = (xt9) pn9Var;
                        if (xt9Var.getRow() != null) {
                            lo9Var = new lo9(-1, selectionStart, selectionEnd, xt9Var.getRow().a);
                        }
                    }
                }
            }
            return new no9(mo9VarArr2, lo9Var);
        }
        lo9Var = lo9.e;
        return new no9(mo9VarArr2, lo9Var);
    }

    public final void c() {
        am.r(this.g);
        if (this.e && !this.f) {
            no9 b = b();
            this.e = false;
            no9 no9Var = this.d;
            if (no9Var != null) {
                mo9[] mo9VarArr = no9Var.a;
                mo9[] mo9VarArr2 = b.a;
                if (mo9VarArr.length == mo9VarArr2.length) {
                    for (int i = 0; i < mo9VarArr.length; i++) {
                        if (mo9VarArr[i] == mo9VarArr2[i]) {
                        }
                    }
                    return;
                }
            }
            no9 no9Var2 = this.d;
            ArrayDeque arrayDeque = this.b;
            arrayDeque.addLast(no9Var2);
            while (arrayDeque.size() > 150) {
                arrayDeque.removeFirst();
            }
            this.c.clear();
            this.d = b;
            ((cq9) this.a.b).q3.L();
        }
    }

    public final void d() {
        am.r(this.g);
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
        b59 b59Var = this.g;
        am.r(b59Var);
        am.g3(b59Var, 800L);
        ((cq9) this.a.b).q3.L();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        am.r(this.g);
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
        no9 no9Var = (no9) arrayDeque.removeLast();
        this.d = no9Var;
        a(no9Var);
    }

    public final void j() {
        am.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((cq9) this.a.b).q3.L();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        no9 no9Var = (no9) arrayDeque.removeLast();
        this.d = no9Var;
        a(no9Var);
    }
}
