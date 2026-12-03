package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gi extends gec {
    public final AlertDialog$Builder e;

    public gi(String str, AlertDialog$Builder alertDialog$Builder) {
        super(str, (psb) null);
        this.e = alertDialog$Builder;
    }

    @Override
    public final void onClick(View view) {
        this.e.a.M0.run();
        super.onClick(view);
    }
}
