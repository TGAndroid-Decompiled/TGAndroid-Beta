package defpackage;

import org.json.JSONException;
public final class a33 implements Runnable {
    public final byte a;
    public final e33 b;
    public final JSONException c;

    public a33(e33 e33Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = e33Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        b23 b23Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        e33 e33Var = this.b;
        switch (b) {
            case 0:
                q23 q23Var = e33Var.f;
                if (q23Var != null) {
                    q23Var.B(new b23(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    us5.e("callback");
                    throw null;
                }
            default:
                q23 q23Var2 = e33Var.f;
                if (q23Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        b23Var = new b23(new i1((byte) 4), message);
                    } else {
                        b23Var = new b23(new i1((byte) 4), "Unknown error");
                    }
                    q23Var2.B(b23Var);
                    return;
                }
                us5.e("callback");
                throw null;
        }
    }
}
