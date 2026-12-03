package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class i8a implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final l8a d;

    public i8a(l8a l8aVar, HashSet hashSet, Runnable runnable) {
        this.d = l8aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        l8a l8aVar = this.d;
        ArrayList arrayList = l8aVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (l8aVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                l8aVar.a((tg5) z00.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
