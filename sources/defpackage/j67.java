package defpackage;

import org.telegram.tgnet.TLRPC;
public final class j67 extends v94 {
    public final fua X;
    public final q67 Y;

    public j67(q67 q67Var) {
        super(100, false);
        this.Y = q67Var;
        this.X = new Object();
    }

    @Override
    public final fua B1(int i) {
        q67 q67Var;
        TLRPC.PhotoSize x;
        float f;
        g67 g67Var = this.Y.f;
        fua fuaVar = this.X;
        int i2 = 0;
        fuaVar.c = false;
        if (i == 0) {
            fuaVar.a = this.m;
            fuaVar.b = q67Var.e.h;
            fuaVar.c = true;
            return fuaVar;
        }
        int i3 = i - 1;
        if (g67Var.I() == null && g67Var.V == null) {
            i = i3;
        }
        fuaVar.a = 0.0f;
        fuaVar.b = 0.0f;
        Object J = g67Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = df4.x(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (x2 != null) {
                    f = x2.w;
                } else {
                    f = 100.0f;
                }
                fuaVar.a = f;
                if (x2 != null) {
                    f2 = x2.h;
                }
                fuaVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        fuaVar.a = documentAttribute.w;
                        fuaVar.b = documentAttribute.h;
                        return fuaVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        fuaVar.a = documentAttribute2.w;
                        fuaVar.b = documentAttribute2.h;
                        return fuaVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        fuaVar.a = documentAttribute3.w;
                        fuaVar.b = documentAttribute3.h;
                        return fuaVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = df4.x(photo.sizes, ul.Z0(false), false, null, false)) != null) {
                    fuaVar.a = x.w;
                    fuaVar.b = x.h;
                }
            }
        }
        return fuaVar;
    }

    @Override
    public final int z() {
        g67 g67Var = this.Y.f;
        if (g67Var.I() == null && g67Var.V == null) {
            return A();
        }
        return A() - 1;
    }
}
