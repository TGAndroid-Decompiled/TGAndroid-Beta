package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class t84 extends bf4 {
    public final d5b X;
    public final n94 Y;

    public t84(n94 n94Var) {
        super(100, true);
        this.Y = n94Var;
        this.X = new Object();
        this.O = new vt0(this, (byte) 6);
    }

    @Override
    public final d5b B1(int i) {
        ArrayList<TLRPC.DocumentAttribute> arrayList;
        TLRPC.Document document;
        n94 n94Var = this.Y;
        s84 s84Var = n94Var.n0;
        zn9 adapter = n94Var.l0.getAdapter();
        s84 s84Var2 = n94Var.r0;
        TLRPC.Document document2 = null;
        r4 = null;
        ArrayList<TLRPC.DocumentAttribute> arrayList2 = null;
        if (adapter == s84Var2) {
            int i2 = s84Var2.L;
            if (i > i2) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) s84Var2.y.get((i - i2) - 1);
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
                document2 = (TLRPC.Document) n94Var.m1.get(i);
                arrayList = document2.attributes;
                return D1(document2, arrayList);
            }
        } else if (!s84Var.y.isEmpty()) {
            TLRPC.BotInlineResult botInlineResult2 = (TLRPC.BotInlineResult) s84Var.y.get(i);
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

    public final d5b D1(TLRPC.Document document, List list) {
        TLRPC.PhotoSize y;
        int i;
        int i2;
        d5b d5bVar = this.X;
        d5bVar.b = 100.0f;
        d5bVar.a = 100.0f;
        if (document != null && (y = mk4.y(document.thumbs, 90, false, null, false)) != null && (i = y.w) != 0 && (i2 = y.h) != 0) {
            d5bVar.a = i;
            d5bVar.b = i2;
        }
        if (list != null) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                TLRPC.DocumentAttribute documentAttribute = (TLRPC.DocumentAttribute) list.get(i3);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    d5bVar.a = documentAttribute.w;
                    d5bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return d5bVar;
    }

    @Override
    public final int z() {
        n94 n94Var = this.Y;
        zn9 adapter = n94Var.l0.getAdapter();
        s84 s84Var = n94Var.n0;
        if (adapter == s84Var && s84Var.y.isEmpty()) {
            return 0;
        }
        return A() - 1;
    }
}
