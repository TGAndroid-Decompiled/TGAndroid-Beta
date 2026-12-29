package defpackage;

import com.google.android.gms.cast.MediaError;
public final class ff1 extends rj9 {
    @Override
    public final void b(MediaError mediaError) {
        ug4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        ug4.b("onStatusUpdated");
        sp.E();
    }
}
