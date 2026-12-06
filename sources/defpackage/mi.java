package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class mi extends cgc {
    public final AlertDialog$Builder e;

    public mi(String str, AlertDialog$Builder alertDialog$Builder) {
        super(str, (jub) null);
        this.e = alertDialog$Builder;
    }

    @Override
    public final void onClick(View view) {
        this.e.a.J0.run();
        super.onClick(view);
    }
}
