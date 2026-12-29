package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class e04 extends ib4 {
    public final owa X;
    public final f04 Y;

    public e04(f04 f04Var) {
        super(100, true);
        this.Y = f04Var;
        this.X = new Object();
        this.O = new ts0(this, (byte) 4);
    }

    @Override
    public final owa B1(int i) {
        TLRPC.Document document;
        ArrayList<u0c> arrayList;
        TLRPC.PhotoSize y;
        int i2;
        int i3;
        owa owaVar = this.X;
        owaVar.c = false;
        Object E = this.Y.c.E(i);
        if (E instanceof ntb) {
            ntb ntbVar = (ntb) E;
            document = ntbVar.document;
            if (document != null) {
                arrayList = document.attributes;
            } else {
                z4d z4dVar = ntbVar.content;
                if (z4dVar != null) {
                    arrayList = z4dVar.attributes;
                } else {
                    z4d z4dVar2 = ntbVar.thumb;
                    if (z4dVar2 != null) {
                        arrayList = z4dVar2.attributes;
                    } else {
                        arrayList = null;
                    }
                }
            }
        } else if (E instanceof TLRPC.Document) {
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        } else {
            owaVar.c = true;
            return owaVar;
        }
        owaVar.b = 100.0f;
        owaVar.a = 100.0f;
        owaVar.c = false;
        if (document != null && (y = pg4.y(document.thumbs, 90, false, null, false)) != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
            owaVar.a = i2;
            owaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                u0c u0cVar = arrayList.get(i4);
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
        return A();
    }
}
