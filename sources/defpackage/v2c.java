package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class v2c extends n7 {
    public boolean a = false;
    public final a3c b;

    public v2c(a3c a3cVar) {
        this.b = a3cVar;
    }

    @Override
    public final void h() {
        a3c a3cVar = this.b;
        if (a3cVar.a.getVisibility() != 0) {
            a3cVar.a.setVisibility(0);
            a3cVar.a.setAlpha(0.0f);
        }
        a3cVar.r.setVisibility(8);
        a3cVar.d.f();
        a3cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        a3cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new u2c(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        z2c z2cVar = this.b.e;
        if (z2cVar.e != null) {
            Utilities.g.a(z2cVar.e);
            z2cVar.e = null;
        }
        if (TextUtils.isEmpty(obj)) {
            z2cVar.c.clear();
            z2cVar.d.clear();
            z2cVar.f();
            z2cVar.h.r.setVisibility(8);
        } else {
            int i = z2cVar.f + 1;
            z2cVar.f = i;
            vq3 vq3Var = Utilities.g;
            y2c y2cVar = new y2c(z2cVar, obj, i, (byte) 0);
            z2cVar.e = y2cVar;
            vq3Var.c(y2cVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new u2c(this, (byte) 1)).start();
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
