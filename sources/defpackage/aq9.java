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
public final class aq9 {
    public final c09 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final j49 g = new j49(this, (byte) 25);
    public zp9 d = b();

    public aq9(c09 c09Var) {
        this.a = c09Var;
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

    public final void a(defpackage.zp9 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq9.a(zp9):void");
    }

    public final zp9 b() {
        xp9 xp9Var;
        ho9 ho9Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        yp9[] yp9VarArr;
        c09 c09Var = this.a;
        ArrayList arrayList3 = ((mr9) c09Var.b).u3;
        HashMap hashMap = new HashMap();
        zp9 zp9Var = this.d;
        if (zp9Var != null) {
            for (yp9 yp9Var : zp9Var.a) {
                hashMap.put(Long.valueOf(yp9Var.a), yp9Var);
            }
        }
        yp9[] yp9VarArr2 = new yp9[arrayList3.size()];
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
            yp9 yp9Var2 = (yp9) hashMap.get(Long.valueOf(wl0Var.a));
            if (yp9Var2 != null && yp9Var2.c == wl0Var.c && yp9Var2.d == wl0Var.d && yp9Var2.e == wl0Var.e && yp9Var2.f == wl0Var.f && yp9Var2.g == wl0Var.i && yp9Var2.h == wl0Var.g) {
                ArrayList arrayList5 = yp9Var2.i;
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
                if (yp9Var2.j.equals(arrayList4) && Arrays.equals(yp9Var2.b, byteArray)) {
                    yp9VarArr2[i2] = yp9Var2;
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
            x67 x67Var = wl0Var.g;
            if (wl0Var.h != null) {
                arrayList2 = new ArrayList(wl0Var.h);
            } else {
                arrayList2 = null;
            }
            yp9VarArr2[i2] = new yp9(j, byteArray, i4, i5, z, z2, z3, x67Var, arrayList2, new ArrayList(arrayList4));
            i2++;
            arrayList3 = arrayList;
        }
        View findFocus = ((mr9) c09Var.b).findFocus();
        if (findFocus instanceof bp9) {
            bp9 bp9Var = (bp9) findFocus;
            int selectionStart = bp9Var.getSelectionStart();
            int selectionEnd = bp9Var.getSelectionEnd();
            wu9 X2 = mr9.X2(bp9Var);
            if (X2 != null && X2.getRow() != null) {
                if (bp9Var == X2.getTitleEditText()) {
                    xp9Var = new xp9(0, selectionStart, selectionEnd, X2.getRow().a);
                } else {
                    zu9 q = X2.q(bp9Var);
                    if (q != null) {
                        i = X2.l(q.b);
                    } else {
                        i = -1;
                    }
                    xp9Var = new xp9(i, selectionStart, selectionEnd, X2.getRow().a);
                }
            } else {
                if (bp9Var instanceof ho9) {
                    ho9Var = (ho9) bp9Var;
                } else {
                    ViewParent parent = bp9Var.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof ho9) {
                                ho9Var = (ho9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            ho9Var = null;
                            break;
                        }
                    }
                }
                if (ho9Var != null && ho9Var.getRow() != null) {
                    xp9Var = new xp9(-1, selectionStart, selectionEnd, ho9Var.getRow().a);
                } else {
                    while (bp9Var != 0 && !(bp9Var instanceof jv9)) {
                        ViewParent parent2 = bp9Var.getParent();
                        if (parent2 instanceof View) {
                            bp9Var = (View) parent2;
                        } else {
                            bp9Var = 0;
                        }
                    }
                    if (bp9Var instanceof jv9) {
                        jv9 jv9Var = (jv9) bp9Var;
                        if (jv9Var.getRow() != null) {
                            xp9Var = new xp9(-1, selectionStart, selectionEnd, jv9Var.getRow().a);
                        }
                    }
                }
            }
            return new zp9(yp9VarArr2, xp9Var);
        }
        xp9Var = xp9.e;
        return new zp9(yp9VarArr2, xp9Var);
    }

    public final void c() {
        bm.r(this.g);
        if (this.e && !this.f) {
            zp9 b = b();
            this.e = false;
            zp9 zp9Var = this.d;
            if (zp9Var != null) {
                yp9[] yp9VarArr = zp9Var.a;
                yp9[] yp9VarArr2 = b.a;
                if (yp9VarArr.length == yp9VarArr2.length) {
                    for (int i = 0; i < yp9VarArr.length; i++) {
                        if (yp9VarArr[i] == yp9VarArr2[i]) {
                        }
                    }
                    return;
                }
            }
            zp9 zp9Var2 = this.d;
            ArrayDeque arrayDeque = this.b;
            arrayDeque.addLast(zp9Var2);
            while (arrayDeque.size() > 150) {
                arrayDeque.removeFirst();
            }
            this.c.clear();
            this.d = b;
            ((mr9) this.a.b).q3.H();
        }
    }

    public final void d() {
        bm.r(this.g);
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
        j49 j49Var = this.g;
        bm.r(j49Var);
        bm.g3(j49Var, 800L);
        ((mr9) this.a.b).q3.H();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        bm.r(this.g);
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
        zp9 zp9Var = (zp9) arrayDeque.removeLast();
        this.d = zp9Var;
        a(zp9Var);
    }

    public final void j() {
        bm.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((mr9) this.a.b).q3.H();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        zp9 zp9Var = (zp9) arrayDeque.removeLast();
        this.d = zp9Var;
        a(zp9Var);
    }
}
