package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class vs6 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final m17 e;

    public vs6(Context context, m17 m17Var) {
        this.e = m17Var;
        MediaController mediaController = new MediaController(context, m17Var.b);
        this.a = mediaController;
        if (m17Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new n33(this));
        }
    }
}
