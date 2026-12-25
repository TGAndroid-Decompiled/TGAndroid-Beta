package defpackage;

import org.json.JSONException;
public final class r73 implements Runnable {
    public final byte a;
    public final v73 b;
    public final JSONException c;

    public r73(v73 v73Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = v73Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        q63 q63Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        v73 v73Var = this.b;
        switch (b) {
            case 0:
                g73 g73Var = v73Var.f;
                if (g73Var != null) {
                    g73Var.b(new q63(new h1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    n46.e("callback");
                    throw null;
                }
            default:
                g73 g73Var2 = v73Var.f;
                if (g73Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        q63Var = new q63(new h1((byte) 4), message);
                    } else {
                        q63Var = new q63(new h1((byte) 4), "Unknown error");
                    }
                    g73Var2.b(q63Var);
                    return;
                }
                n46.e("callback");
                throw null;
        }
    }
}
