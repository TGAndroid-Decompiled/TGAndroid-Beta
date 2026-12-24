package defpackage;

import org.json.JSONException;
public final class t73 implements Runnable {
    public final byte a;
    public final x73 b;
    public final JSONException c;

    public t73(x73 x73Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = x73Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        s63 s63Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        x73 x73Var = this.b;
        switch (b) {
            case 0:
                i73 i73Var = x73Var.f;
                if (i73Var != null) {
                    i73Var.b(new s63(new h1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    q46.e("callback");
                    throw null;
                }
            default:
                i73 i73Var2 = x73Var.f;
                if (i73Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        s63Var = new s63(new h1((byte) 4), message);
                    } else {
                        s63Var = new s63(new h1((byte) 4), "Unknown error");
                    }
                    i73Var2.b(s63Var);
                    return;
                }
                q46.e("callback");
                throw null;
        }
    }
}
