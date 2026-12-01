package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class a2c extends n7 {
    public boolean a = false;
    public final f2c b;

    public a2c(f2c f2cVar) {
        this.b = f2cVar;
    }

    @Override
    public final void h() {
        f2c f2cVar = this.b;
        if (f2cVar.a.getVisibility() != 0) {
            f2cVar.a.setVisibility(0);
            f2cVar.a.setAlpha(0.0f);
        }
        f2cVar.r.setVisibility(8);
        f2cVar.d.f();
        f2cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        f2cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new z1c(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        e2c e2cVar = this.b.e;
        if (e2cVar.e != null) {
            Utilities.g.a(e2cVar.e);
            e2cVar.e = null;
        }
        if (TextUtils.isEmpty(obj)) {
            e2cVar.c.clear();
            e2cVar.d.clear();
            e2cVar.f();
            e2cVar.h.r.setVisibility(8);
        } else {
            int i = e2cVar.f + 1;
            e2cVar.f = i;
            aq3 aq3Var = Utilities.g;
            d2c d2cVar = new d2c(e2cVar, obj, i, (byte) 0);
            e2cVar.e = d2cVar;
            aq3Var.d(d2cVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new z1c(this, (byte) 1)).start();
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
