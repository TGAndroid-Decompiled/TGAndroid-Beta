package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import java.util.ArrayList;
import java.util.HashMap;
public class k27 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final za7 e;

    public k27(Context context, za7 za7Var) {
        this.e = za7Var;
        MediaController mediaController = new MediaController(context, za7Var.b);
        this.a = mediaController;
        if (za7Var.a() == null) {
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new q63(this));
        }
    }
}
