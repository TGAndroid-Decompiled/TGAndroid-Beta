package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class dv6 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final t37 e;

    public dv6(Context context, t37 t37Var) {
        this.e = t37Var;
        MediaController mediaController = new MediaController(context, t37Var.b);
        this.a = mediaController;
        if (t37Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new j43(this));
        }
    }
}
