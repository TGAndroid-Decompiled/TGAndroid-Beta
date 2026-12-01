package defpackage;

import com.google.android.gms.cast.MediaError;
public final class ce1 extends ne9 {
    @Override
    public final void b(MediaError mediaError) {
        ae4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        ae4.b("onStatusUpdated");
        fo.E();
    }
}
