package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class bw2 {
    public final byte a = 0;
    public x06 b;
    public ntf c;
    public v14 d;
    public boolean e;
    public boolean f;

    public bw2(List list, ntf ntfVar, v14 v14Var, boolean z, boolean z2) {
        boolean z3 = true;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ((p14) it.next()).getClass();
        } else {
            z3 = false;
        }
        tjf.e("Composition must have at least one non-looping sequence.", z3);
        this.b = x06.q(list);
        this.c = ntfVar;
        this.d = v14Var;
        this.e = z;
        this.f = z2;
    }

    public final bw2 a() {
        return new bw2(this.b, this.c, this.d, this.e, this.f);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                x06 x06Var = this.b;
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < x06Var.size(); i++) {
                        jSONArray.put(((p14) x06Var.get(i)).b());
                    }
                    jSONObject.put("sequences", jSONArray);
                    jSONObject.put("effects", this.d.a());
                    jSONObject.put("transmuxAudio", false);
                    jSONObject.put("transmuxVideo", this.e);
                    jSONObject.put("hdrMode", 0);
                    jSONObject.put("retainHdrFromUltraHdrImage", this.f);
                } catch (JSONException e) {
                    b2e.h("Composition", "JSON conversion failed.", e);
                    jSONObject = new JSONObject();
                }
                return jSONObject.toString();
            default:
                return super.toString();
        }
    }

    public bw2() {
    }
}
