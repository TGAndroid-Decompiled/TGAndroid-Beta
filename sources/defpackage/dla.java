package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class dla implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final gla d;

    public dla(gla glaVar, HashSet hashSet, Runnable runnable) {
        this.d = glaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        gla glaVar = this.d;
        ArrayList arrayList = glaVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (glaVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                glaVar.a((cp5) w50.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
