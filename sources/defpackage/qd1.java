package defpackage;

import com.google.android.gms.cast.MediaError;
public final class qd1 extends jd9 {
    @Override
    public final void b(MediaError mediaError) {
        ed4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        ed4.b("onStatusUpdated");
        go.E();
    }
}
