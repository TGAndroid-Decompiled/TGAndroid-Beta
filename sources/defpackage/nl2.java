package defpackage;

import android.content.ComponentName;
public final class nl2 implements Comparable {
    public final t2b a;
    public final ComponentName b;

    public nl2(t2b t2bVar, ComponentName componentName) {
        this.a = t2bVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((nl2) obj).a.m;
    }
}
