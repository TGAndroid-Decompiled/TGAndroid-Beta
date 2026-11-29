package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class q5a implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final t5a d;

    public q5a(t5a t5aVar, HashSet hashSet, Runnable runnable) {
        this.d = t5aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        t5a t5aVar = this.d;
        ArrayList arrayList = t5aVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (t5aVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                t5aVar.a((te5) b10.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
