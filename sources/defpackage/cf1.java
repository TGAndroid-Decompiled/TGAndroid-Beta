package defpackage;

import com.google.android.gms.cast.MediaError;
public final class cf1 extends ti9 {
    @Override
    public final void b(MediaError mediaError) {
        bg4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        bg4.b("onStatusUpdated");
        gp.E();
    }
}
