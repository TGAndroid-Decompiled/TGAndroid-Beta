package defpackage;

import org.json.JSONException;
public final class h53 implements Runnable {
    public final byte a;
    public final l53 b;
    public final JSONException c;

    public h53(l53 l53Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = l53Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        h43 h43Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        l53 l53Var = this.b;
        switch (b) {
            case 0:
                w43 w43Var = l53Var.f;
                if (w43Var != null) {
                    w43Var.b(new h43(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    ry5.e("callback");
                    throw null;
                }
            default:
                w43 w43Var2 = l53Var.f;
                if (w43Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        h43Var = new h43(new i1((byte) 4), message);
                    } else {
                        h43Var = new h43(new i1((byte) 4), "Unknown error");
                    }
                    w43Var2.b(h43Var);
                    return;
                }
                ry5.e("callback");
                throw null;
        }
    }
}
