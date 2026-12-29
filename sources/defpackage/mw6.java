package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class mw6 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final b57 e;

    public mw6(Context context, b57 b57Var) {
        this.e = b57Var;
        MediaController mediaController = new MediaController(context, b57Var.b);
        this.a = mediaController;
        if (b57Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new m33(this));
        }
    }
}
