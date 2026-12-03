package defpackage;

import org.json.JSONException;
public final class p43 implements Runnable {
    public final byte a;
    public final t43 b;
    public final JSONException c;

    public p43(t43 t43Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = t43Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        p33 p33Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        t43 t43Var = this.b;
        switch (b) {
            case 0:
                e43 e43Var = t43Var.f;
                if (e43Var != null) {
                    e43Var.a(new p33(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    ov5.e("callback");
                    throw null;
                }
            default:
                e43 e43Var2 = t43Var.f;
                if (e43Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        p33Var = new p33(new i1((byte) 4), message);
                    } else {
                        p33Var = new p33(new i1((byte) 4), "Unknown error");
                    }
                    e43Var2.a(p33Var);
                    return;
                }
                ov5.e("callback");
                throw null;
        }
    }
}
