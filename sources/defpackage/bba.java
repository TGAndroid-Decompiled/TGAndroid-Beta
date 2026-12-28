package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class bba implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final eba d;

    public bba(eba ebaVar, HashSet hashSet, Runnable runnable) {
        this.d = ebaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        eba ebaVar = this.d;
        ArrayList arrayList = ebaVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (ebaVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                ebaVar.a((pj5) h50.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
