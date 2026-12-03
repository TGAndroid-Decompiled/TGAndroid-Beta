package defpackage;

import org.telegram.tgnet.TLRPC;
public final class r57 extends r94 {
    public final fsa X;
    public final y57 Y;

    public r57(y57 y57Var) {
        super(100, false);
        this.Y = y57Var;
        this.X = new Object();
    }

    @Override
    public final fsa B1(int i) {
        y57 y57Var;
        TLRPC.PhotoSize x;
        float f;
        o57 o57Var = this.Y.f;
        fsa fsaVar = this.X;
        int i2 = 0;
        fsaVar.c = false;
        if (i == 0) {
            fsaVar.a = this.m;
            fsaVar.b = y57Var.e.h;
            fsaVar.c = true;
            return fsaVar;
        }
        int i3 = i - 1;
        if (o57Var.I() == null && o57Var.V == null) {
            i = i3;
        }
        fsaVar.a = 0.0f;
        fsaVar.b = 0.0f;
        Object J = o57Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = pe4.x(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (x2 != null) {
                    f = x2.w;
                } else {
                    f = 100.0f;
                }
                fsaVar.a = f;
                if (x2 != null) {
                    f2 = x2.h;
                }
                fsaVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        fsaVar.a = documentAttribute.w;
                        fsaVar.b = documentAttribute.h;
                        return fsaVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        fsaVar.a = documentAttribute2.w;
                        fsaVar.b = documentAttribute2.h;
                        return fsaVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        fsaVar.a = documentAttribute3.w;
                        fsaVar.b = documentAttribute3.h;
                        return fsaVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = pe4.x(photo.sizes, ol.Z0(false), false, null, false)) != null) {
                    fsaVar.a = x.w;
                    fsaVar.b = x.h;
                }
            }
        }
        return fsaVar;
    }

    @Override
    public final int z() {
        o57 o57Var = this.Y.f;
        if (o57Var.I() == null && o57Var.V == null) {
            return A();
        }
        return A() - 1;
    }
}
