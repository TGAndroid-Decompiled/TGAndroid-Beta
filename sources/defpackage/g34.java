package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class g34 extends we4 {
    public final v5b X;
    public final h34 Y;

    public g34(h34 h34Var) {
        super(100, true);
        this.Y = h34Var;
        this.X = new Object();
        this.O = new rt0(this, (byte) 4);
    }

    @Override
    public final v5b B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize y;
        int i2;
        int i3;
        v5b v5bVar = this.X;
        v5bVar.c = false;
        Object E = this.Y.c.E(i);
        if (E instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) E;
            document = botInlineResult.document;
            if (document != null) {
                arrayList = document.attributes;
            } else {
                TLRPC.WebDocument webDocument = botInlineResult.content;
                if (webDocument != null) {
                    arrayList = webDocument.attributes;
                } else {
                    TLRPC.WebDocument webDocument2 = botInlineResult.thumb;
                    if (webDocument2 != null) {
                        arrayList = webDocument2.attributes;
                    } else {
                        arrayList = null;
                    }
                }
            }
        } else if (E instanceof TLRPC.Document) {
            document = (TLRPC.Document) E;
            arrayList = document.attributes;
        } else {
            v5bVar.c = true;
            return v5bVar;
        }
        v5bVar.b = 100.0f;
        v5bVar.a = 100.0f;
        v5bVar.c = false;
        if (document != null && (y = hk4.y(document.thumbs, 90, false, null, false)) != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
            v5bVar.a = i2;
            v5bVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    v5bVar.a = documentAttribute.w;
                    v5bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return v5bVar;
    }

    @Override
    public final int z() {
        return A();
    }
}
