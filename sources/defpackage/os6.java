package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class os6 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final d17 e;

    public os6(Context context, d17 d17Var) {
        this.e = d17Var;
        MediaController mediaController = new MediaController(context, d17Var.b);
        this.a = mediaController;
        if (d17Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new y13(this));
        }
    }
}
