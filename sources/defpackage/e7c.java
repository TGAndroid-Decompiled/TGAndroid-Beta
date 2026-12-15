package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class e7c extends p7 {
    public boolean a = false;
    public final j7c b;

    public e7c(j7c j7cVar) {
        this.b = j7cVar;
    }

    @Override
    public final void h() {
        j7c j7cVar = this.b;
        if (j7cVar.a.getVisibility() != 0) {
            j7cVar.a.setVisibility(0);
            j7cVar.a.setAlpha(0.0f);
        }
        j7cVar.r.setVisibility(8);
        j7cVar.d.f();
        j7cVar.a.animate().alpha(1.0f).setDuration(150L).setListener(null).start();
        j7cVar.s.animate().alpha(0.0f).setDuration(150L).setListener(new d7c(this, (byte) 0)).start();
        this.a = false;
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        String obj = editTextBoldCursor.getText().toString();
        i7c i7cVar = this.b.e;
        if (i7cVar.e != null) {
            Utilities.g.a(i7cVar.e);
            i7cVar.e = null;
        }
        if (TextUtils.isEmpty(obj)) {
            i7cVar.c.clear();
            i7cVar.d.clear();
            i7cVar.f();
            i7cVar.h.r.setVisibility(8);
        } else {
            int i = i7cVar.f + 1;
            i7cVar.f = i;
            sr3 sr3Var = Utilities.g;
            h7c h7cVar = new h7c(i7cVar, obj, i, (byte) 0);
            i7cVar.e = h7cVar;
            sr3Var.c(h7cVar, 300L);
        }
        if (!this.a && !TextUtils.isEmpty(obj)) {
            if (this.b.s.getVisibility() != 0) {
                this.b.s.setVisibility(0);
                this.b.s.setAlpha(0.0f);
            }
            this.b.a.animate().alpha(0.0f).setDuration(150L).setListener(new d7c(this, (byte) 1)).start();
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
