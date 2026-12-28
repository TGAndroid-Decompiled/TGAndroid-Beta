package defpackage;

import com.google.android.gms.cast.MediaError;
public final class ef1 extends zh9 {
    @Override
    public final void b(MediaError mediaError) {
        tg4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        tg4.b("onStatusUpdated");
        sp.E();
    }
}
