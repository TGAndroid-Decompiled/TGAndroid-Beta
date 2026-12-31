package defpackage;

import com.google.android.gms.cast.MediaError;
public final class qe1 extends he9 {
    @Override
    public final void b(MediaError mediaError) {
        qe4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        qe4.b("onStatusUpdated");
        up.G();
    }
}
