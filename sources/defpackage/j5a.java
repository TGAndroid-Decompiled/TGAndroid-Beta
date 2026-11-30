package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class j5a implements View.OnKeyListener {
    public boolean a;
    public final HashSet b;
    public final Runnable c;
    public final m5a d;

    public j5a(m5a m5aVar, HashSet hashSet, Runnable runnable) {
        this.d = m5aVar;
        this.b = hashSet;
        this.c = runnable;
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        m5a m5aVar = this.d;
        ArrayList arrayList = m5aVar.e;
        if (i == 67) {
            boolean z = true;
            if (keyEvent.getAction() == 0) {
                if (m5aVar.b.length() != 0) {
                    z = false;
                }
                this.a = z;
                return false;
            } else if (keyEvent.getAction() == 1 && this.a && !arrayList.isEmpty()) {
                m5aVar.a((xd5) b00.g(1, arrayList), this.b, this.c);
                return true;
            }
        }
        return false;
    }
}
