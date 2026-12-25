package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class tj extends csc {
    public final AlertDialog$Builder e;

    public tj(String str, AlertDialog$Builder alertDialog$Builder) {
        super(str, (v5c) null);
        this.e = alertDialog$Builder;
    }

    @Override
    public final void onClick(View view) {
        this.e.a.M0.run();
        super.onClick(view);
    }
}
