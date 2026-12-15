package defpackage;

import com.google.android.gms.cast.MediaError;
public final class cf1 extends qi9 {
    @Override
    public final void b(MediaError mediaError) {
        zf4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        zf4.b("onStatusUpdated");
        gp.E();
    }
}
