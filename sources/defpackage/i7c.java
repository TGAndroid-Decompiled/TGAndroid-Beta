package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class i7c extends p7 {
    public boolean a = false;
    public final n7c b;

    public i7c(n7c n7cVar) {
        this.b = n7cVar;
    }

    @Override
    public final void h() {
        n7c n7cVar = this.b;
        if (n7cVar.a.getVisibility() != 0) {
            n7cVar.a.setVisibility(0);
            n7cVar.a.setAlpha(0.0f);
        }
        n7cVar.r.setVisibility(8);
        n7cVar.d.f();
        n7cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        n7cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new h7c(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        m7c m7cVar = this.b.e;
        if (m7cVar.e != null) {
            Utilities.g.a(m7cVar.e);
            m7cVar.e = null;
        }
        if (TextUtils.isEmpty(obj)) {
            m7cVar.c.clear();
            m7cVar.d.clear();
            m7cVar.f();
            m7cVar.h.r.setVisibility(8);
        } else {
            int i = m7cVar.f + 1;
            m7cVar.f = i;
            tr3 tr3Var = Utilities.g;
            l7c l7cVar = new l7c(m7cVar, obj, i, (byte) 0);
            m7cVar.e = l7cVar;
            tr3Var.c(l7cVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new h7c(this, (byte) 1)).start();
            this.b.e.d.clear();
            this.b.e.c.clear();
            this.b.e.f();
            this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
            this.a = true;
        } else if (this.a && TextUtils.isEmpty(obj)) {
            h();
        }
    }
}
