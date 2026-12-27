package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class sj extends pce {
    public final AlertDialog$Builder e;

    public sj(String str, AlertDialog$Builder alertDialog$Builder) {
        super(str, (gqd) null);
        this.e = alertDialog$Builder;
    }

    @Override
    public final void onClick(View view) {
        this.e.a.M0.run();
        super.onClick(view);
    }
}
