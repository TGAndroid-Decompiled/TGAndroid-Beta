package defpackage;

import com.google.android.gms.cast.MediaError;
public final class oe1 extends df9 {
    @Override
    public final void b(MediaError mediaError) {
        ue4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        ue4.b("onStatusUpdated");
        so.E();
    }
}
