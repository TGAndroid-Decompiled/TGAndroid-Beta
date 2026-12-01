package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class r65 {
    public final int a;
    public final long b;
    public final s65 c;

    public r65(s65 s65Var, int i, long j) {
        this.c = s65Var;
        this.a = i;
        this.b = j;
    }

    public final void a(i4d i4dVar, m4d m4dVar, m4d m4dVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (m4dVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(m4dVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (m4dVar2 != null) {
            obj = Integer.valueOf(m4dVar2.b());
        }
        sb.append(obj);
        gl.d3(new ls6(this.c, i4dVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(i4d i4dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        ae4.b(sb.toString());
        try {
            gl.d3(new ls6(this, i4dVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            gl.d3(new mi7(this, i4dVar, i, (byte) 29));
        }
    }
}
