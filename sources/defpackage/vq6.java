package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class vq6 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final mz6 e;

    public vq6(Context context, mz6 mz6Var) {
        this.e = mz6Var;
        MediaController mediaController = new MediaController(context, mz6Var.b);
        this.a = mediaController;
        if (mz6Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new w23(this));
        }
    }
}
