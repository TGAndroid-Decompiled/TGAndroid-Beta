package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qy3 extends v94 {
    public final fua X;
    public final ry3 Y;

    public qy3(ry3 ry3Var) {
        super(100, true);
        this.Y = ry3Var;
        this.X = new Object();
        this.O = new gs1(this, (byte) 3);
    }

    @Override
    public final fua B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        fua fuaVar = this.X;
        fuaVar.c = false;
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
            fuaVar.c = true;
            return fuaVar;
        }
        fuaVar.b = 100.0f;
        fuaVar.a = 100.0f;
        fuaVar.c = false;
        if (document != null && (x = df4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            fuaVar.a = i2;
            fuaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    fuaVar.a = documentAttribute.w;
                    fuaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return fuaVar;
    }

    @Override
    public final int z() {
        return A();
    }
}
