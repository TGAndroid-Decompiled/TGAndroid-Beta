package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class vhc extends p7 {
    public boolean a = false;
    public final aic b;

    public vhc(aic aicVar) {
        this.b = aicVar;
    }

    @Override
    public final void h() {
        aic aicVar = this.b;
        if (aicVar.a.getVisibility() != 0) {
            aicVar.a.setVisibility(0);
            aicVar.a.setAlpha(0.0f);
        }
        aicVar.r.setVisibility(8);
        aicVar.d.f();
        aicVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        aicVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new uhc(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        zhc zhcVar = this.b.e;
        if (zhcVar.e != null) {
            Utilities.g.a(zhcVar.e);
            zhcVar.e = null;
        }
        if (TextUtils.isEmpty(obj)) {
            zhcVar.c.clear();
            zhcVar.d.clear();
            zhcVar.f();
            zhcVar.h.r.setVisibility(8);
        } else {
            int i = zhcVar.f + 1;
            zhcVar.f = i;
            pv3 pv3Var = Utilities.g;
            yhc yhcVar = new yhc(zhcVar, obj, i, (byte) 0);
            zhcVar.e = yhcVar;
            pv3Var.c(yhcVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new uhc(this, (byte) 1)).start();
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
