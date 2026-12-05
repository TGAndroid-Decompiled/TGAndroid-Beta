package defpackage;

import org.json.JSONException;
public final class q43 implements Runnable {
    public final byte a;
    public final u43 b;
    public final JSONException c;

    public q43(u43 u43Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = u43Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        p33 p33Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        u43 u43Var = this.b;
        switch (b) {
            case 0:
                f43 f43Var = u43Var.f;
                if (f43Var != null) {
                    f43Var.a(new p33(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    yv5.e("callback");
                    throw null;
                }
            default:
                f43 f43Var2 = u43Var.f;
                if (f43Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        p33Var = new p33(new i1((byte) 4), message);
                    } else {
                        p33Var = new p33(new i1((byte) 4), "Unknown error");
                    }
                    f43Var2.a(p33Var);
                    return;
                }
                yv5.e("callback");
                throw null;
        }
    }
}
