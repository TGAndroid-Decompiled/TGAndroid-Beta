package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class e97 {
    public final MediaSession a;
    public final d97 b;
    public final n97 c;
    public final Bundle e;
    public fv8 g;
    public ArrayList h;
    public p57 i;
    public byte j;
    public int k;
    public b97 l;
    public oa7 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public e97(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        d97 d97Var = new d97(this);
        this.b = d97Var;
        this.c = new n97(a.getSessionToken(), d97Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final b97 b() {
        b97 b97Var;
        synchronized (this.d) {
            b97Var = this.l;
        }
        return b97Var;
    }

    public oa7 c() {
        oa7 oa7Var;
        synchronized (this.d) {
            oa7Var = this.m;
        }
        return oa7Var;
    }

    public void d(oa7 oa7Var) {
        synchronized (this.d) {
            this.m = oa7Var;
        }
    }
}
