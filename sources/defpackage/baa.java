package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class baa implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final eaa d;

    public baa(eaa eaaVar, HashSet hashSet, Runnable runnable) {
        this.d = eaaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        eaa eaaVar = this.d;
        ArrayList arrayList = eaaVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (eaaVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                eaaVar.a((ih5) f10.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
