package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class fu6 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final v27 e;

    public fu6(Context context, v27 v27Var) {
        this.e = v27Var;
        MediaController mediaController = new MediaController(context, v27Var.b);
        this.a = mediaController;
        if (v27Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new w33(this));
        }
    }
}
