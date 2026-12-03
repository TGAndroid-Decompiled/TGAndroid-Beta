package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t57 extends s94 {
    public final gsa X;
    public final a67 Y;

    public t57(a67 a67Var) {
        super(100, false);
        this.Y = a67Var;
        this.X = new Object();
    }

    @Override
    public final gsa B1(int i) {
        a67 a67Var;
        TLRPC.PhotoSize x;
        float f;
        q57 q57Var = this.Y.f;
        gsa gsaVar = this.X;
        int i2 = 0;
        gsaVar.c = false;
        if (i == 0) {
            gsaVar.a = this.m;
            gsaVar.b = a67Var.e.h;
            gsaVar.c = true;
            return gsaVar;
        }
        int i3 = i - 1;
        if (q57Var.I() == null && q57Var.V == null) {
            i = i3;
        }
        gsaVar.a = 0.0f;
        gsaVar.b = 0.0f;
        Object J = q57Var.J(i);
        if (J instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
            TLRPC.Document document = botInlineResult.document;
            if (document != null) {
                TLRPC.PhotoSize x2 = qe4.x(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (x2 != null) {
                    f = x2.w;
                } else {
                    f = 100.0f;
                }
                gsaVar.a = f;
                if (x2 != null) {
                    f2 = x2.h;
                }
                gsaVar.b = f2;
                while (i2 < botInlineResult.document.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute = botInlineResult.document.attributes.get(i2);
                    if (!(documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        gsaVar.a = documentAttribute.w;
                        gsaVar.b = documentAttribute.h;
                        return gsaVar;
                    }
                }
            } else if (botInlineResult.content != null) {
                while (i2 < botInlineResult.content.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute2 = botInlineResult.content.attributes.get(i2);
                    if (!(documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        gsaVar.a = documentAttribute2.w;
                        gsaVar.b = documentAttribute2.h;
                        return gsaVar;
                    }
                }
            } else if (botInlineResult.thumb != null) {
                while (i2 < botInlineResult.thumb.attributes.size()) {
                    TLRPC.DocumentAttribute documentAttribute3 = botInlineResult.thumb.attributes.get(i2);
                    if (!(documentAttribute3 instanceof TLRPC.TL_documentAttributeImageSize) && !(documentAttribute3 instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2++;
                    } else {
                        gsaVar.a = documentAttribute3.w;
                        gsaVar.b = documentAttribute3.h;
                        return gsaVar;
                    }
                }
            } else {
                TLRPC.Photo photo = botInlineResult.photo;
                if (photo != null && (x = qe4.x(photo.sizes, pl.Z0(false), false, null, false)) != null) {
                    gsaVar.a = x.w;
                    gsaVar.b = x.h;
                }
            }
        }
        return gsaVar;
    }

    @Override
    public final int z() {
        q57 q57Var = this.Y.f;
        if (q57Var.I() == null && q57Var.V == null) {
            return A();
        }
        return A() - 1;
    }
}
