package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class p45 {
    public final int a;
    public final long b;
    public final q45 c;

    public p45(q45 q45Var, int i, long j) {
        this.c = q45Var;
        this.a = i;
        this.b = j;
    }

    public final void a(o1d o1dVar, s1d s1dVar, s1d s1dVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (s1dVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(s1dVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (s1dVar2 != null) {
            obj = Integer.valueOf(s1dVar2.b());
        }
        sb.append(obj);
        gl.d3(new kq6(this.c, o1dVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(o1d o1dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        yc4.b(sb.toString());
        try {
            gl.d3(new kq6(this, o1dVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            gl.d3(new ig7(this, o1dVar, i, (byte) 29));
        }
    }
}
