package defpackage;

import com.google.android.gms.cast.MediaError;
public final class qd1 extends cc9 {
    @Override
    public final void b(MediaError mediaError) {
        yc4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        yc4.b("onStatusUpdated");
        fo.E();
    }
}
