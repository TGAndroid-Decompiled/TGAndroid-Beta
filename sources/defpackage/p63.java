package defpackage;

import org.json.JSONException;
public final class p63 implements Runnable {
    public final byte a;
    public final t63 b;
    public final JSONException c;

    public p63(t63 t63Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = t63Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        p53 p53Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        t63 t63Var = this.b;
        switch (b) {
            case 0:
                e63 e63Var = t63Var.f;
                if (e63Var != null) {
                    e63Var.b(new p53(new h1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    j36.e("callback");
                    throw null;
                }
            default:
                e63 e63Var2 = t63Var.f;
                if (e63Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        p53Var = new p53(new h1((byte) 4), message);
                    } else {
                        p53Var = new p53(new h1((byte) 4), "Unknown error");
                    }
                    e63Var2.b(p53Var);
                    return;
                }
                j36.e("callback");
                throw null;
        }
    }
}
