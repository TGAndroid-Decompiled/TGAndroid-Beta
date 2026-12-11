package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class paa implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final saa d;

    public paa(saa saaVar, HashSet hashSet, Runnable runnable) {
        this.d = saaVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        saa saaVar = this.d;
        ArrayList arrayList = saaVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (saaVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                saaVar.a((li5) j10.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
