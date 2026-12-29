package defpackage;

import org.json.JSONException;
public final class o43 implements Runnable {
    public final byte a;
    public final s43 b;
    public final JSONException c;

    public o43(s43 s43Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = s43Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        o33 o33Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        s43 s43Var = this.b;
        switch (b) {
            case 0:
                d43 d43Var = s43Var.f;
                if (d43Var != null) {
                    d43Var.r(new o33(new h1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    vy5.f("callback");
                    throw null;
                }
            default:
                d43 d43Var2 = s43Var.f;
                if (d43Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        o33Var = new o33(new h1((byte) 4), message);
                    } else {
                        o33Var = new o33(new h1((byte) 4), "Unknown error");
                    }
                    d43Var2.r(o33Var);
                    return;
                }
                vy5.f("callback");
                throw null;
        }
    }
}
