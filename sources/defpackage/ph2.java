package defpackage;

import android.content.ComponentName;
public final class ph2 implements Comparable {
    public final wma a;
    public final ComponentName b;

    public ph2(wma wmaVar, ComponentName componentName) {
        this.a = wmaVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((ph2) obj).a.m;
    }
}
