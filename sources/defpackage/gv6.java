package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class gv6 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final w37 e;

    public gv6(Context context, w37 w37Var) {
        this.e = w37Var;
        MediaController mediaController = new MediaController(context, w37Var.b);
        this.a = mediaController;
        if (w37Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new j43(this));
        }
    }
}
