package defpackage;

import org.json.JSONException;
public final class l53 implements Runnable {
    public final byte a;
    public final p53 b;
    public final JSONException c;

    public l53(p53 p53Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = p53Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        l43 l43Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        p53 p53Var = this.b;
        switch (b) {
            case 0:
                a53 a53Var = p53Var.f;
                if (a53Var != null) {
                    a53Var.M(new l43(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    gy5.e("callback");
                    throw null;
                }
            default:
                a53 a53Var2 = p53Var.f;
                if (a53Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        l43Var = new l43(new i1((byte) 4), message);
                    } else {
                        l43Var = new l43(new i1((byte) 4), "Unknown error");
                    }
                    a53Var2.M(l43Var);
                    return;
                }
                gy5.e("callback");
                throw null;
        }
    }
}
