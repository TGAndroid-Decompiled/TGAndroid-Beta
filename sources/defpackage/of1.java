package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class of1 implements vqb {
    public final List a;

    public of1(ArrayList arrayList) {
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
    public final long e(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        uaf.f(z);
        return 0L;
    }

    @Override
    public final List f(long j) {
        if (j >= 0) {
            return this.a;
        }
        return Collections.EMPTY_LIST;
    }

    @Override
    public final int g() {
        return 1;
    }

    public of1(List list) {
        this.a = list;
    }
}
