package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fyf implements Runnable {
    public final mk7 a;
    public final k2d[] b;
    public final double c;
    public final double d;
    public final int[] e;
    public final ConnectionsManager f;
    public final n62 h;
    public final String n;

    public fyf(mk7 mk7Var, k2d[] k2dVarArr, double d, double d2, int[] iArr, ConnectionsManager connectionsManager, n62 n62Var, String str) {
        this.a = mk7Var;
        this.b = k2dVarArr;
        this.c = d;
        this.d = d2;
        this.e = iArr;
        this.f = connectionsManager;
        this.h = n62Var;
        this.n = str;
    }

    @Override
    public final void run() {
        ?? tLMethod = new TLMethod();
        tLMethod.bot = this.a.u1(this.b[0]);
        tLMethod.query = "";
        tLMethod.offset = "";
        x6c x6cVar = new x6c((byte) 0);
        tLMethod.geo_point = x6cVar;
        final double d = this.c;
        x6cVar.lat = d;
        final double d2 = this.d;
        x6cVar._long = d2;
        tLMethod.peer = new TLObject();
        final int[] iArr = this.e;
        final n62 n62Var = this.h;
        final String str = this.n;
        iArr[0] = this.f.sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final int[] iArr2 = iArr;
                final n62 n62Var2 = n62Var;
                final double d3 = d;
                final double d4 = d2;
                final String str2 = str;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        iArr2[0] = 0;
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof edd;
                        n62 n62Var3 = n62Var2;
                        if (z) {
                            edd eddVar = (edd) tLObject2;
                            if (!eddVar.results.isEmpty()) {
                                ntb ntbVar = eddVar.results.get(0);
                                String str3 = ntbVar.title;
                                try {
                                    float parseFloat = Float.parseFloat(ntbVar.description);
                                    ?? tLObject3 = new TLObject();
                                    tLObject3.a = d3;
                                    tLObject3.b = d4;
                                    tLObject3.c = str3;
                                    tLObject3.d = parseFloat;
                                    iyf.a = str2;
                                    iyf.b = tLObject3;
                                    n62Var3.a(tLObject3);
                                    return;
                                } catch (Exception unused) {
                                    n62Var3.a(null);
                                    return;
                                }
                            }
                        }
                        n62Var3.a(null);
                    }
                });
            }
        });
    }
}
