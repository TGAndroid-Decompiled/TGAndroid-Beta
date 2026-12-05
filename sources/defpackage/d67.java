package defpackage;

import org.telegram.tgnet.TLRPC;
public final class d67 extends r94 {
    public final sta X;
    public final k67 Y;

    public d67(k67 k67Var) {
        super(100, false);
        this.Y = k67Var;
        this.X = new Object();
    }

    @Override
    public final sta B1(int i) {
        k67 k67Var;
        TLRPC.PhotoSize x;
        float f;
        a67 a67Var = this.Y.f;
        sta staVar = this.X;
        int i2 = 0;
        staVar.c = false;
        if (i == 0) {
            staVar.a = this.m;
            staVar.b = k67Var.e.h;
            staVar.c = true;
            return staVar;
        }
        int i3 = i - 1;
        if (a67Var.I() == null && a67Var.V == null) {
            i = i3;
        }
        staVar.a = 0.0f;
        staVar.b = 0.0f;
        Object J = a67Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = ze4.x(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (x2 != null) {
                    f = x2.w;
                } else {
                    f = 100.0f;
                }
                staVar.a = f;
                if (x2 != null) {
                    f2 = x2.h;
                }
                staVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        staVar.a = documentAttribute.w;
                        staVar.b = documentAttribute.h;
                        return staVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        staVar.a = documentAttribute2.w;
                        staVar.b = documentAttribute2.h;
                        return staVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        staVar.a = documentAttribute3.w;
                        staVar.b = documentAttribute3.h;
                        return staVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = ze4.x(photo.sizes, pl.Z0(false), false, null, false)) != null) {
                    staVar.a = x.w;
                    staVar.b = x.h;
                }
            }
        }
        return staVar;
    }

    @Override
    public final int z() {
        a67 a67Var = this.Y.f;
        if (a67Var.I() == null && a67Var.V == null) {
            return A();
        }
        return A() - 1;
    }
}
