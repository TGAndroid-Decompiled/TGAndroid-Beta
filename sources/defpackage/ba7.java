package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class ba7 {
    public final MediaSession a;
    public final aa7 b;
    public final ka7 c;
    public final Bundle e;
    public sv8 g;
    public ArrayList h;
    public m67 i;
    public byte j;
    public int k;
    public y97 l;
    public mb7 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public ba7(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        aa7 aa7Var = new aa7(this);
        this.b = aa7Var;
        this.c = new ka7(a.getSessionToken(), aa7Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final y97 b() {
        y97 y97Var;
        synchronized (this.d) {
            y97Var = this.l;
        }
        return y97Var;
    }

    public mb7 c() {
        mb7 mb7Var;
        synchronized (this.d) {
            mb7Var = this.m;
        }
        return mb7Var;
    }

    public void d(mb7 mb7Var) {
        synchronized (this.d) {
            this.m = mb7Var;
        }
    }
}
