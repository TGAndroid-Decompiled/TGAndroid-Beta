package defpackage;

import org.json.JSONObject;
public final class pc5 {
    public final ssc a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final rc5 f;
    public final byte[] g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final int l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public Runnable r;

    public pc5(jjd jjdVar, rsc rscVar, JSONObject jSONObject, String str, byte[] bArr) {
        rc5 rc5Var;
        this.a = jjdVar.session;
        this.b = rscVar.msg_id;
        this.c = rscVar.expires;
        rscVar.body.clone();
        this.i = rscVar.trace_id;
        this.d = jSONObject.getString("id");
        this.e = jSONObject.optString("method");
        int optInt = jSONObject.optInt("errorCode", -1);
        this.l = optInt;
        String str2 = null;
        this.j = jSONObject.optString("errorMessage", null);
        if (optInt < 0 && jSONObject.has("transaction")) {
            rc5Var = new rc5(jSONObject.getJSONObject("transaction"));
        } else {
            rc5Var = null;
        }
        this.f = rc5Var;
        if (optInt < 0 && jSONObject.has("data")) {
            str2 = jSONObject.getJSONObject("data").toString();
        }
        this.k = str2;
        this.h = str;
        this.g = (byte[]) bArr.clone();
    }
}
