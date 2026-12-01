package defpackage;

import android.content.ComponentName;
public final class ii2 implements Comparable {
    public final epa a;
    public final ComponentName b;

    public ii2(epa epaVar, ComponentName componentName) {
        this.a = epaVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((ii2) obj).a.m;
    }
}
