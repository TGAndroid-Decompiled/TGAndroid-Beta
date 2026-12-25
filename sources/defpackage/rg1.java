package defpackage;

import com.google.android.gms.cast.MediaError;
public final class rg1 extends kq9 {
    @Override
    public final void b(MediaError mediaError) {
        rk4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        rk4.b("onStatusUpdated");
        hq.E();
    }
}
