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
public final class ox9 {
    public final r29 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final ov9 g = new ov9(this, (byte) 3);
    public nx9 d = b();

    public ox9(r29 r29Var) {
        this.a = r29Var;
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

    public final void a(defpackage.nx9 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ox9.a(nx9):void");
    }

    public final nx9 b() {
        lx9 lx9Var;
        wv9 wv9Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        mx9[] mx9VarArr;
        r29 r29Var = this.a;
        ArrayList arrayList3 = ((az9) r29Var.b).w3;
        HashMap hashMap = new HashMap();
        nx9 nx9Var = this.d;
        if (nx9Var != null) {
            for (mx9 mx9Var : nx9Var.a) {
                hashMap.put(Long.valueOf(mx9Var.a), mx9Var);
            }
        }
        mx9[] mx9VarArr2 = new mx9[arrayList3.size()];
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            mn0 mn0Var = (mn0) arrayList3.get(i2);
            TL_iv.PageBlock pageBlock = mn0Var.b;
            ArrayList arrayList4 = mn0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            mx9 mx9Var2 = (mx9) hashMap.get(Long.valueOf(mn0Var.a));
            if (mx9Var2 != null && mx9Var2.c == mn0Var.c && mx9Var2.d == mn0Var.d && mx9Var2.e == mn0Var.e && mx9Var2.f == mn0Var.f && mx9Var2.g == mn0Var.i && mx9Var2.h == mn0Var.g) {
                ArrayList arrayList5 = mx9Var2.i;
                ArrayList arrayList6 = mn0Var.h;
                if (arrayList5 != arrayList6) {
                    if (arrayList5 != null && arrayList6 != null && arrayList5.size() == arrayList6.size()) {
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            if (arrayList5.get(i3) != arrayList6.get(i3)) {
                                break;
                            }
                        }
                    }
                }
                if (mx9Var2.j.equals(arrayList4) && Arrays.equals(mx9Var2.b, byteArray)) {
                    mx9VarArr2[i2] = mx9Var2;
                    arrayList = arrayList3;
                    i2++;
                    arrayList3 = arrayList;
                }
            }
            long j = mn0Var.a;
            int i4 = mn0Var.c;
            int i5 = mn0Var.d;
            boolean z = mn0Var.e;
            boolean z2 = mn0Var.f;
            boolean z3 = mn0Var.i;
            arrayList = arrayList3;
            ld7 ld7Var = mn0Var.g;
            if (mn0Var.h != null) {
                arrayList2 = new ArrayList(mn0Var.h);
            } else {
                arrayList2 = null;
            }
            mx9VarArr2[i2] = new mx9(j, byteArray, i4, i5, z, z2, z3, ld7Var, arrayList2, new ArrayList(arrayList4));
            i2++;
            arrayList3 = arrayList;
        }
        View findFocus = ((az9) r29Var.b).findFocus();
        if (findFocus instanceof pw9) {
            pw9 pw9Var = (pw9) findFocus;
            int selectionStart = pw9Var.getSelectionStart();
            int selectionEnd = pw9Var.getSelectionEnd();
            i2a Z2 = az9.Z2(pw9Var);
            if (Z2 != null && Z2.getRow() != null) {
                if (pw9Var == Z2.getTitleEditText()) {
                    lx9Var = new lx9(0, selectionStart, selectionEnd, Z2.getRow().a);
                } else {
                    l2a q = Z2.q(pw9Var);
                    if (q != null) {
                        i = Z2.l(q.b);
                    } else {
                        i = -1;
                    }
                    lx9Var = new lx9(i, selectionStart, selectionEnd, Z2.getRow().a);
                }
            } else {
                if (pw9Var instanceof wv9) {
                    wv9Var = (wv9) pw9Var;
                } else {
                    ViewParent parent = pw9Var.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof wv9) {
                                wv9Var = (wv9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            wv9Var = null;
                            break;
                        }
                    }
                }
                if (wv9Var != null && wv9Var.getRow() != null) {
                    lx9Var = new lx9(-1, selectionStart, selectionEnd, wv9Var.getRow().a);
                } else {
                    while (pw9Var != 0 && !(pw9Var instanceof v2a)) {
                        ViewParent parent2 = pw9Var.getParent();
                        if (parent2 instanceof View) {
                            pw9Var = (View) parent2;
                        } else {
                            pw9Var = 0;
                        }
                    }
                    if (pw9Var instanceof v2a) {
                        v2a v2aVar = (v2a) pw9Var;
                        if (v2aVar.getRow() != null) {
                            lx9Var = new lx9(-1, selectionStart, selectionEnd, v2aVar.getRow().a);
                        }
                    }
                }
            }
            return new nx9(mx9VarArr2, lx9Var);
        }
        lx9Var = lx9.e;
        return new nx9(mx9VarArr2, lx9Var);
    }

    public final void c() {
        cn.r(this.g);
        if (this.e && !this.f) {
            nx9 b = b();
            this.e = false;
            nx9 nx9Var = this.d;
            if (nx9Var != null) {
                mx9[] mx9VarArr = nx9Var.a;
                mx9[] mx9VarArr2 = b.a;
                if (mx9VarArr.length == mx9VarArr2.length) {
                    for (int i = 0; i < mx9VarArr.length; i++) {
                        if (mx9VarArr[i] == mx9VarArr2[i]) {
                        }
                    }
                    return;
                }
            }
            nx9 nx9Var2 = this.d;
            ArrayDeque arrayDeque = this.b;
            arrayDeque.addLast(nx9Var2);
            while (arrayDeque.size() > 150) {
                arrayDeque.removeFirst();
            }
            this.c.clear();
            this.d = b;
            ((az9) this.a.b).s3.Y();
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
        ov9 ov9Var = this.g;
        cn.r(ov9Var);
        cn.h3(ov9Var, 800L);
        ((az9) this.a.b).s3.Y();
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
        nx9 nx9Var = (nx9) arrayDeque.removeLast();
        this.d = nx9Var;
        a(nx9Var);
    }

    public final void j() {
        cn.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((az9) this.a.b).s3.Y();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        nx9 nx9Var = (nx9) arrayDeque.removeLast();
        this.d = nx9Var;
        a(nx9Var);
    }
}
