package defpackage;

import org.json.JSONException;
public final class n43 implements Runnable {
    public final byte a;
    public final r43 b;
    public final JSONException c;

    public n43(r43 r43Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = r43Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        n33 n33Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        r43 r43Var = this.b;
        switch (b) {
            case 0:
                c43 c43Var = r43Var.f;
                if (c43Var != null) {
                    c43Var.r(new n33(new h1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    uy5.f("callback");
                    throw null;
                }
            default:
                c43 c43Var2 = r43Var.f;
                if (c43Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        n33Var = new n33(new h1((byte) 4), message);
                    } else {
                        n33Var = new n33(new h1((byte) 4), "Unknown error");
                    }
                    c43Var2.r(n33Var);
                    return;
                }
                uy5.f("callback");
                throw null;
        }
    }
}
