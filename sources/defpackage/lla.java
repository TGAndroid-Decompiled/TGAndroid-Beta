package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class lla implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final ola d;

    public lla(ola olaVar, HashSet hashSet, Runnable runnable) {
        this.d = olaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        ola olaVar = this.d;
        ArrayList arrayList = olaVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (olaVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                olaVar.a((lp5) y50.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
