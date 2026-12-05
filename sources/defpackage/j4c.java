package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class j4c extends o7 {
    public boolean a = false;
    public final o4c b;

    public j4c(o4c o4cVar) {
        this.b = o4cVar;
    }

    @Override
    public final void h() {
        o4c o4cVar = this.b;
        if (o4cVar.a.getVisibility() != 0) {
            o4cVar.a.setVisibility(0);
            o4cVar.a.setAlpha(0.0f);
        }
        o4cVar.r.setVisibility(8);
        o4cVar.d.f();
        o4cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        o4cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new i4c(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        n4c n4cVar = this.b.e;
        if (n4cVar.e != null) {
            Utilities.g.a(n4cVar.e);
            n4cVar.e = null;
        }
        if (TextUtils.isEmpty(obj)) {
            n4cVar.c.clear();
            n4cVar.d.clear();
            n4cVar.f();
            n4cVar.h.r.setVisibility(8);
        } else {
            int i = n4cVar.f + 1;
            n4cVar.f = i;
            vq3 vq3Var = Utilities.g;
            m4c m4cVar = new m4c(n4cVar, obj, i, (byte) 0);
            n4cVar.e = m4cVar;
            vq3Var.c(m4cVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new i4c(this, (byte) 1)).start();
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
