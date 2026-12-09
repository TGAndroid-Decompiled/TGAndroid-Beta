package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class ru6 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final h37 e;

    public ru6(Context context, h37 h37Var) {
        this.e = h37Var;
        MediaController mediaController = new MediaController(context, h37Var.b);
        this.a = mediaController;
        if (h37Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new y33(this));
        }
    }
}
