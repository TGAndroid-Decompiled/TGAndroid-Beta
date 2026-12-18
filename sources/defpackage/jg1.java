package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class jg1 implements owb {
    public final List a;

    public jg1(ArrayList arrayList) {
        this.a = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override
    public final int a(long j) {
        if (j < 0) {
            return 0;
        }
        return -1;
    }

    @Override
    public final long d(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        return 0L;
    }

    @Override
    public final List h(long j) {
        if (j >= 0) {
            return this.a;
        }
        return Collections.EMPTY_LIST;
    }

    @Override
    public final int l() {
        return 1;
    }

    public jg1(List list) {
        this.a = list;
    }
}
