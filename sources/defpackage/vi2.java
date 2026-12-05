package defpackage;

import android.content.ComponentName;
public final class vi2 implements Comparable {
    public final era a;
    public final ComponentName b;

    public vi2(era eraVar, ComponentName componentName) {
        this.a = eraVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((vi2) obj).a.m;
    }
}
