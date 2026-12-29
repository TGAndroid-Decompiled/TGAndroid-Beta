package defpackage;

import org.json.JSONObject;
public final class rc5 {
    public final lvc a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final tc5 f;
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

    public rc5(dmd dmdVar, kvc kvcVar, JSONObject jSONObject, String str, byte[] bArr) {
        tc5 tc5Var;
        this.a = dmdVar.session;
        this.b = kvcVar.msg_id;
        this.c = kvcVar.expires;
        kvcVar.body.clone();
        this.i = kvcVar.trace_id;
        this.d = jSONObject.getString("id");
        this.e = jSONObject.optString("method");
        int optInt = jSONObject.optInt("errorCode", -1);
        this.l = optInt;
        String str2 = null;
        this.j = jSONObject.optString("errorMessage", null);
        if (optInt < 0 && jSONObject.has("transaction")) {
            tc5Var = new tc5(jSONObject.getJSONObject("transaction"));
        } else {
            tc5Var = null;
        }
        this.f = tc5Var;
        if (optInt < 0 && jSONObject.has("data")) {
            str2 = jSONObject.getJSONObject("data").toString();
        }
        this.k = str2;
        this.h = str;
        this.g = (byte[]) bArr.clone();
    }
}
