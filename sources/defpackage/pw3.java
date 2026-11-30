package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class pw3 extends z74 {
    public final cpa X;
    public final qw3 Y;

    public pw3(qw3 qw3Var) {
        super(100, true);
        this.Y = qw3Var;
        this.X = new Object();
        this.O = new cr1(this, (byte) 3);
    }

    @Override
    public final cpa B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        cpa cpaVar = this.X;
        cpaVar.c = false;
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
            cpaVar.c = true;
            return cpaVar;
        }
        cpaVar.b = 100.0f;
        cpaVar.a = 100.0f;
        cpaVar.c = false;
        if (document != null && (x = tc4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            cpaVar.a = i2;
            cpaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    cpaVar.a = documentAttribute.w;
                    cpaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return cpaVar;
    }

    @Override
    public final int z() {
        return A();
    }
}
