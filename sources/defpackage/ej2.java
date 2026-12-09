package defpackage;

import android.content.ComponentName;
public final class ej2 implements Comparable {
    public final nsa a;
    public final ComponentName b;

    public ej2(nsa nsaVar, ComponentName componentName) {
        this.a = nsaVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((ej2) obj).a.m;
    }
}
