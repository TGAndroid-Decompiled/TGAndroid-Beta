package defpackage;

import org.telegram.tgnet.TLRPC;
public final class a47 extends b84 {
    public final jqa X;
    public final h47 Y;

    public a47(h47 h47Var) {
        super(100, false);
        this.Y = h47Var;
        this.X = new Object();
    }

    @Override
    public final jqa B1(int i) {
        h47 h47Var;
        TLRPC.PhotoSize x;
        float f;
        x37 x37Var = this.Y.f;
        jqa jqaVar = this.X;
        int i2 = 0;
        jqaVar.c = false;
        if (i == 0) {
            jqaVar.a = this.m;
            jqaVar.b = h47Var.e.h;
            jqaVar.c = true;
            return jqaVar;
        }
        int i3 = i - 1;
        if (x37Var.I() == null && x37Var.V == null) {
            i = i3;
        }
        jqaVar.a = 0.0f;
        jqaVar.b = 0.0f;
        Object J = x37Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = zc4.x(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (x2 != null) {
                    f = x2.w;
                } else {
                    f = 100.0f;
                }
                jqaVar.a = f;
                if (x2 != null) {
                    f2 = x2.h;
                }
                jqaVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        jqaVar.a = documentAttribute.w;
                        jqaVar.b = documentAttribute.h;
                        return jqaVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        jqaVar.a = documentAttribute2.w;
                        jqaVar.b = documentAttribute2.h;
                        return jqaVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        jqaVar.a = documentAttribute3.w;
                        jqaVar.b = documentAttribute3.h;
                        return jqaVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = zc4.x(photo.sizes, hl.Z0(false), false, null, false)) != null) {
                    jqaVar.a = x.w;
                    jqaVar.b = x.h;
                }
            }
        }
        return jqaVar;
    }

    @Override
    public final int z() {
        x37 x37Var = this.Y.f;
        if (x37Var.I() == null && x37Var.V == null) {
            return A();
        }
        return A() - 1;
    }
}
