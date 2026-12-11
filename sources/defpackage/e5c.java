package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class e5c extends p7 {
    public boolean a = false;
    public final j5c b;

    public e5c(j5c j5cVar) {
        this.b = j5cVar;
    }

    @Override
    public final void h() {
        j5c j5cVar = this.b;
        if (j5cVar.a.getVisibility() != 0) {
            j5cVar.a.setVisibility(0);
            j5cVar.a.setAlpha(0.0f);
        }
        j5cVar.r.setVisibility(8);
        j5cVar.d.f();
        j5cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        j5cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new d5c(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        i5c i5cVar = this.b.e;
        if (i5cVar.e != null) {
            Utilities.g.a(i5cVar.e);
            i5cVar.e = null;
        }
        if (TextUtils.isEmpty(obj)) {
            i5cVar.c.clear();
            i5cVar.d.clear();
            i5cVar.f();
            i5cVar.h.r.setVisibility(8);
        } else {
            int i = i5cVar.f + 1;
            i5cVar.f = i;
            cr3 cr3Var = Utilities.g;
            h5c h5cVar = new h5c(i5cVar, obj, i, (byte) 0);
            i5cVar.e = h5cVar;
            cr3Var.c(h5cVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new d5c(this, (byte) 1)).start();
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
