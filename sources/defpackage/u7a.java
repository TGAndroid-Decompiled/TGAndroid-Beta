package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class u7a implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final x7a d;

    public u7a(x7a x7aVar, HashSet hashSet, Runnable runnable) {
        this.d = x7aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        x7a x7aVar = this.d;
        ArrayList arrayList = x7aVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (x7aVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                x7aVar.a((zf5) m00.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
