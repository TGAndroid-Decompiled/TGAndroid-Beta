package defpackage;

import com.google.android.gms.cast.MediaError;
public final class cf1 extends ui9 {
    @Override
    public final void b(MediaError mediaError) {
        cg4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        cg4.b("onStatusUpdated");
        gp.E();
    }
}
