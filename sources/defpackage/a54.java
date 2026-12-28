package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class a54 extends hb4 {
    public final uua X;
    public final t54 Y;

    public a54(t54 t54Var) {
        super(100, true);
        this.Y = t54Var;
        this.X = new Object();
        this.O = new ts0(this, (byte) 7);
    }

    @Override
    public final uua B1(int i) {
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.Document document;
        t54 t54Var = this.Y;
        z44 z44Var = t54Var.n0;
        of9 adapter = t54Var.l0.getAdapter();
        z44 z44Var2 = t54Var.r0;
        TLRPC.Document document2 = null;
        r4 = null;
        ArrayList<TLRPC.DocumentAttribute> arrayList2 = null;
        if (adapter == z44Var2) {
            int i2 = z44Var2.L;
            if (i > i2) {
                frb frbVar = (frb) z44Var2.y.get((i - i2) - 1);
                document = frbVar.document;
                if (document != null) {
                    arrayList2 = document.attributes;
                } else {
                    f2d f2dVar = frbVar.content;
                    if (f2dVar != null) {
                        arrayList2 = f2dVar.attributes;
                    } else {
                        f2d f2dVar2 = frbVar.thumb;
                        if (f2dVar2 != null) {
                            arrayList2 = f2dVar2.attributes;
                        }
                    }
                }
                arrayList = arrayList2;
                document2 = document;
                return D1(document2, arrayList);
            } else if (i == i2) {
                return null;
            } else {
                document2 = (TLRPC.Document) t54Var.m1.get(i);
                arrayList = document2.attributes;
                return D1(document2, arrayList);
            }
        } else if (!z44Var.y.isEmpty()) {
            frb frbVar2 = (frb) z44Var.y.get(i);
            document = frbVar2.document;
            if (document != null) {
                arrayList2 = document.attributes;
            } else {
                f2d f2dVar3 = frbVar2.content;
                if (f2dVar3 != null) {
                    arrayList2 = f2dVar3.attributes;
                } else {
                    f2d f2dVar4 = frbVar2.thumb;
                    if (f2dVar4 != null) {
                        arrayList2 = f2dVar4.attributes;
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

    public final uua D1(TLRPC.Document document, List list) {
        TLRPC.PhotoSize y;
        int i;
        int i2;
        uua uuaVar = this.X;
        uuaVar.b = 100.0f;
        uuaVar.a = 100.0f;
        if (document != null && (y = og4.y(document.thumbs, 90, false, null, false)) != null && (i = y.w) != 0 && (i2 = y.h) != 0) {
            uuaVar.a = i;
            uuaVar.b = i2;
        }
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) list.get(i3);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    uuaVar.a = documentAttribute.w;
                    uuaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return uuaVar;
    }

    @Override
    public final int z() {
        t54 t54Var = this.Y;
        of9 adapter = t54Var.l0.getAdapter();
        z44 z44Var = t54Var.n0;
        if (adapter == z44Var && z44Var.y.isEmpty()) {
            return 0;
        }
        return A() - 1;
    }
}
