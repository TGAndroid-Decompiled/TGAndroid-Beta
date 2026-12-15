package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class tp7 implements tpb, Serializable {
    @Override
    public final Object get() {
        return new ArrayList(2);
    }
}
