package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class bq6 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final ty6 e;

    public bq6(Context context, ty6 ty6Var) {
        this.e = ty6Var;
        MediaController mediaController = new MediaController(context, ty6Var.b);
        this.a = mediaController;
        if (ty6Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new z13(this));
        }
    }
}
