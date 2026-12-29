package defpackage;

import org.telegram.tgnet.TLRPC;
public final class g97 extends ib4 {
    public final owa X;
    public final l97 Y;

    public g97(l97 l97Var) {
        super(100, false);
        this.Y = l97Var;
        this.X = new Object();
    }

    @Override
    public final owa B1(int i) {
        l97 l97Var;
        TLRPC.PhotoSize y;
        float f;
        d97 d97Var = this.Y.f;
        owa owaVar = this.X;
        int i2 = 0;
        owaVar.c = false;
        if (i == 0) {
            owaVar.a = this.m;
            owaVar.b = l97Var.e.h;
            owaVar.c = true;
            return owaVar;
        }
        int i3 = i - 1;
        if (d97Var.I() == null && d97Var.Y == null) {
            i = i3;
        }
        owaVar.a = 0.0f;
        owaVar.b = 0.0f;
        Object J = d97Var.J(i);
        if (J instanceof ntb) {
            ntb ntbVar = (ntb) J;
            TLRPC.Document document = ntbVar.document;
            if (document != null) {
                TLRPC.PhotoSize y2 = pg4.y(document.thumbs, 90, false, null, false);
                float f2 = 100.0f;
                if (y2 != null) {
                    f = y2.w;
                } else {
                    f = 100.0f;
                }
                owaVar.a = f;
                if (y2 != null) {
                    f2 = y2.h;
                }
                owaVar.b = f2;
                while (i2 < ntbVar.document.attributes.size()) {
                    u0c u0cVar = ntbVar.document.attributes.get(i2);
                    if (!(u0cVar instanceof z0c) && !(u0cVar instanceof b1c)) {
                        i2++;
                    } else {
                        owaVar.a = u0cVar.w;
                        owaVar.b = u0cVar.h;
                        return owaVar;
                    }
                }
            } else if (ntbVar.content != null) {
                while (i2 < ntbVar.content.attributes.size()) {
                    u0c u0cVar2 = ntbVar.content.attributes.get(i2);
                    if (!(u0cVar2 instanceof z0c) && !(u0cVar2 instanceof b1c)) {
                        i2++;
                    } else {
                        owaVar.a = u0cVar2.w;
                        owaVar.b = u0cVar2.h;
                        return owaVar;
                    }
                }
            } else if (ntbVar.thumb != null) {
                while (i2 < ntbVar.thumb.attributes.size()) {
                    u0c u0cVar3 = ntbVar.thumb.attributes.get(i2);
                    if (!(u0cVar3 instanceof z0c) && !(u0cVar3 instanceof b1c)) {
                        i2++;
                    } else {
                        owaVar.a = u0cVar3.w;
                        owaVar.b = u0cVar3.h;
                        return owaVar;
                    }
                }
            } else {
                TLRPC.Photo photo = ntbVar.photo;
                if (photo != null && (y = pg4.y(photo.sizes, nm.b1(false), false, null, false)) != null) {
                    owaVar.a = y.w;
                    owaVar.b = y.h;
                }
            }
        }
        return owaVar;
    }

    @Override
    public final int z() {
        d97 d97Var = this.Y.f;
        if (d97Var.I() == null && d97Var.Y == null) {
            return A();
        }
        return A() - 1;
    }
}
