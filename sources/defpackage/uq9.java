package defpackage;

import android.view.View;
import android.view.ViewParent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class uq9 {
    public final hj8 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final um9 g = new um9(this, (byte) 6);
    public tq9 d = b();

    public uq9(hj8 hj8Var) {
        this.a = hj8Var;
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
                    pageblockmap.geo = new TLObject();
                }
            } else if (pageBlock instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock;
                if (pageblocktable.title == null) {
                    pageblocktable.title = new TL_iv.textEmpty();
                }
                ArrayList<jkc> arrayList2 = pageblocktable.rows;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    pageblocktable.rows = arrayList2;
                }
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    jkc jkcVar = arrayList2.get(i3);
                    i3++;
                    jkc jkcVar2 = jkcVar;
                    if (jkcVar2 != null) {
                        ArrayList<ikc> arrayList3 = jkcVar2.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            jkcVar2.cells = arrayList3;
                        }
                        int size3 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            ikc ikcVar = arrayList3.get(i4);
                            i4++;
                            ikc ikcVar2 = ikcVar;
                            if (ikcVar2 != null && ikcVar2.text == null) {
                                ikcVar2.text = new TL_iv.textEmpty();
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

    public final void a(defpackage.tq9 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uq9.a(tq9):void");
    }

    public final tq9 b() {
        rq9 rq9Var;
        dp9 dp9Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        sq9[] sq9VarArr;
        hj8 hj8Var = this.a;
        ArrayList arrayList3 = ((fs9) hj8Var.b).w3;
        HashMap hashMap = new HashMap();
        tq9 tq9Var = this.d;
        if (tq9Var != null) {
            for (sq9 sq9Var : tq9Var.a) {
                hashMap.put(Long.valueOf(sq9Var.a), sq9Var);
            }
        }
        sq9[] sq9VarArr2 = new sq9[arrayList3.size()];
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            nm0 nm0Var = (nm0) arrayList3.get(i2);
            TL_iv.PageBlock pageBlock = nm0Var.b;
            ArrayList arrayList4 = nm0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            sq9 sq9Var2 = (sq9) hashMap.get(Long.valueOf(nm0Var.a));
            if (sq9Var2 != null && sq9Var2.c == nm0Var.c && sq9Var2.d == nm0Var.d && sq9Var2.e == nm0Var.e && sq9Var2.f == nm0Var.f && sq9Var2.g == nm0Var.i && sq9Var2.h == nm0Var.g) {
                ArrayList arrayList5 = sq9Var2.i;
                ArrayList arrayList6 = nm0Var.h;
                if (arrayList5 != arrayList6) {
                    if (arrayList5 != null && arrayList6 != null && arrayList5.size() == arrayList6.size()) {
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            if (arrayList5.get(i3) != arrayList6.get(i3)) {
                                break;
                            }
                        }
                    }
                }
                if (sq9Var2.j.equals(arrayList4) && Arrays.equals(sq9Var2.b, byteArray)) {
                    sq9VarArr2[i2] = sq9Var2;
                    arrayList = arrayList3;
                    i2++;
                    arrayList3 = arrayList;
                }
            }
            long j = nm0Var.a;
            int i4 = nm0Var.c;
            int i5 = nm0Var.d;
            boolean z = nm0Var.e;
            boolean z2 = nm0Var.f;
            boolean z3 = nm0Var.i;
            arrayList = arrayList3;
            c87 c87Var = nm0Var.g;
            if (nm0Var.h != null) {
                arrayList2 = new ArrayList(nm0Var.h);
            } else {
                arrayList2 = null;
            }
            sq9VarArr2[i2] = new sq9(j, byteArray, i4, i5, z, z2, z3, c87Var, arrayList2, new ArrayList(arrayList4));
            i2++;
            arrayList3 = arrayList;
        }
        View findFocus = ((fs9) hj8Var.b).findFocus();
        if (findFocus instanceof wp9) {
            wp9 wp9Var = (wp9) findFocus;
            int selectionStart = wp9Var.getSelectionStart();
            int selectionEnd = wp9Var.getSelectionEnd();
            ov9 Z2 = fs9.Z2(wp9Var);
            if (Z2 != null && Z2.getRow() != null) {
                if (wp9Var == Z2.getTitleEditText()) {
                    rq9Var = new rq9(0, selectionStart, selectionEnd, Z2.getRow().a);
                } else {
                    rv9 q = Z2.q(wp9Var);
                    if (q != null) {
                        i = Z2.l(q.b);
                    } else {
                        i = -1;
                    }
                    rq9Var = new rq9(i, selectionStart, selectionEnd, Z2.getRow().a);
                }
            } else {
                if (wp9Var instanceof dp9) {
                    dp9Var = (dp9) wp9Var;
                } else {
                    ViewParent parent = wp9Var.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof dp9) {
                                dp9Var = (dp9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            dp9Var = null;
                            break;
                        }
                    }
                }
                if (dp9Var != null && dp9Var.getRow() != null) {
                    rq9Var = new rq9(-1, selectionStart, selectionEnd, dp9Var.getRow().a);
                } else {
                    while (wp9Var != 0 && !(wp9Var instanceof bw9)) {
                        ViewParent parent2 = wp9Var.getParent();
                        if (parent2 instanceof View) {
                            wp9Var = (View) parent2;
                        } else {
                            wp9Var = 0;
                        }
                    }
                    if (wp9Var instanceof bw9) {
                        bw9 bw9Var = (bw9) wp9Var;
                        if (bw9Var.getRow() != null) {
                            rq9Var = new rq9(-1, selectionStart, selectionEnd, bw9Var.getRow().a);
                        }
                    }
                }
            }
            return new tq9(sq9VarArr2, rq9Var);
        }
        rq9Var = rq9.e;
        return new tq9(sq9VarArr2, rq9Var);
    }

    public final void c() {
        nm.r(this.g);
        if (this.e && !this.f) {
            tq9 b = b();
            this.e = false;
            tq9 tq9Var = this.d;
            if (tq9Var != null) {
                sq9[] sq9VarArr = tq9Var.a;
                sq9[] sq9VarArr2 = b.a;
                if (sq9VarArr.length == sq9VarArr2.length) {
                    for (int i = 0; i < sq9VarArr.length; i++) {
                        if (sq9VarArr[i] == sq9VarArr2[i]) {
                        }
                    }
                    return;
                }
            }
            tq9 tq9Var2 = this.d;
            ArrayDeque arrayDeque = this.b;
            arrayDeque.addLast(tq9Var2);
            while (arrayDeque.size() > 150) {
                arrayDeque.removeFirst();
            }
            this.c.clear();
            this.d = b;
            ((fs9) this.a.b).s3.c0();
        }
    }

    public final void d() {
        nm.r(this.g);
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
        um9 um9Var = this.g;
        nm.r(um9Var);
        nm.i3(um9Var, 800L);
        ((fs9) this.a.b).s3.c0();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        nm.r(this.g);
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
        tq9 tq9Var = (tq9) arrayDeque.removeLast();
        this.d = tq9Var;
        a(tq9Var);
    }

    public final void j() {
        nm.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((fs9) this.a.b).s3.c0();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        tq9 tq9Var = (tq9) arrayDeque.removeLast();
        this.d = tq9Var;
        a(tq9Var);
    }
}
