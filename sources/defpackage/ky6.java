package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class ky6 {
    public final MediaSession a;
    public final jy6 b;
    public final ty6 c;
    public final Bundle e;
    public uh8 g;
    public ArrayList h;
    public tu6 i;
    public byte j;
    public int k;
    public hy6 l;
    public vz6 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public ky6(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        jy6 jy6Var = new jy6(this);
        this.b = jy6Var;
        this.c = new ty6(a.getSessionToken(), jy6Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final hy6 b() {
        hy6 hy6Var;
        synchronized (this.d) {
            hy6Var = this.l;
        }
        return hy6Var;
    }

    public vz6 c() {
        vz6 vz6Var;
        synchronized (this.d) {
            vz6Var = this.m;
        }
        return vz6Var;
    }

    public void d(vz6 vz6Var) {
        synchronized (this.d) {
            this.m = vz6Var;
        }
    }
}
