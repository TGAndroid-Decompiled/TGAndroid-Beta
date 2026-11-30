package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class t55 {
    public final int a;
    public final long b;
    public final u55 c;

    public t55(u55 u55Var, int i, long j) {
        this.c = u55Var;
        this.a = i;
        this.b = j;
    }

    public final void a(f3d f3dVar, j3d j3dVar, j3d j3dVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (j3dVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(j3dVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (j3dVar2 != null) {
            obj = Integer.valueOf(j3dVar2.b());
        }
        sb.append(obj);
        hl.d3(new nr6(this.c, f3dVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(f3d f3dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        ed4.b(sb.toString());
        try {
            hl.d3(new nr6(this, f3dVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            hl.d3(new lh7(this, f3dVar, i, (byte) 29));
        }
    }
}
