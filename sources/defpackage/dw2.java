package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class dw2 {
    public final byte a = 0;
    public b16 b;
    public wuf c;
    public x14 d;
    public boolean e;
    public boolean f;

    public dw2(List list, wuf wufVar, x14 x14Var, boolean z, boolean z2) {
        boolean z3 = true;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ((r14) it.next()).getClass();
        } else {
            z3 = false;
        }
        alf.e("Composition must have at least one non-looping sequence.", z3);
        this.b = b16.q(list);
        this.c = wufVar;
        this.d = x14Var;
        this.e = z;
        this.f = z2;
    }

    public final dw2 a() {
        return new dw2(this.b, this.c, this.d, this.e, this.f);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                b16 b16Var = this.b;
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < b16Var.size(); i++) {
                        jSONArray.put(((r14) b16Var.get(i)).b());
                    }
                    jSONObject.put("sequences", jSONArray);
                    jSONObject.put("effects", this.d.a());
                    jSONObject.put("transmuxAudio", false);
                    jSONObject.put("transmuxVideo", this.e);
                    jSONObject.put("hdrMode", 0);
                    jSONObject.put("retainHdrFromUltraHdrImage", this.f);
                } catch (JSONException e) {
                    j3e.h("Composition", "JSON conversion failed.", e);
                    jSONObject = new JSONObject();
                }
                return jSONObject.toString();
            default:
                return super.toString();
        }
    }

    public dw2() {
    }
}
