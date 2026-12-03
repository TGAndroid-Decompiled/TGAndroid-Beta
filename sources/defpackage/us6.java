package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class us6 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final l17 e;

    public us6(Context context, l17 l17Var) {
        this.e = l17Var;
        MediaController mediaController = new MediaController(context, l17Var.b);
        this.a = mediaController;
        if (l17Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new n33(this));
        }
    }
}
