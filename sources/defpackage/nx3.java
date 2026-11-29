package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class nx3 extends t84 {
    public final kpa X;
    public final ox3 Y;

    public nx3(ox3 ox3Var) {
        super(100, true);
        this.Y = ox3Var;
        this.X = new Object();
        this.O = new as1(this, (byte) 3);
    }

    @Override
    public final kpa B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize w;
        int i2;
        int i3;
        kpa kpaVar = this.X;
        kpaVar.c = false;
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
            kpaVar.c = true;
            return kpaVar;
        }
        kpaVar.b = 100.0f;
        kpaVar.a = 100.0f;
        kpaVar.c = false;
        if (document != null && (w = ad4.w(document.thumbs, 90, false, null, false)) != null && (i2 = w.w) != 0 && (i3 = w.h) != 0) {
            kpaVar.a = i2;
            kpaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    kpaVar.a = documentAttribute.w;
                    kpaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return kpaVar;
    }

    @Override
    public final int z() {
        return A();
    }
}
