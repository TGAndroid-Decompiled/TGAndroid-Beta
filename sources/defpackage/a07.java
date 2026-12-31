package defpackage;

import android.os.Build;
import android.os.Bundle;
public final class a07 {
    public byte a = 1;
    public boolean b;
    public boolean c;
    public boolean d;
    public Bundle e;

    public a07() {
        this.b = Build.VERSION.SDK_INT >= 30;
    }
}
