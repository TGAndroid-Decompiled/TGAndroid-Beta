package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class q9a implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final t9a d;

    public q9a(t9a t9aVar, HashSet hashSet, Runnable runnable) {
        this.d = t9aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        t9a t9aVar = this.d;
        ArrayList arrayList = t9aVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (t9aVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                t9aVar.a((ch5) a10.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
