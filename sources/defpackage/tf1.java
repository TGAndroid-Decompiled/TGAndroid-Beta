package defpackage;

import com.google.android.gms.cast.MediaError;
public final class tf1 extends sp9 {
    @Override
    public final void b(MediaError mediaError) {
        pj4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        pj4.b("onStatusUpdated");
        hp.E();
    }
}
