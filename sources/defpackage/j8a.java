package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class j8a implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final m8a d;

    public j8a(m8a m8aVar, HashSet hashSet, Runnable runnable) {
        this.d = m8aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        m8a m8aVar = this.d;
        ArrayList arrayList = m8aVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (m8aVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                m8aVar.a((ug5) z00.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
