package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class m27 {
    public final MediaSession a;
    public final l27 b;
    public final v27 c;
    public final Bundle e;
    public jn8 g;
    public ArrayList h;
    public wy6 i;
    public byte j;
    public int k;
    public j27 l;
    public x37 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public m27(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        l27 l27Var = new l27(this);
        this.b = l27Var;
        this.c = new v27(a.getSessionToken(), l27Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final j27 b() {
        j27 j27Var;
        synchronized (this.d) {
            j27Var = this.l;
        }
        return j27Var;
    }

    public x37 c() {
        x37 x37Var;
        synchronized (this.d) {
            x37Var = this.m;
        }
        return x37Var;
    }

    public void d(x37 x37Var) {
        synchronized (this.d) {
            this.m = x37Var;
        }
    }
}
