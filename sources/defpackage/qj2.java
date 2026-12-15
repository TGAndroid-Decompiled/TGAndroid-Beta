package defpackage;

import android.content.ComponentName;
public final class qj2 implements Comparable {
    public final uta a;
    public final ComponentName b;

    public qj2(uta utaVar, ComponentName componentName) {
        this.a = utaVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((qj2) obj).a.m;
    }
}
