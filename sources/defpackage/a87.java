package defpackage;

import org.telegram.tgnet.TLRPC;
public final class a87 extends pa4 {
    public final iwa X;
    public final h87 Y;

    public a87(h87 h87Var) {
        super(100, false);
        this.Y = h87Var;
        this.X = new Object();
    }

    @Override
    public final iwa B1(int i) {
        h87 h87Var;
        TLRPC.PhotoSize x;
        float f;
        x77 x77Var = this.Y.f;
        iwa iwaVar = this.X;
        int i2 = 0;
        iwaVar.c = false;
        if (i == 0) {
            iwaVar.a = this.m;
            iwaVar.b = h87Var.e.h;
            iwaVar.c = true;
            return iwaVar;
        }
        int i3 = i - 1;
        if (x77Var.I() == null && x77Var.V == null) {
            i = i3;
        }
        iwaVar.a = 0.0f;
        iwaVar.b = 0.0f;
        Object J = x77Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = xf4.x(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (x2 != null) {
                    f = x2.w;
                } else {
                    f = 100.0f;
                }
                iwaVar.a = f;
                if (x2 != null) {
                    f2 = x2.h;
                }
                iwaVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        iwaVar.a = documentAttribute.w;
                        iwaVar.b = documentAttribute.h;
                        return iwaVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        iwaVar.a = documentAttribute2.w;
                        iwaVar.b = documentAttribute2.h;
                        return iwaVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        iwaVar.a = documentAttribute3.w;
                        iwaVar.b = documentAttribute3.h;
                        return iwaVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = xf4.x(photo.sizes, bm.a1(false), false, null, false)) != null) {
                    iwaVar.a = x.w;
                    iwaVar.b = x.h;
                }
            }
        }
        return iwaVar;
    }

    @Override
    public final int z() {
        x77 x77Var = this.Y.f;
        if (x77Var.I() == null && x77Var.V == null) {
            return A();
        }
        return A() - 1;
    }
}
