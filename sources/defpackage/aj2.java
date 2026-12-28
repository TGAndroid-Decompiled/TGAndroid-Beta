package defpackage;

import android.content.ComponentName;
public final class aj2 implements Comparable {
    public final vra a;
    public final ComponentName b;

    public aj2(vra vraVar, ComponentName componentName) {
        this.a = vraVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((aj2) obj).a.m;
    }
}
