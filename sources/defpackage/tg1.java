package defpackage;

import com.google.android.gms.cast.MediaError;
public final class tg1 extends kr9 {
    @Override
    public final void b(MediaError mediaError) {
        tk4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        tk4.b("onStatusUpdated");
        hq.E();
    }
}
