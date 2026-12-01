package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class cs6 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final t07 e;

    public cs6(Context context, t07 t07Var) {
        this.e = t07Var;
        MediaController mediaController = new MediaController(context, t07Var.b);
        this.a = mediaController;
        if (t07Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new u23(this));
        }
    }
}
