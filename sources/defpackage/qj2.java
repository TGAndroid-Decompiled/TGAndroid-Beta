package defpackage;

import android.content.ComponentName;
public final class qj2 implements Comparable {
    public final lva a;
    public final ComponentName b;

    public qj2(lva lvaVar, ComponentName componentName) {
        this.a = lvaVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((qj2) obj).a.m;
    }
}
