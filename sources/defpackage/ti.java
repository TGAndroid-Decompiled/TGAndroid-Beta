package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ti extends drc {
    public final AlertDialog$Builder e;

    public ti(String str, AlertDialog$Builder alertDialog$Builder) {
        super(str, (a5c) null);
        this.e = alertDialog$Builder;
    }

    @Override
    public final void onClick(View view) {
        this.e.a.M0.run();
        super.onClick(view);
    }
}
