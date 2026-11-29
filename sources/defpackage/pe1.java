package defpackage;

import com.google.android.gms.cast.MediaError;
public final class pe1 extends mc9 {
    @Override
    public final void b(MediaError mediaError) {
        fd4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        fd4.b("onStatusUpdated");
        gp.E();
    }
}
