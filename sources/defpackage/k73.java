package defpackage;

import org.json.JSONException;
public final class k73 implements Runnable {
    public final byte a;
    public final o73 b;
    public final JSONException c;

    public k73(o73 o73Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = o73Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        k63 k63Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        o73 o73Var = this.b;
        switch (b) {
            case 0:
                a73 a73Var = o73Var.f;
                if (a73Var != null) {
                    a73Var.v(new k63(new h1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    i46.f("callback");
                    throw null;
                }
            default:
                a73 a73Var2 = o73Var.f;
                if (a73Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        k63Var = new k63(new h1((byte) 4), message);
                    } else {
                        k63Var = new k63(new h1((byte) 4), "Unknown error");
                    }
                    a73Var2.v(k63Var);
                    return;
                }
                i46.f("callback");
                throw null;
        }
    }
}
