package defpackage;

import java.util.Map;
public final class ul6 implements bt4 {
    public final wl6 a;

    public ul6(wl6 wl6Var) {
        this.a = wl6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        wl6 wl6Var = this.a;
        wl6Var.getClass();
        entry.getClass();
        return new tl6(entry, wl6Var);
    }
}
