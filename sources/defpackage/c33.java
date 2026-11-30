package defpackage;

import org.json.JSONException;
public final class c33 implements Runnable {
    public final byte a;
    public final g33 b;
    public final JSONException c;

    public c33(g33 g33Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = g33Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        c23 c23Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        g33 g33Var = this.b;
        switch (b) {
            case 0:
                s23 s23Var = g33Var.f;
                if (s23Var != null) {
                    s23Var.a(new c23(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    xt5.e("callback");
                    throw null;
                }
            default:
                s23 s23Var2 = g33Var.f;
                if (s23Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        c23Var = new c23(new i1((byte) 4), message);
                    } else {
                        c23Var = new c23(new i1((byte) 4), "Unknown error");
                    }
                    s23Var2.a(c23Var);
                    return;
                }
                xt5.e("callback");
                throw null;
        }
    }
}
