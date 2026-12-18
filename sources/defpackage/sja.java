package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class sja implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final vja d;

    public sja(vja vjaVar, HashSet hashSet, Runnable runnable) {
        this.d = vjaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        vja vjaVar = this.d;
        ArrayList arrayList = vjaVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (vjaVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                vjaVar.a((eo5) y40.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
