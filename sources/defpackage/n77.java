package defpackage;

import org.telegram.tgnet.TLRPC;
public final class n77 extends z94 {
    public final cva X;
    public final u77 Y;

    public n77(u77 u77Var) {
        super(100, false);
        this.Y = u77Var;
        this.X = new Object();
    }

    @Override
    public final cva B1(int i) {
        u77 u77Var;
        TLRPC.PhotoSize x;
        float f;
        k77 k77Var = this.Y.f;
        cva cvaVar = this.X;
        int i2 = 0;
        cvaVar.c = false;
        if (i == 0) {
            cvaVar.a = this.m;
            cvaVar.b = u77Var.e.h;
            cvaVar.c = true;
            return cvaVar;
        }
        int i3 = i - 1;
        if (k77Var.I() == null && k77Var.V == null) {
            i = i3;
        }
        cvaVar.a = 0.0f;
        cvaVar.b = 0.0f;
        Object J = k77Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = hf4.x(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (x2 != null) {
                    f = x2.w;
                } else {
                    f = 100.0f;
                }
                cvaVar.a = f;
                if (x2 != null) {
                    f2 = x2.h;
                }
                cvaVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        cvaVar.a = documentAttribute.w;
                        cvaVar.b = documentAttribute.h;
                        return cvaVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        cvaVar.a = documentAttribute2.w;
                        cvaVar.b = documentAttribute2.h;
                        return cvaVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        cvaVar.a = documentAttribute3.w;
                        cvaVar.b = documentAttribute3.h;
                        return cvaVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = hf4.x(photo.sizes, bm.a1(false), false, null, false)) != null) {
                    cvaVar.a = x.w;
                    cvaVar.b = x.h;
                }
            }
        }
        return cvaVar;
    }

    @Override
    public final int z() {
        k77 k77Var = this.Y.f;
        if (k77Var.I() == null && k77Var.V == null) {
            return A();
        }
        return A() - 1;
    }
}
