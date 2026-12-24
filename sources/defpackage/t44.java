package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class t44 extends ma4 {
    public final jya X;
    public final n54 Y;

    public t44(n54 n54Var) {
        super(100, true);
        this.Y = n54Var;
        this.X = new Object();
        this.O = new es0(this, (byte) 6);
    }

    @Override
    public final jya B1(int i) {
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.Document document;
        n54 n54Var = this.Y;
        s44 s44Var = n54Var.k0;
        gi9 adapter = n54Var.i0.getAdapter();
        s44 s44Var2 = n54Var.o0;
        TLRPC.Document document2 = null;
        r4 = null;
        ArrayList<TLRPC.DocumentAttribute> arrayList2 = null;
        if (adapter == s44Var2) {
            int i2 = s44Var2.I;
            if (i > i2) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) s44Var2.y.get((i - i2) - 1);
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
                document2 = (TLRPC.Document) n54Var.j1.get(i);
                arrayList = document2.attributes;
                return D1(document2, arrayList);
            }
        } else if (!s44Var.y.isEmpty()) {
            TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) s44Var.y.get(i);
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

    public final jya D1(TLRPC.Document document, List list) {
        TLRPC.PhotoSize y;
        int i;
        int i2;
        jya jyaVar = this.X;
        jyaVar.b = 100.0f;
        jyaVar.a = 100.0f;
        if (document != null && (y = uf4.y(document.thumbs, 90, false, null, false)) != null && (i = y.w) != 0 && (i2 = y.h) != 0) {
            jyaVar.a = i;
            jyaVar.b = i2;
        }
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) list.get(i3);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    jyaVar.a = documentAttribute.w;
                    jyaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return jyaVar;
    }

    @Override
    public final int z() {
        n54 n54Var = this.Y;
        gi9 adapter = n54Var.i0.getAdapter();
        s44 s44Var = n54Var.k0;
        if (adapter == s44Var && s44Var.y.isEmpty()) {
            return 0;
        }
        return A() - 1;
    }
}
