package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class q65 {
    public final int a;
    public final long b;
    public final r65 c;

    public q65(r65 r65Var, int i, long j) {
        this.c = r65Var;
        this.a = i;
        this.b = j;
    }

    public final void a(k4d k4dVar, o4d o4dVar, o4d o4dVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (o4dVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(o4dVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (o4dVar2 != null) {
            obj = Integer.valueOf(o4dVar2.b());
        }
        sb.append(obj);
        gl.d3(new ks6(this.c, k4dVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(k4d k4dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        zd4.b(sb.toString());
        try {
            gl.d3(new ks6(this, k4dVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            gl.d3(new li7(this, k4dVar, i, (byte) 29));
        }
    }
}
