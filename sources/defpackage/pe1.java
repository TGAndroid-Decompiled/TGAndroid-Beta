package defpackage;

import com.google.android.gms.cast.MediaError;
public final class pe1 extends ef9 {
    @Override
    public final void b(MediaError mediaError) {
        ve4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        ve4.b("onStatusUpdated");
        to.E();
    }
}
