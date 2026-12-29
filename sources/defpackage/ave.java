package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ave extends n7 {
    public boolean a = false;
    public final eve b;

    public ave(eve eveVar) {
        this.b = eveVar;
    }

    @Override
    public final void h() {
        eve eveVar = this.b;
        if (eveVar.a.getVisibility() != 0) {
            eveVar.a.setVisibility(0);
            eveVar.a.setAlpha(0.0f);
        }
        eveVar.r.setVisibility(8);
        eveVar.d.f();
        eveVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        eveVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new zue(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        tha thaVar = this.b.e;
        if (((dve) thaVar.h) != null) {
            Utilities.g.a((dve) thaVar.h);
            thaVar.h = null;
        }
        if (TextUtils.isEmpty(obj)) {
            ((ArrayList) thaVar.e).clear();
            ((ArrayList) thaVar.f).clear();
            thaVar.f();
            ((eve) thaVar.n).r.setVisibility(8);
        } else {
            int i = thaVar.d + 1;
            thaVar.d = i;
            js3 js3Var = Utilities.g;
            dve dveVar = new dve(thaVar, obj, i, (byte) 0);
            thaVar.h = dveVar;
            js3Var.c(dveVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new zue(this, (byte) 1)).start();
            ((ArrayList) this.b.e.f).clear();
            ((ArrayList) this.b.e.e).clear();
            this.b.e.f();
            this.b.s.animate().setListener(null).alpha(1.0f).setDuration(150L).start();
            this.a = true;
        } else if (this.a && TextUtils.isEmpty(obj)) {
            h();
        }
    }
}
