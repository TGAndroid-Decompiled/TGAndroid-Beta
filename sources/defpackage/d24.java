package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class d24 extends zd4 {
    public final g4b X;
    public final e24 Y;

    public d24(e24 e24Var) {
        super(100, true);
        this.Y = e24Var;
        this.X = new Object();
        this.O = new ws0(this, (byte) 4);
    }

    @Override
    public final g4b B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        g4b g4bVar = this.X;
        g4bVar.c = false;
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
            g4bVar.c = true;
            return g4bVar;
        }
        g4bVar.b = 100.0f;
        g4bVar.a = 100.0f;
        g4bVar.c = false;
        if (document != null && (x = kj4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            g4bVar.a = i2;
            g4bVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    g4bVar.a = documentAttribute.w;
                    g4bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return g4bVar;
    }

    @Override
    public final int z() {
        return A();
    }
}
