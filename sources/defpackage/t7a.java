package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class t7a implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final w7a d;

    public t7a(w7a w7aVar, HashSet hashSet, Runnable runnable) {
        this.d = w7aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        w7a w7aVar = this.d;
        ArrayList arrayList = w7aVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (w7aVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                w7aVar.a((ag5) m00.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
