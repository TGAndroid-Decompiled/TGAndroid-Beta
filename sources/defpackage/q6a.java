package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class q6a implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final t6a d;

    public q6a(t6a t6aVar, HashSet hashSet, Runnable runnable) {
        this.d = t6aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        t6a t6aVar = this.d;
        ArrayList arrayList = t6aVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (t6aVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                t6aVar.a((bf5) b00.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
