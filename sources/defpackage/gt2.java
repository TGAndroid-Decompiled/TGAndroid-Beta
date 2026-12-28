package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class gt2 {
    public final byte a = 0;
    public dv5 b;
    public k4i c;
    public qy3 d;
    public boolean e;
    public boolean f;

    public gt2(List list, k4i k4iVar, qy3 qy3Var, boolean z, boolean z2) {
        boolean z3 = true;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ((ky3) it.next()).getClass();
        } else {
            z3 = false;
        }
        evh.e("Composition must have at least one non-looping sequence.", z3);
        this.b = dv5.q(list);
        this.c = k4iVar;
        this.d = qy3Var;
        this.e = z;
        this.f = z2;
    }

    public final gt2 a() {
        return new gt2(this.b, this.c, this.d, this.e, this.f);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                dv5 dv5Var = this.b;
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < dv5Var.size(); i++) {
                        jSONArray.put(((ky3) dv5Var.get(i)).b());
                    }
                    jSONObject.put("sequences", jSONArray);
                    jSONObject.put("effects", this.d.a());
                    jSONObject.put("transmuxAudio", false);
                    jSONObject.put("transmuxVideo", this.e);
                    jSONObject.put("hdrMode", 0);
                    jSONObject.put("retainHdrFromUltraHdrImage", this.f);
                } catch (JSONException e) {
                    cdg.h("Composition", "JSON conversion failed.", e);
                    jSONObject = new JSONObject();
                }
                return jSONObject.toString();
            default:
                return super.toString();
        }
    }

    public gt2() {
    }
}
