package defpackage;

import android.view.View;
import android.view.ViewParent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;
public final class dl9 {
    public final g88 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final jj9 g = new jj9(this, (byte) 3);
    public cl9 d = b();

    public dl9(g88 g88Var) {
        this.a = g88Var;
    }

    public static void e(wjc wjcVar) {
        if (wjcVar != null) {
            if (wjcVar.text == null) {
                wjcVar.text = new urc();
            }
            if (wjcVar.caption == null) {
                ?? tLObject = new TLObject();
                tLObject.text = new urc();
                tLObject.credit = new urc();
                wjcVar.caption = tLObject;
            }
            int i = 0;
            if (wjcVar instanceof dkc) {
                dkc dkcVar = (dkc) wjcVar;
                if (dkcVar.caption_text == null) {
                    dkcVar.caption_text = new urc();
                }
            } else if (wjcVar instanceof ekc) {
                ekc ekcVar = (ekc) wjcVar;
                ArrayList<wjc> arrayList = ekcVar.blocks;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    ekcVar.blocks = arrayList;
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    wjc wjcVar2 = arrayList.get(i2);
                    i2++;
                    e(wjcVar2);
                }
                if (ekcVar.caption_text == null) {
                    ekcVar.caption_text = new urc();
                }
            } else if (wjcVar instanceof mlc) {
                mlc mlcVar = (mlc) wjcVar;
                if (mlcVar.caption_text == null) {
                    mlcVar.caption_text = new urc();
                }
            }
            if (wjcVar instanceof llc) {
                llc llcVar = (llc) wjcVar;
                if (llcVar.language == null) {
                    llcVar.language = "";
                }
            } else if (wjcVar instanceof flc) {
                flc flcVar = (flc) wjcVar;
                if (flcVar.source == null) {
                    flcVar.source = "";
                }
            } else if (wjcVar instanceof elc) {
                elc elcVar = (elc) wjcVar;
                if (elcVar.geo == null) {
                    elcVar.geo = new TLObject();
                }
            } else if (wjcVar instanceof slc) {
                slc slcVar = (slc) wjcVar;
                if (slcVar.title == null) {
                    slcVar.title = new urc();
                }
                ArrayList<lmc> arrayList2 = slcVar.rows;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    slcVar.rows = arrayList2;
                }
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    lmc lmcVar = arrayList2.get(i3);
                    i3++;
                    lmc lmcVar2 = lmcVar;
                    if (lmcVar2 != null) {
                        ArrayList<kmc> arrayList3 = lmcVar2.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            lmcVar2.cells = arrayList3;
                        }
                        int size3 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            kmc kmcVar = arrayList3.get(i4);
                            i4++;
                            kmc kmcVar2 = kmcVar;
                            if (kmcVar2 != null && kmcVar2.text == null) {
                                kmcVar2.text = new urc();
                            }
                        }
                    }
                }
            } else if (wjcVar instanceof hkc) {
                hkc hkcVar = (hkc) wjcVar;
                ArrayList<TL_keyboard.PageButton> arrayList4 = hkcVar.buttons;
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList<>();
                    hkcVar.buttons = arrayList4;
                }
                int size4 = arrayList4.size();
                while (i < size4) {
                    TL_keyboard.PageButton pageButton = arrayList4.get(i);
                    i++;
                    TL_keyboard.PageButton pageButton2 = pageButton;
                    if (pageButton2 != null && pageButton2.text == null) {
                        pageButton2.text = new urc();
                    }
                }
            } else if (wjcVar instanceof jkc) {
                jkc jkcVar = (jkc) wjcVar;
                ArrayList<wjc> arrayList5 = jkcVar.items;
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList<>();
                    jkcVar.items = arrayList5;
                }
                int size5 = arrayList5.size();
                while (i < size5) {
                    wjc wjcVar3 = arrayList5.get(i);
                    i++;
                    e(wjcVar3);
                }
            } else if (wjcVar instanceof olc) {
                olc olcVar = (olc) wjcVar;
                ArrayList<wjc> arrayList6 = olcVar.items;
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList<>();
                    olcVar.items = arrayList6;
                }
                int size6 = arrayList6.size();
                while (i < size6) {
                    wjc wjcVar4 = arrayList6.get(i);
                    i++;
                    e(wjcVar4);
                }
            }
        }
    }

    public final void a(defpackage.cl9 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dl9.a(cl9):void");
    }

    public final cl9 b() {
        al9 al9Var;
        qj9 qj9Var;
        int i;
        ArrayList arrayList;
        ArrayList arrayList2;
        bl9[] bl9VarArr;
        g88 g88Var = this.a;
        ArrayList arrayList3 = ((om9) g88Var.b).w3;
        HashMap hashMap = new HashMap();
        cl9 cl9Var = this.d;
        if (cl9Var != null) {
            for (bl9 bl9Var : cl9Var.a) {
                hashMap.put(Long.valueOf(bl9Var.a), bl9Var);
            }
        }
        bl9[] bl9VarArr2 = new bl9[arrayList3.size()];
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            hm0 hm0Var = (hm0) arrayList3.get(i2);
            wjc wjcVar = hm0Var.b;
            ArrayList arrayList4 = hm0Var.k;
            e(wjcVar);
            SerializedData serializedData = new SerializedData(wjcVar.getObjectSize());
            wjcVar.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            bl9 bl9Var2 = (bl9) hashMap.get(Long.valueOf(hm0Var.a));
            if (bl9Var2 != null && bl9Var2.c == hm0Var.c && bl9Var2.d == hm0Var.d && bl9Var2.e == hm0Var.e && bl9Var2.f == hm0Var.f && bl9Var2.g == hm0Var.i && bl9Var2.h == hm0Var.g) {
                ArrayList arrayList5 = bl9Var2.i;
                ArrayList arrayList6 = hm0Var.h;
                if (arrayList5 != arrayList6) {
                    if (arrayList5 != null && arrayList6 != null && arrayList5.size() == arrayList6.size()) {
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            if (arrayList5.get(i3) != arrayList6.get(i3)) {
                                break;
                            }
                        }
                    }
                }
                if (bl9Var2.j.equals(arrayList4) && Arrays.equals(bl9Var2.b, byteArray)) {
                    bl9VarArr2[i2] = bl9Var2;
                    arrayList = arrayList3;
                    i2++;
                    arrayList3 = arrayList;
                }
            }
            long j = hm0Var.a;
            int i4 = hm0Var.c;
            int i5 = hm0Var.d;
            boolean z = hm0Var.e;
            boolean z2 = hm0Var.f;
            boolean z3 = hm0Var.i;
            arrayList = arrayList3;
            f47 f47Var = hm0Var.g;
            if (hm0Var.h != null) {
                arrayList2 = new ArrayList(hm0Var.h);
            } else {
                arrayList2 = null;
            }
            bl9VarArr2[i2] = new bl9(j, byteArray, i4, i5, z, z2, z3, f47Var, arrayList2, new ArrayList(arrayList4));
            i2++;
            arrayList3 = arrayList;
        }
        View findFocus = ((om9) g88Var.b).findFocus();
        if (findFocus instanceof gk9) {
            gk9 gk9Var = (gk9) findFocus;
            int selectionStart = gk9Var.getSelectionStart();
            int selectionEnd = gk9Var.getSelectionEnd();
            tp9 Z2 = om9.Z2(gk9Var);
            if (Z2 != null && Z2.getRow() != null) {
                if (gk9Var == Z2.getTitleEditText()) {
                    al9Var = new al9(0, selectionStart, selectionEnd, Z2.getRow().a);
                } else {
                    wp9 q = Z2.q(gk9Var);
                    if (q != null) {
                        i = Z2.l(q.b);
                    } else {
                        i = -1;
                    }
                    al9Var = new al9(i, selectionStart, selectionEnd, Z2.getRow().a);
                }
            } else {
                if (gk9Var instanceof qj9) {
                    qj9Var = (qj9) gk9Var;
                } else {
                    ViewParent parent = gk9Var.getParent();
                    while (true) {
                        if (parent != null) {
                            if (parent instanceof qj9) {
                                qj9Var = (qj9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        } else {
                            qj9Var = null;
                            break;
                        }
                    }
                }
                if (qj9Var != null && qj9Var.getRow() != null) {
                    al9Var = new al9(-1, selectionStart, selectionEnd, qj9Var.getRow().a);
                } else {
                    while (gk9Var != 0 && !(gk9Var instanceof cq9)) {
                        ViewParent parent2 = gk9Var.getParent();
                        if (parent2 instanceof View) {
                            gk9Var = (View) parent2;
                        } else {
                            gk9Var = 0;
                        }
                    }
                    if (gk9Var instanceof cq9) {
                        cq9 cq9Var = (cq9) gk9Var;
                        if (cq9Var.getRow() != null) {
                            al9Var = new al9(-1, selectionStart, selectionEnd, cq9Var.getRow().a);
                        }
                    }
                }
            }
            return new cl9(bl9VarArr2, al9Var);
        }
        al9Var = al9.e;
        return new cl9(bl9VarArr2, al9Var);
    }

    public final void c() {
        pm.r(this.g);
        if (this.e && !this.f) {
            cl9 b = b();
            this.e = false;
            cl9 cl9Var = this.d;
            if (cl9Var != null) {
                bl9[] bl9VarArr = cl9Var.a;
                bl9[] bl9VarArr2 = b.a;
                if (bl9VarArr.length == bl9VarArr2.length) {
                    for (int i = 0; i < bl9VarArr.length; i++) {
                        if (bl9VarArr[i] == bl9VarArr2[i]) {
                        }
                    }
                    return;
                }
            }
            cl9 cl9Var2 = this.d;
            ArrayDeque arrayDeque = this.b;
            arrayDeque.addLast(cl9Var2);
            while (arrayDeque.size() > 150) {
                arrayDeque.removeFirst();
            }
            this.c.clear();
            this.d = b;
            ((om9) this.a.b).s3.d0();
        }
    }

    public final void d() {
        pm.r(this.g);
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
        jj9 jj9Var = this.g;
        pm.r(jj9Var);
        pm.i3(jj9Var, 800L);
        ((om9) this.a.b).s3.d0();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        pm.r(this.g);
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
        cl9 cl9Var = (cl9) arrayDeque.removeLast();
        this.d = cl9Var;
        a(cl9Var);
    }

    public final void j() {
        pm.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((om9) this.a.b).s3.d0();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        cl9 cl9Var = (cl9) arrayDeque.removeLast();
        this.d = cl9Var;
        a(cl9Var);
    }
}
