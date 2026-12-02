package defpackage;

import android.content.ComponentName;
public final class vi2 implements Comparable {
    public final xpa a;
    public final ComponentName b;

    public vi2(xpa xpaVar, ComponentName componentName) {
        this.a = xpaVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((vi2) obj).a.m;
    }
}
