package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class u07 {
    public final MediaSession a;
    public final t07 b;
    public final d17 c;
    public final Bundle e;
    public bl8 g;
    public ArrayList h;
    public hx6 i;
    public byte j;
    public int k;
    public r07 l;
    public h27 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public u07(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        t07 t07Var = new t07(this);
        this.b = t07Var;
        this.c = new d17(a.getSessionToken(), t07Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final r07 b() {
        r07 r07Var;
        synchronized (this.d) {
            r07Var = this.l;
        }
        return r07Var;
    }

    public h27 c() {
        h27 h27Var;
        synchronized (this.d) {
            h27Var = this.m;
        }
        return h27Var;
    }

    public void d(h27 h27Var) {
        synchronized (this.d) {
            this.m = h27Var;
        }
    }
}
