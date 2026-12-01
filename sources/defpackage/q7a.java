package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class q7a implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final t7a d;

    public q7a(t7a t7aVar, HashSet hashSet, Runnable runnable) {
        this.d = t7aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        t7a t7aVar = this.d;
        ArrayList arrayList = t7aVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (t7aVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                t7aVar.a((zf5) m00.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
