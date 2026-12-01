package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class bs6 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final s07 e;

    public bs6(Context context, s07 s07Var) {
        this.e = s07Var;
        MediaController mediaController = new MediaController(context, s07Var.b);
        this.a = mediaController;
        if (s07Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new u23(this));
        }
    }
}
