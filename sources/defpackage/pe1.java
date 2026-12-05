package defpackage;

import com.google.android.gms.cast.MediaError;
public final class pe1 extends jg9 {
    @Override
    public final void b(MediaError mediaError) {
        ef4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        ef4.b("onStatusUpdated");
        to.E();
    }
}
