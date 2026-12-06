package defpackage;

import com.google.android.gms.cast.MediaError;
public final class ue1 extends ug9 {
    @Override
    public final void b(MediaError mediaError) {
        if4.d("Chromecast Media Error: " + mediaError);
    }

    @Override
    public final void g() {
        if4.b("onStatusUpdated");
        yo.E();
    }
}
