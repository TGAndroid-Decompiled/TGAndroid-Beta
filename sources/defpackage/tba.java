package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class tba implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final wba d;

    public tba(wba wbaVar, HashSet hashSet, Runnable runnable) {
        this.d = wbaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        wba wbaVar = this.d;
        ArrayList arrayList = wbaVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (wbaVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                wbaVar.a((gj5) o40.h(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
