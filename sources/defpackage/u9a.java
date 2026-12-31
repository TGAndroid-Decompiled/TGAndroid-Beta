package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class u9a implements RequestDelegate {
    public final byte a;
    public final hba b;
    public final v2c c;
    public final waa d;

    public u9a(hba hbaVar, v2c v2cVar, waa waaVar, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = v2cVar;
        this.d = waaVar;
    }

    @Override
    public final void run(final TLObject tLObject, jxb jxbVar) {
        switch (this.a) {
            case 0:
                final hba hbaVar = this.b;
                final v2c v2cVar = this.c;
                final waa waaVar = this.d;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.haa.run():void");
                    }
                });
                return;
            default:
                final hba hbaVar2 = this.b;
                final v2c v2cVar2 = this.c;
                final waa waaVar2 = this.d;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.haa.run():void");
                    }
                });
                return;
        }
    }
}
