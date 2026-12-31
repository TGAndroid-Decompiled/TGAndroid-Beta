package defpackage;

import android.os.Bundle;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class dg implements View.OnClickListener {
    public final byte a;
    public final s8d b;
    public final e c;
    public final AlertDialog$Builder d;

    public dg(s8d s8dVar, e eVar, AlertDialog$Builder alertDialog$Builder, byte b) {
        this.a = b;
        this.b = s8dVar;
        this.c = eVar;
        this.d = alertDialog$Builder;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        AlertDialog$Builder alertDialog$Builder = this.d;
        e eVar = this.c;
        s8d s8dVar = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", s8dVar.id);
                if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                    eVar.presentFragment(new ProfileActivity(bundle, null));
                }
                alertDialog$Builder.a.M0.run();
                return;
            default:
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", s8dVar.id);
                if (eVar.getMessagesController().C(bundle2, eVar, null, null)) {
                    eVar.presentFragment(new ProfileActivity(bundle2, null));
                }
                alertDialog$Builder.a.M0.run();
                return;
        }
    }
}
