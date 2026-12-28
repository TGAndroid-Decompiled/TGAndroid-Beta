package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class d04 extends hb4 {
    public final uua X;
    public final e04 Y;

    public d04(e04 e04Var) {
        super(100, true);
        this.Y = e04Var;
        this.X = new Object();
        this.O = new ts0(this, (byte) 4);
    }

    @Override
    public final uua B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize y;
        int i2;
        int i3;
        uua uuaVar = this.X;
        uuaVar.c = false;
        Object E = this.Y.c.E(i);
        if (E instanceof frb) {
            frb frbVar = (frb) E;
            document = frbVar.document;
            if (document != null) {
                arrayList = document.attributes;
            } else {
                f2d f2dVar = frbVar.content;
                if (f2dVar != null) {
                    arrayList = f2dVar.attributes;
                } else {
                    f2d f2dVar2 = frbVar.thumb;
                    if (f2dVar2 != null) {
                        arrayList = f2dVar2.attributes;
                    } else {
                        arrayList = null;
                    }
                }
            }
        } else if (E instanceof TLRPC.Document) {
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        } else {
            uuaVar.c = true;
            return uuaVar;
        }
        uuaVar.b = 100.0f;
        uuaVar.a = 100.0f;
        uuaVar.c = false;
        if (document != null && (y = og4.y(document.thumbs, 90, false, null, false)) != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
            uuaVar.a = i2;
            uuaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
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
        return A();
    }
}
