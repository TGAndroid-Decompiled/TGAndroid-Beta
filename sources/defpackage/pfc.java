package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class pfc extends p7 {
    public boolean a = false;
    public final ufc b;

    public pfc(ufc ufcVar) {
        this.b = ufcVar;
    }

    @Override
    public final void h() {
        ufc ufcVar = this.b;
        if (ufcVar.a.getVisibility() != 0) {
            ufcVar.a.setVisibility(0);
            ufcVar.a.setAlpha(0.0f);
        }
        ufcVar.r.setVisibility(8);
        ufcVar.d.f();
        ufcVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        ufcVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new ofc(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        tfc tfcVar = this.b.e;
        if (tfcVar.e != null) {
            Utilities.g.a(tfcVar.e);
            tfcVar.e = null;
        }
        if (TextUtils.isEmpty(obj)) {
            tfcVar.c.clear();
            tfcVar.d.clear();
            tfcVar.f();
            tfcVar.h.r.setVisibility(8);
        } else {
            int i = tfcVar.f + 1;
            tfcVar.f = i;
            iu3 iu3Var = Utilities.g;
            sfc sfcVar = new sfc(tfcVar, obj, i, (byte) 0);
            tfcVar.e = sfcVar;
            iu3Var.c(sfcVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new ofc(this, (byte) 1)).start();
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
