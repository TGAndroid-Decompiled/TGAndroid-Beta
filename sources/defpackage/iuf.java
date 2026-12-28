package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iuf implements Runnable {
    public final gj7 a;
    public final qzc[] b;
    public final double c;
    public final double d;
    public final int[] e;
    public final ConnectionsManager f;
    public final m62 h;
    public final String n;

    public iuf(gj7 gj7Var, qzc[] qzcVarArr, double d, double d2, int[] iArr, ConnectionsManager connectionsManager, m62 m62Var, String str) {
        this.a = gj7Var;
        this.b = qzcVarArr;
        this.c = d;
        this.d = d2;
        this.e = iArr;
        this.f = connectionsManager;
        this.h = m62Var;
        this.n = str;
    }

    @Override
    public final void run() {
        ?? tLMethod = new TLMethod();
        tLMethod.bot = this.a.u1(this.b[0]);
        tLMethod.query = "";
        tLMethod.offset = "";
        g4c g4cVar = new g4c((byte) 0);
        tLMethod.geo_point = g4cVar;
        final double d = this.c;
        g4cVar.lat = d;
        final double d2 = this.d;
        g4cVar._long = d2;
        tLMethod.peer = new TLObject();
        final int[] iArr = this.e;
        final m62 m62Var = this.h;
        final String str = this.n;
        iArr[0] = this.f.sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final int[] iArr2 = iArr;
                final m62 m62Var2 = m62Var;
                final double d3 = d;
                final double d4 = d2;
                final String str2 = str;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        iArr2[0] = 0;
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof kad;
                        m62 m62Var3 = m62Var2;
                        if (z) {
                            kad kadVar = (kad) tLObject2;
                            if (!kadVar.results.isEmpty()) {
                                frb frbVar = kadVar.results.get(0);
                                String str3 = frbVar.title;
                                try {
                                    float parseFloat = Float.parseFloat(frbVar.description);
                                    ?? tLObject3 = new TLObject();
                                    tLObject3.a = d3;
                                    tLObject3.b = d4;
                                    tLObject3.c = str3;
                                    tLObject3.d = parseFloat;
                                    luf.a = str2;
                                    luf.b = tLObject3;
                                    m62Var3.a(tLObject3);
                                    return;
                                } catch (Exception unused) {
                                    m62Var3.a(null);
                                    return;
                                }
                            }
                        }
                        m62Var3.a(null);
                    }
                });
            }
        });
    }
}
