package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
public final class oe5 {
    public final int a;
    public final long b;
    public final pe5 c;

    public oe5(pe5 pe5Var, int i, long j) {
        this.c = pe5Var;
        this.a = i;
        this.b = j;
    }

    public final void a(ekd ekdVar, ikd ikdVar, ikd ikdVar2, boolean z) {
        Integer valueOf;
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        Object obj = "none";
        if (ikdVar == null) {
            valueOf = "none";
        } else {
            valueOf = Integer.valueOf(ikdVar.b());
        }
        sb.append(valueOf);
        sb.append(", clientCloseCode=");
        if (ikdVar2 != null) {
            obj = Integer.valueOf(ikdVar2.b());
        }
        sb.append(obj);
        cm.f3(new i17(this.c, ekdVar, this.a, sb.toString(), (byte) 25));
    }

    public final void b(ekd ekdVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        pj4.b(sb.toString());
        try {
            cm.f3(new i17(this, ekdVar, i, new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            cm.f3(new ir7(this, ekdVar, i, (byte) 29));
        }
    }
}
