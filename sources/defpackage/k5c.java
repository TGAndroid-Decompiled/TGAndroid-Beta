package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class k5c extends p7 {
    public boolean a = false;
    public final p5c b;

    public k5c(p5c p5cVar) {
        this.b = p5cVar;
    }

    @Override
    public final void h() {
        p5c p5cVar = this.b;
        if (p5cVar.a.getVisibility() != 0) {
            p5cVar.a.setVisibility(0);
            p5cVar.a.setAlpha(0.0f);
        }
        p5cVar.r.setVisibility(8);
        p5cVar.d.f();
        p5cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        p5cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new j5c(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        o5c o5cVar = this.b.e;
        if (o5cVar.e != null) {
            Utilities.g.a(o5cVar.e);
            o5cVar.e = null;
        }
        if (TextUtils.isEmpty(obj)) {
            o5cVar.c.clear();
            o5cVar.d.clear();
            o5cVar.f();
            o5cVar.h.r.setVisibility(8);
        } else {
            int i = o5cVar.f + 1;
            o5cVar.f = i;
            dr3 dr3Var = Utilities.g;
            n5c n5cVar = new n5c(o5cVar, obj, i, (byte) 0);
            o5cVar.e = n5cVar;
            dr3Var.c(n5cVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new j5c(this, (byte) 1)).start();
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
