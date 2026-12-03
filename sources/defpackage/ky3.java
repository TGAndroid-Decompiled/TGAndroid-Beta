package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ky3 extends r94 {
    public final fsa X;
    public final ly3 Y;

    public ky3(ly3 ly3Var) {
        super(100, true);
        this.Y = ly3Var;
        this.X = new Object();
        this.O = new as1(this, (byte) 3);
    }

    @Override
    public final fsa B1(int i) {
        TLRPC.Document document;
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.PhotoSize x;
        int i2;
        int i3;
        fsa fsaVar = this.X;
        fsaVar.c = false;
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
            fsaVar.c = true;
            return fsaVar;
        }
        fsaVar.b = 100.0f;
        fsaVar.a = 100.0f;
        fsaVar.c = false;
        if (document != null && (x = pe4.x(document.thumbs, 90, false, null, false)) != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
            fsaVar.a = i2;
            fsaVar.b = i3;
        }
        if (arrayList != null) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    fsaVar.a = documentAttribute.w;
                    fsaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return fsaVar;
    }

    @Override
    public final int z() {
        return A();
    }
}
