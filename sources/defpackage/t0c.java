package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class t0c extends n7 {
    public boolean a = false;
    public final y0c b;

    public t0c(y0c y0cVar) {
        this.b = y0cVar;
    }

    @Override
    public final void h() {
        y0c y0cVar = this.b;
        if (y0cVar.a.getVisibility() != 0) {
            y0cVar.a.setVisibility(0);
            y0cVar.a.setAlpha(0.0f);
        }
        y0cVar.r.setVisibility(8);
        y0cVar.d.f();
        y0cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        y0cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new s0c(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        x0c x0cVar = this.b.e;
        if (x0cVar.e != null) {
            Utilities.g.a(x0cVar.e);
            x0cVar.e = null;
        }
        if (TextUtils.isEmpty(obj)) {
            x0cVar.c.clear();
            x0cVar.d.clear();
            x0cVar.f();
            x0cVar.h.r.setVisibility(8);
        } else {
            int i = x0cVar.f + 1;
            x0cVar.f = i;
            gp3 gp3Var = Utilities.g;
            w0c w0cVar = new w0c(x0cVar, obj, i, (byte) 0);
            x0cVar.e = w0cVar;
            gp3Var.d(w0cVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new s0c(this, (byte) 1)).start();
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
