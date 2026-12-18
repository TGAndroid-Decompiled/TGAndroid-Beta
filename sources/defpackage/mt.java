package defpackage;

import java.util.ArrayList;
import java.util.Collection;
public final class mt extends z2 {
    public final transient byte h;

    public mt() {
        super(bt2.c(12));
        sje.b(3, "expectedValuesPerKey");
        this.h = (byte) 3;
    }

    @Override
    public final Collection m() {
        return new ArrayList(this.h);
    }
}
