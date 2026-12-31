package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class v6a implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final y6a d;

    public v6a(y6a y6aVar, HashSet hashSet, Runnable runnable) {
        this.d = y6aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        y6a y6aVar = this.d;
        ArrayList arrayList = y6aVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (y6aVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                y6aVar.a((sg5) c50.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
