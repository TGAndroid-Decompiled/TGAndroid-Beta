package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class hw6 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final z47 e;

    public hw6(Context context, z47 z47Var) {
        this.e = z47Var;
        MediaController mediaController = new MediaController(context, z47Var.b);
        this.a = mediaController;
        if (z47Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new f43(this));
        }
    }
}
