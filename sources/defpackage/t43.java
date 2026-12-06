package defpackage;

import org.json.JSONException;
public final class t43 implements Runnable {
    public final byte a;
    public final x43 b;
    public final JSONException c;

    public t43(x43 x43Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = x43Var;
        this.c = jSONException;
    }

    @Override
    public final void run() {
        u33 u33Var;
        byte b = this.a;
        JSONException jSONException = this.c;
        x43 x43Var = this.b;
        switch (b) {
            case 0:
                j43 j43Var = x43Var.f;
                if (j43Var != null) {
                    j43Var.F(new u33(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    dw5.e("callback");
                    throw null;
                }
            default:
                j43 j43Var2 = x43Var.f;
                if (j43Var2 != null) {
                    String message = jSONException.getMessage();
                    if (message != null && message.length() > 0) {
                        u33Var = new u33(new i1((byte) 4), message);
                    } else {
                        u33Var = new u33(new i1((byte) 4), "Unknown error");
                    }
                    j43Var2.F(u33Var);
                    return;
                }
                dw5.e("callback");
                throw null;
        }
    }
}
