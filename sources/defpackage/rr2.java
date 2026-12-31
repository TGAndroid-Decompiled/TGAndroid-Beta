package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class rr2 {
    public final byte a = 0;
    public vr5 b;
    public rfi c;
    public ax3 d;
    public boolean e;
    public boolean f;

    public rr2(List list, rfi rfiVar, ax3 ax3Var, boolean z, boolean z2) {
        boolean z3 = true;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ((uw3) it.next()).getClass();
        } else {
            z3 = false;
        }
        a7i.e("Composition must have at least one non-looping sequence.", z3);
        this.b = vr5.q(list);
        this.c = rfiVar;
        this.d = ax3Var;
        this.e = z;
        this.f = z2;
    }

    public final rr2 a() {
        return new rr2(this.b, this.c, this.d, this.e, this.f);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                vr5 vr5Var = this.b;
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < vr5Var.size(); i++) {
                        jSONArray.put(((uw3) vr5Var.get(i)).b());
                    }
                    jSONObject.put("sequences", jSONArray);
                    jSONObject.put("effects", this.d.a());
                    jSONObject.put("transmuxAudio", false);
                    jSONObject.put("transmuxVideo", this.e);
                    jSONObject.put("hdrMode", 0);
                    jSONObject.put("retainHdrFromUltraHdrImage", this.f);
                } catch (JSONException e) {
                    log.h("Composition", "JSON conversion failed.", e);
                    jSONObject = new JSONObject();
                }
                return jSONObject.toString();
            default:
                return super.toString();
        }
    }

    public rr2() {
    }
}
