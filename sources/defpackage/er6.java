package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class er6 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final uz6 e;

    public er6(Context context, uz6 uz6Var) {
        this.e = uz6Var;
        MediaController mediaController = new MediaController(context, uz6Var.b);
        this.a = mediaController;
        if (uz6Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new a23(this));
        }
    }
}
