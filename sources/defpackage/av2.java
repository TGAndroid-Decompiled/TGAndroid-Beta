package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class av2 {
    public final byte a = 0;
    public uz5 b;
    public jsf c;
    public q04 d;
    public boolean e;
    public boolean f;

    public av2(List list, jsf jsfVar, q04 q04Var, boolean z, boolean z2) {
        boolean z3 = true;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ((k04) it.next()).getClass();
        } else {
            z3 = false;
        }
        nif.e("Composition must have at least one non-looping sequence.", z3);
        this.b = uz5.q(list);
        this.c = jsfVar;
        this.d = q04Var;
        this.e = z;
        this.f = z2;
    }

    public final av2 a() {
        return new av2(this.b, this.c, this.d, this.e, this.f);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                uz5 uz5Var = this.b;
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < uz5Var.size(); i++) {
                        jSONArray.put(((k04) uz5Var.get(i)).b());
                    }
                    jSONObject.put("sequences", jSONArray);
                    jSONObject.put("effects", this.d.a());
                    jSONObject.put("transmuxAudio", false);
                    jSONObject.put("transmuxVideo", this.e);
                    jSONObject.put("hdrMode", 0);
                    jSONObject.put("retainHdrFromUltraHdrImage", this.f);
                } catch (JSONException e) {
                    v0e.h("Composition", "JSON conversion failed.", e);
                    jSONObject = new JSONObject();
                }
                return jSONObject.toString();
            default:
                return super.toString();
        }
    }

    public av2() {
    }
}
