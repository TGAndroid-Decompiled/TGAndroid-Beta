package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class u2c extends n7 {
    public boolean a = false;
    public final z2c b;

    public u2c(z2c z2cVar) {
        this.b = z2cVar;
    }

    @Override
    public final void h() {
        z2c z2cVar = this.b;
        if (z2cVar.a.getVisibility() != 0) {
            z2cVar.a.setVisibility(0);
            z2cVar.a.setAlpha(0.0f);
        }
        z2cVar.r.setVisibility(8);
        z2cVar.d.f();
        z2cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        z2cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new t2c(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        y2c y2cVar = this.b.e;
        if (y2cVar.e != null) {
            Utilities.g.a(y2cVar.e);
            y2cVar.e = null;
        }
        if (TextUtils.isEmpty(obj)) {
            y2cVar.c.clear();
            y2cVar.d.clear();
            y2cVar.f();
            y2cVar.h.r.setVisibility(8);
        } else {
            int i = y2cVar.f + 1;
            y2cVar.f = i;
            uq3 uq3Var = Utilities.g;
            x2c x2cVar = new x2c(y2cVar, obj, i, (byte) 0);
            y2cVar.e = x2cVar;
            uq3Var.d(x2cVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new t2c(this, (byte) 1)).start();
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
