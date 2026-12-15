package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class n37 {
    public final MediaSession a;
    public final m37 b;
    public final w37 c;
    public final Bundle e;
    public po8 g;
    public ArrayList h;
    public xz6 i;
    public byte j;
    public int k;
    public k37 l;
    public y47 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public n37(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        m37 m37Var = new m37(this);
        this.b = m37Var;
        this.c = new w37(a.getSessionToken(), m37Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final k37 b() {
        k37 k37Var;
        synchronized (this.d) {
            k37Var = this.l;
        }
        return k37Var;
    }

    public y47 c() {
        y47 y47Var;
        synchronized (this.d) {
            y47Var = this.m;
        }
        return y47Var;
    }

    public void d(y47 y47Var) {
        synchronized (this.d) {
            this.m = y47Var;
        }
    }
}
