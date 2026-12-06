package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class mt6 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final d27 e;

    public mt6(Context context, d27 d27Var) {
        this.e = d27Var;
        MediaController mediaController = new MediaController(context, d27Var.b);
        this.a = mediaController;
        if (d27Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new s33(this));
        }
    }
}
