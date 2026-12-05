package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class gt6 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final x17 e;

    public gt6(Context context, x17 x17Var) {
        this.e = x17Var;
        MediaController mediaController = new MediaController(context, x17Var.b);
        this.a = mediaController;
        if (x17Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new n33(this));
        }
    }
}
