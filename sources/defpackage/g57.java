package defpackage;

import org.telegram.tgnet.TLRPC;
public final class g57 extends h94 {
    public final xpa X;
    public final l57 Y;

    public g57(l57 l57Var) {
        super(100, false);
        this.Y = l57Var;
        this.X = new Object();
    }

    @Override
    public final xpa B1(int i) {
        l57 l57Var;
        TLRPC.PhotoSize y;
        float f;
        d57 d57Var = this.Y.f;
        xpa xpaVar = this.X;
        int i2 = 0;
        xpaVar.c = false;
        if (i == 0) {
            xpaVar.a = this.m;
            xpaVar.b = l57Var.e.h;
            xpaVar.c = true;
            return xpaVar;
        }
        int i3 = i - 1;
        if (d57Var.I() == null && d57Var.Y == null) {
            i = i3;
        }
        xpaVar.a = 0.0f;
        xpaVar.b = 0.0f;
        Object J = d57Var.J(i);
        if (J instanceof pmb) {
            pmb pmbVar = (pmb) J;
            TLRPC.Document document = pmbVar.document;
            if (document != null) {
                TLRPC.PhotoSize y2 = le4.y(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (y2 != null) {
                    f = y2.w;
                } else {
                    f = 100.0f;
                }
                xpaVar.a = f;
                if (y2 != null) {
                    f2 = y2.h;
                }
                xpaVar.b = f2;
                while (i2 < pmbVar.document.attributes.size()) {
                    jvb jvbVar = pmbVar.document.attributes.get(i2);
                    if (!(jvbVar instanceof ovb) && !(jvbVar instanceof qvb)) {
                        i2++;
                    } else {
                        xpaVar.a = jvbVar.w;
                        xpaVar.b = jvbVar.h;
                        return xpaVar;
                    }
                }
            } else if (pmbVar.content != null) {
                while (i2 < pmbVar.content.attributes.size()) {
                    jvb jvbVar2 = pmbVar.content.attributes.get(i2);
                    if (!(jvbVar2 instanceof ovb) && !(jvbVar2 instanceof qvb)) {
                        i2++;
                    } else {
                        xpaVar.a = jvbVar2.w;
                        xpaVar.b = jvbVar2.h;
                        return xpaVar;
                    }
                }
            } else if (pmbVar.thumb != null) {
                while (i2 < pmbVar.thumb.attributes.size()) {
                    jvb jvbVar3 = pmbVar.thumb.attributes.get(i2);
                    if (!(jvbVar3 instanceof ovb) && !(jvbVar3 instanceof qvb)) {
                        i2++;
                    } else {
                        xpaVar.a = jvbVar3.w;
                        xpaVar.b = jvbVar3.h;
                        return xpaVar;
                    }
                }
            } else {
                TLRPC.Photo photo = pmbVar.photo;
                if (photo != null && (y = le4.y(photo.sizes, pm.b1(false), false, null, false)) != null) {
                    xpaVar.a = y.w;
                    xpaVar.b = y.h;
                }
            }
        }
        return xpaVar;
    }

    @Override
    public final int z() {
        d57 d57Var = this.Y.f;
        if (d57Var.I() == null && d57Var.Y == null) {
            return A();
        }
        return A() - 1;
    }
}
