package defpackage;

import com.google.android.gms.cast.MediaError;
public final class ce1 extends oe9 {
    @Override
    public final void b(MediaError mediaError) {
        zd4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        zd4.b("onStatusUpdated");
        fo.E();
    }
}
