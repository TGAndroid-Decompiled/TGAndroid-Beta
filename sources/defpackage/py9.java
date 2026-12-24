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
public final class py9 {
    public final r39 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final hy9 g = new hy9(this, (byte) 1);
    public oy9 d = b();

    public py9(r39 r39Var) {
        this.a = r39Var;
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

    public final void a(defpackage.oy9 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.py9.a(oy9):void");
    }

    public final oy9 b() {
        my9 my9Var;
        ww9 ww9Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        ny9[] ny9VarArr;
        r39 r39Var = this.a;
        ArrayList arrayList3 = ((b0a) r39Var.b).w3;
        HashMap hashMap = new HashMap();
        oy9 oy9Var = this.d;
        if (oy9Var != null) {
            for (ny9 ny9Var : oy9Var.a) {
                hashMap.put(Long.valueOf(ny9Var.a), ny9Var);
            }
        }
        ny9[] ny9VarArr2 = new ny9[arrayList3.size()];
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            nn0 nn0Var = (nn0) arrayList3.get(i2);
            TL_iv.PageBlock pageBlock = nn0Var.b;
            ArrayList arrayList4 = nn0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            ny9 ny9Var2 = (ny9) hashMap.get(Long.valueOf(nn0Var.a));
            if (ny9Var2 != null && ny9Var2.c == nn0Var.c && ny9Var2.d == nn0Var.d && ny9Var2.e == nn0Var.e && ny9Var2.f == nn0Var.f && ny9Var2.g == nn0Var.i && ny9Var2.h == nn0Var.g) {
                ArrayList arrayList5 = ny9Var2.i;
                ArrayList arrayList6 = nn0Var.h;
                if (arrayList5 != arrayList6) {
                    if (arrayList5 != null && arrayList6 != null && arrayList5.size() == arrayList6.size()) {
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            if (arrayList5.get(i3) != arrayList6.get(i3)) {
                                break;
                            }
                        }
                    }
                }
                if (ny9Var2.j.equals(arrayList4) && Arrays.equals(ny9Var2.b, byteArray)) {
                    ny9VarArr2[i2] = ny9Var2;
                    arrayList = arrayList3;
                    i2++;
                    arrayList3 = arrayList;
                }
            }
            long j = nn0Var.a;
            int i4 = nn0Var.c;
            int i5 = nn0Var.d;
            boolean z = nn0Var.e;
            boolean z2 = nn0Var.f;
            boolean z3 = nn0Var.i;
            arrayList = arrayList3;
            ae7 ae7Var = nn0Var.g;
            if (nn0Var.h != null) {
                arrayList2 = new ArrayList(nn0Var.h);
            } else {
                arrayList2 = null;
            }
            ny9VarArr2[i2] = new ny9(j, byteArray, i4, i5, z, z2, z3, ae7Var, arrayList2, new ArrayList(arrayList4));
            i2++;
            arrayList3 = arrayList;
        }
        View findFocus = ((b0a) r39Var.b).findFocus();
        if (findFocus instanceof px9) {
            px9 px9Var = (px9) findFocus;
            int selectionStart = px9Var.getSelectionStart();
            int selectionEnd = px9Var.getSelectionEnd();
            j3a Y2 = b0a.Y2(px9Var);
            if (Y2 != null && Y2.getRow() != null) {
                if (px9Var == Y2.getTitleEditText()) {
                    my9Var = new my9(0, selectionStart, selectionEnd, Y2.getRow().a);
                } else {
                    m3a q = Y2.q(px9Var);
                    if (q != null) {
                        i = Y2.l(q.b);
                    } else {
                        i = -1;
                    }
                    my9Var = new my9(i, selectionStart, selectionEnd, Y2.getRow().a);
                }
            } else {
                if (px9Var instanceof ww9) {
                    ww9Var = (ww9) px9Var;
                } else {
                    ViewParent parent = px9Var.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof ww9) {
                                ww9Var = (ww9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            ww9Var = null;
                            break;
                        }
                    }
                }
                if (ww9Var != null && ww9Var.getRow() != null) {
                    my9Var = new my9(-1, selectionStart, selectionEnd, ww9Var.getRow().a);
                } else {
                    while (px9Var != 0 && !(px9Var instanceof w3a)) {
                        ViewParent parent2 = px9Var.getParent();
                        if (parent2 instanceof View) {
                            px9Var = (View) parent2;
                        } else {
                            px9Var = 0;
                        }
                    }
                    if (px9Var instanceof w3a) {
                        w3a w3aVar = (w3a) px9Var;
                        if (w3aVar.getRow() != null) {
                            my9Var = new my9(-1, selectionStart, selectionEnd, w3aVar.getRow().a);
                        }
                    }
                }
            }
            return new oy9(ny9VarArr2, my9Var);
        }
        my9Var = my9.e;
        return new oy9(ny9VarArr2, my9Var);
    }

    public final void c() {
        cn.r(this.g);
        if (this.e && !this.f) {
            oy9 b = b();
            this.e = false;
            oy9 oy9Var = this.d;
            if (oy9Var != null) {
                ny9[] ny9VarArr = oy9Var.a;
                ny9[] ny9VarArr2 = b.a;
                if (ny9VarArr.length == ny9VarArr2.length) {
                    for (int i = 0; i < ny9VarArr.length; i++) {
                        if (ny9VarArr[i] == ny9VarArr2[i]) {
                        }
                    }
                    return;
                }
            }
            oy9 oy9Var2 = this.d;
            ArrayDeque arrayDeque = this.b;
            arrayDeque.addLast(oy9Var2);
            while (arrayDeque.size() > 150) {
                arrayDeque.removeFirst();
            }
            this.c.clear();
            this.d = b;
            ((b0a) this.a.b).s3.Y();
        }
    }

    public final void d() {
        cn.r(this.g);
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
        hy9 hy9Var = this.g;
        cn.r(hy9Var);
        cn.h3(hy9Var, 800L);
        ((b0a) this.a.b).s3.Y();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        cn.r(this.g);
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
        oy9 oy9Var = (oy9) arrayDeque.removeLast();
        this.d = oy9Var;
        a(oy9Var);
    }

    public final void j() {
        cn.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((b0a) this.a.b).s3.Y();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        oy9 oy9Var = (oy9) arrayDeque.removeLast();
        this.d = oy9Var;
        a(oy9Var);
    }
}
