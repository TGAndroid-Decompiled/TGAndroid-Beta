package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class ia7 {
    public final MediaSession a;
    public final ha7 b;
    public final ra7 c;
    public final Bundle e;
    public nw8 g;
    public ArrayList h;
    public u67 i;
    public byte j;
    public int k;
    public fa7 l;
    public tb7 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public ia7(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        ha7 ha7Var = new ha7(this);
        this.b = ha7Var;
        this.c = new ra7(a.getSessionToken(), ha7Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final fa7 b() {
        fa7 fa7Var;
        synchronized (this.d) {
            fa7Var = this.l;
        }
        return fa7Var;
    }

    public tb7 c() {
        tb7 tb7Var;
        synchronized (this.d) {
            tb7Var = this.m;
        }
        return tb7Var;
    }

    public void d(tb7 tb7Var) {
        synchronized (this.d) {
            this.m = tb7Var;
        }
    }
}
