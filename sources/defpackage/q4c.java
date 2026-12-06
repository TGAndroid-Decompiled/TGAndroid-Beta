package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class q4c extends p7 {
    public boolean a = false;
    public final v4c b;

    public q4c(v4c v4cVar) {
        this.b = v4cVar;
    }

    @Override
    public final void h() {
        v4c v4cVar = this.b;
        if (v4cVar.a.getVisibility() != 0) {
            v4cVar.a.setVisibility(0);
            v4cVar.a.setAlpha(0.0f);
        }
        v4cVar.r.setVisibility(8);
        v4cVar.d.f();
        v4cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        v4cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new p4c(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        u4c u4cVar = this.b.e;
        if (u4cVar.e != null) {
            Utilities.g.a(u4cVar.e);
            u4cVar.e = null;
        }
        if (TextUtils.isEmpty(obj)) {
            u4cVar.c.clear();
            u4cVar.d.clear();
            u4cVar.f();
            u4cVar.h.r.setVisibility(8);
        } else {
            int i = u4cVar.f + 1;
            u4cVar.f = i;
            ar3 ar3Var = Utilities.g;
            t4c t4cVar = new t4c(u4cVar, obj, i, (byte) 0);
            u4cVar.e = t4cVar;
            ar3Var.c(t4cVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new p4c(this, (byte) 1)).start();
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
