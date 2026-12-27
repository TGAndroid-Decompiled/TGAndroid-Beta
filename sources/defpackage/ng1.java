package defpackage;

import com.google.android.gms.cast.MediaError;
public final class ng1 extends er9 {
    @Override
    public final void b(MediaError mediaError) {
        mk4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        mk4.b("onStatusUpdated");
        fq.E();
    }
}
