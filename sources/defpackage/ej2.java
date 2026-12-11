package defpackage;

import android.content.ComponentName;
public final class ej2 implements Comparable {
    public final fsa a;
    public final ComponentName b;

    public ej2(fsa fsaVar, ComponentName componentName) {
        this.a = fsaVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((ej2) obj).a.m;
    }
}
