package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class ht2 {
    public final byte a = 0;
    public fv5 b;
    public d8i c;
    public ry3 d;
    public boolean e;
    public boolean f;

    public ht2(List list, d8i d8iVar, ry3 ry3Var, boolean z, boolean z2) {
        boolean z3 = true;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ((ly3) it.next()).getClass();
        } else {
            z3 = false;
        }
        wyh.e("Composition must have at least one non-looping sequence.", z3);
        this.b = fv5.q(list);
        this.c = d8iVar;
        this.d = ry3Var;
        this.e = z;
        this.f = z2;
    }

    public final ht2 a() {
        return new ht2(this.b, this.c, this.d, this.e, this.f);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                fv5 fv5Var = this.b;
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < fv5Var.size(); i++) {
                        jSONArray.put(((ly3) fv5Var.get(i)).b());
                    }
                    jSONObject.put("sequences", jSONArray);
                    jSONObject.put("effects", this.d.a());
                    jSONObject.put("transmuxAudio", false);
                    jSONObject.put("transmuxVideo", this.e);
                    jSONObject.put("hdrMode", 0);
                    jSONObject.put("retainHdrFromUltraHdrImage", this.f);
                } catch (JSONException e) {
                    tgg.h("Composition", "JSON conversion failed.", e);
                    jSONObject = new JSONObject();
                }
                return jSONObject.toString();
            default:
                return super.toString();
        }
    }

    public ht2() {
    }
}
