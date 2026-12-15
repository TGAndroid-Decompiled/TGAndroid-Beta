package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class s44 extends ma4 {
    public final ewa X;
    public final m54 Y;

    public s44(m54 m54Var) {
        super(100, true);
        this.Y = m54Var;
        this.X = new Object();
        this.O = new is1(this, (byte) 5);
    }

    @Override
    public final ewa B1(int i) {
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.Document document;
        m54 m54Var = this.Y;
        r44 r44Var = m54Var.k0;
        fg9 adapter = m54Var.i0.getAdapter();
        r44 r44Var2 = m54Var.o0;
        TLRPC.Document document2 = null;
        r4 = null;
        ArrayList<TLRPC.DocumentAttribute> arrayList2 = null;
        if (adapter == r44Var2) {
            int i2 = r44Var2.I;
            if (i > i2) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) r44Var2.y.get((i - i2) - 1);
                document = botInlineResult.document;
                if (document != null) {
                    arrayList2 = document.attributes;
                } else {
                    TLRPC.WebDocument webDocument = botInlineResult.content;
                    if (webDocument != null) {
                        arrayList2 = webDocument.attributes;
                    } else {
                        TLRPC.WebDocument webDocument2 = botInlineResult.thumb;
                        if (webDocument2 != null) {
                            arrayList2 = webDocument2.attributes;
                        }
                    }
                }
                arrayList = arrayList2;
                document2 = document;
                return D1(document2, arrayList);
            } else if (i == i2) {
                return null;
            } else {
                document2 = (TLRPC.Document) m54Var.j1.get(i);
                arrayList = document2.attributes;
                return D1(document2, arrayList);
            }
        } else if (!r44Var.y.isEmpty()) {
            TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) r44Var.y.get(i);
            document = botInlineResult2.document;
            if (document != null) {
                arrayList2 = document.attributes;
            } else {
                TLRPC.WebDocument webDocument3 = botInlineResult2.content;
                if (webDocument3 != null) {
                    arrayList2 = webDocument3.attributes;
                } else {
                    TLRPC.WebDocument webDocument4 = botInlineResult2.thumb;
                    if (webDocument4 != null) {
                        arrayList2 = webDocument4.attributes;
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

    public final ewa D1(TLRPC.Document document, List list) {
        TLRPC.PhotoSize x;
        int i;
        int i2;
        ewa ewaVar = this.X;
        ewaVar.b = 100.0f;
        ewaVar.a = 100.0f;
        if (document != null && (x = uf4.x(document.thumbs, 90, false, null, false)) != null && (i = x.w) != 0 && (i2 = x.h) != 0) {
            ewaVar.a = i;
            ewaVar.b = i2;
        }
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) list.get(i3);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    ewaVar.a = documentAttribute.w;
                    ewaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return ewaVar;
    }

    @Override
    public final int z() {
        m54 m54Var = this.Y;
        fg9 adapter = m54Var.i0.getAdapter();
        r44 r44Var = m54Var.k0;
        if (adapter == r44Var && r44Var.y.isEmpty()) {
            return 0;
        }
        return A() - 1;
    }
}
