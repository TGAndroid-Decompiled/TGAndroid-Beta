package defpackage;

import android.content.ComponentName;
public final class ii2 implements Comparable {
    public final hpa a;
    public final ComponentName b;

    public ii2(hpa hpaVar, ComponentName componentName) {
        this.a = hpaVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((ii2) obj).a.m;
    }
}
