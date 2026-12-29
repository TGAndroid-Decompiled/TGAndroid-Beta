package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class b54 extends ib4 {
    public final owa X;
    public final u54 Y;

    public b54(u54 u54Var) {
        super(100, true);
        this.Y = u54Var;
        this.X = new Object();
        this.O = new ts0(this, (byte) 7);
    }

    @Override
    public final owa B1(int i) {
        ArrayList<u0c> arrayList;
        TLRPC.Document document;
        u54 u54Var = this.Y;
        a54 a54Var = u54Var.n0;
        gh9 adapter = u54Var.l0.getAdapter();
        a54 a54Var2 = u54Var.r0;
        TLRPC.Document document2 = null;
        r4 = null;
        ArrayList<u0c> arrayList2 = null;
        if (adapter == a54Var2) {
            int i2 = a54Var2.L;
            if (i > i2) {
                ntb ntbVar = (ntb) a54Var2.y.get((i - i2) - 1);
                document = ntbVar.document;
                if (document != null) {
                    arrayList2 = document.attributes;
                } else {
                    z4d z4dVar = ntbVar.content;
                    if (z4dVar != null) {
                        arrayList2 = z4dVar.attributes;
                    } else {
                        z4d z4dVar2 = ntbVar.thumb;
                        if (z4dVar2 != null) {
                            arrayList2 = z4dVar2.attributes;
                        }
                    }
                }
                arrayList = arrayList2;
                document2 = document;
                return D1(document2, arrayList);
            } else if (i == i2) {
                return null;
            } else {
                document2 = (TLRPC.Document) u54Var.m1.get(i);
                arrayList = document2.attributes;
                return D1(document2, arrayList);
            }
        } else if (!a54Var.y.isEmpty()) {
            ntb ntbVar2 = (ntb) a54Var.y.get(i);
            document = ntbVar2.document;
            if (document != null) {
                arrayList2 = document.attributes;
            } else {
                z4d z4dVar3 = ntbVar2.content;
                if (z4dVar3 != null) {
                    arrayList2 = z4dVar3.attributes;
                } else {
                    z4d z4dVar4 = ntbVar2.thumb;
                    if (z4dVar4 != null) {
                        arrayList2 = z4dVar4.attributes;
                    }
                }
            }
            arrayList = arrayList2;
            document2 = document;
            return D1(document2, arrayList);
        } else {
            arrayList = null;
            return D1(document2, arrayList);
        }
    }

    public final owa D1(TLRPC.Document document, List list) {
        TLRPC.PhotoSize y;
        int i;
        int i2;
        owa owaVar = this.X;
        owaVar.b = 100.0f;
        owaVar.a = 100.0f;
        if (document != null && (y = pg4.y(document.thumbs, 90, false, null, false)) != null && (i = y.w) != 0 && (i2 = y.h) != 0) {
            owaVar.a = i;
            owaVar.b = i2;
        }
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                u0c u0cVar = (u0c) list.get(i3);
                if ((u0cVar instanceof z0c) || (u0cVar instanceof b1c)) {
                    owaVar.a = u0cVar.w;
                    owaVar.b = u0cVar.h;
                    break;
                }
            }
        }
        return owaVar;
    }

    @Override
    public final int z() {
        u54 u54Var = this.Y;
        gh9 adapter = u54Var.l0.getAdapter();
        a54 a54Var = u54Var.n0;
        if (adapter == a54Var && a54Var.y.isEmpty()) {
            return 0;
        }
        return A() - 1;
    }
}
