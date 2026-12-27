package defpackage;

import android.view.View;
import android.view.ViewParent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class iy9 {
    public final zl8 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final ay9 g = new ay9(this, (byte) 1);
    public hy9 d = b();

    public iy9(zl8 zl8Var) {
        this.a = zl8Var;
    }

    public static void e(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            if (pageBlock.text == null) {
                pageBlock.text = new TL_iv.textEmpty();
            }
            if (pageBlock.caption == null) {
                ?? tLObject = new TLObject();
                tLObject.text = new TL_iv.textEmpty();
                tLObject.credit = new TL_iv.textEmpty();
                pageBlock.caption = tLObject;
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
                ArrayList<l6c> arrayList2 = pageblocktable.rows;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    pageblocktable.rows = arrayList2;
                }
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    l6c l6cVar = arrayList2.get(i3);
                    i3++;
                    l6c l6cVar2 = l6cVar;
                    if (l6cVar2 != null) {
                        ArrayList<TL_iv.pageTableCell> arrayList3 = l6cVar2.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            l6cVar2.cells = arrayList3;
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

    public final void a(defpackage.hy9 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy9.a(hy9):void");
    }

    public final hy9 b() {
        fy9 fy9Var;
        pw9 pw9Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        gy9[] gy9VarArr;
        zl8 zl8Var = this.a;
        ArrayList arrayList3 = ((uz9) zl8Var.b).w3;
        HashMap hashMap = new HashMap();
        hy9 hy9Var = this.d;
        if (hy9Var != null) {
            for (gy9 gy9Var : hy9Var.a) {
                hashMap.put(Long.valueOf(gy9Var.a), gy9Var);
            }
        }
        gy9[] gy9VarArr2 = new gy9[arrayList3.size()];
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            jn0 jn0Var = (jn0) arrayList3.get(i2);
            TL_iv.PageBlock pageBlock = jn0Var.b;
            ArrayList arrayList4 = jn0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            gy9 gy9Var2 = (gy9) hashMap.get(Long.valueOf(jn0Var.a));
            if (gy9Var2 != null && gy9Var2.c == jn0Var.c && gy9Var2.d == jn0Var.d && gy9Var2.e == jn0Var.e && gy9Var2.f == jn0Var.f && gy9Var2.g == jn0Var.i && gy9Var2.h == jn0Var.g) {
                ArrayList arrayList5 = gy9Var2.i;
                ArrayList arrayList6 = jn0Var.h;
                if (arrayList5 != arrayList6) {
                    if (arrayList5 != null && arrayList6 != null && arrayList5.size() == arrayList6.size()) {
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            if (arrayList5.get(i3) != arrayList6.get(i3)) {
                                break;
                            }
                        }
                    }
                }
                if (gy9Var2.j.equals(arrayList4) && Arrays.equals(gy9Var2.b, byteArray)) {
                    gy9VarArr2[i2] = gy9Var2;
                    arrayList = arrayList3;
                    i2++;
                    arrayList3 = arrayList;
                }
            }
            long j = jn0Var.a;
            int i4 = jn0Var.c;
            int i5 = jn0Var.d;
            boolean z = jn0Var.e;
            boolean z2 = jn0Var.f;
            boolean z3 = jn0Var.i;
            arrayList = arrayList3;
            sd7 sd7Var = jn0Var.g;
            if (jn0Var.h != null) {
                arrayList2 = new ArrayList(jn0Var.h);
            } else {
                arrayList2 = null;
            }
            gy9VarArr2[i2] = new gy9(j, byteArray, i4, i5, z, z2, z3, sd7Var, arrayList2, new ArrayList(arrayList4));
            i2++;
            arrayList3 = arrayList;
        }
        View findFocus = ((uz9) zl8Var.b).findFocus();
        if (findFocus instanceof ix9) {
            ix9 ix9Var = (ix9) findFocus;
            int selectionStart = ix9Var.getSelectionStart();
            int selectionEnd = ix9Var.getSelectionEnd();
            c3a Z2 = uz9.Z2(ix9Var);
            if (Z2 != null && Z2.getRow() != null) {
                if (ix9Var == Z2.getTitleEditText()) {
                    fy9Var = new fy9(0, selectionStart, selectionEnd, Z2.getRow().a);
                } else {
                    f3a q = Z2.q(ix9Var);
                    if (q != null) {
                        i = Z2.l(q.b);
                    } else {
                        i = -1;
                    }
                    fy9Var = new fy9(i, selectionStart, selectionEnd, Z2.getRow().a);
                }
            } else {
                if (ix9Var instanceof pw9) {
                    pw9Var = (pw9) ix9Var;
                } else {
                    ViewParent parent = ix9Var.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof pw9) {
                                pw9Var = (pw9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            pw9Var = null;
                            break;
                        }
                    }
                }
                if (pw9Var != null && pw9Var.getRow() != null) {
                    fy9Var = new fy9(-1, selectionStart, selectionEnd, pw9Var.getRow().a);
                } else {
                    while (ix9Var != 0 && !(ix9Var instanceof p3a)) {
                        ViewParent parent2 = ix9Var.getParent();
                        if (parent2 instanceof View) {
                            ix9Var = (View) parent2;
                        } else {
                            ix9Var = 0;
                        }
                    }
                    if (ix9Var instanceof p3a) {
                        p3a p3aVar = (p3a) ix9Var;
                        if (p3aVar.getRow() != null) {
                            fy9Var = new fy9(-1, selectionStart, selectionEnd, p3aVar.getRow().a);
                        }
                    }
                }
            }
            return new hy9(gy9VarArr2, fy9Var);
        }
        fy9Var = fy9.e;
        return new hy9(gy9VarArr2, fy9Var);
    }

    public final void c() {
        an.r(this.g);
        if (this.e && !this.f) {
            hy9 b = b();
            this.e = false;
            hy9 hy9Var = this.d;
            if (hy9Var != null) {
                gy9[] gy9VarArr = hy9Var.a;
                gy9[] gy9VarArr2 = b.a;
                if (gy9VarArr.length == gy9VarArr2.length) {
                    for (int i = 0; i < gy9VarArr.length; i++) {
                        if (gy9VarArr[i] == gy9VarArr2[i]) {
                        }
                    }
                    return;
                }
            }
            hy9 hy9Var2 = this.d;
            ArrayDeque arrayDeque = this.b;
            arrayDeque.addLast(hy9Var2);
            while (arrayDeque.size() > 150) {
                arrayDeque.removeFirst();
            }
            this.c.clear();
            this.d = b;
            ((uz9) this.a.b).s3.A0();
        }
    }

    public final void d() {
        an.r(this.g);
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
        ay9 ay9Var = this.g;
        an.r(ay9Var);
        an.i3(ay9Var, 800L);
        ((uz9) this.a.b).s3.A0();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        an.r(this.g);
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
        hy9 hy9Var = (hy9) arrayDeque.removeLast();
        this.d = hy9Var;
        a(hy9Var);
    }

    public final void j() {
        an.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((uz9) this.a.b).s3.A0();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        hy9 hy9Var = (hy9) arrayDeque.removeLast();
        this.d = hy9Var;
        a(hy9Var);
    }
}
