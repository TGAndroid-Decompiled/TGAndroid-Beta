package defpackage;

import android.content.ComponentName;
public final class aj2 implements Comparable {
    public final rra a;
    public final ComponentName b;

    public aj2(rra rraVar, ComponentName componentName) {
        this.a = rraVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((aj2) obj).a.m;
    }
}
