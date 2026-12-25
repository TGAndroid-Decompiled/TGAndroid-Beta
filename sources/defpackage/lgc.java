package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class lgc extends p7 {
    public boolean a = false;
    public final qgc b;

    public lgc(qgc qgcVar) {
        this.b = qgcVar;
    }

    @Override
    public final void h() {
        qgc qgcVar = this.b;
        if (qgcVar.a.getVisibility() != 0) {
            qgcVar.a.setVisibility(0);
            qgcVar.a.setAlpha(0.0f);
        }
        qgcVar.r.setVisibility(8);
        qgcVar.d.f();
        qgcVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        qgcVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new kgc(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        pgc pgcVar = this.b.e;
        if (pgcVar.e != null) {
            Utilities.g.a(pgcVar.e);
            pgcVar.e = null;
        }
        if (TextUtils.isEmpty(obj)) {
            pgcVar.c.clear();
            pgcVar.d.clear();
            pgcVar.f();
            pgcVar.h.r.setVisibility(8);
        } else {
            int i = pgcVar.f + 1;
            pgcVar.f = i;
            nv3 nv3Var = Utilities.g;
            ogc ogcVar = new ogc(pgcVar, obj, i, (byte) 0);
            pgcVar.e = ogcVar;
            nv3Var.c(ogcVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new kgc(this, (byte) 1)).start();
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
