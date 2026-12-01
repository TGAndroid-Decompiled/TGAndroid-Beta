package defpackage;

import android.content.ComponentName;
public final class ii2 implements Comparable {
    public final ipa a;
    public final ComponentName b;

    public ii2(ipa ipaVar, ComponentName componentName) {
        this.a = ipaVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((ii2) obj).a.m;
    }
}
