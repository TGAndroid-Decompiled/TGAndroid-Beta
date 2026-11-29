package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
public final class ri2 extends mc9 {
    public final nc9 a;
    public final uca b;
    public final ne1 c;
    public xi2 d;
    public int e;
    public int f;
    public int g;
    public int h;

    public ri2(ne1 ne1Var, uca ucaVar, nc9 nc9Var) {
        this.c = ne1Var;
        this.b = ucaVar;
        this.a = nc9Var;
    }

    @Override
    public final void a() {
        Log.d("CAST_CLIENT", "onAdBreakStatusUpdated " + this.c.a());
    }

    @Override
    public final void b(MediaError mediaError) {
        int i;
        StringBuilder sb = new StringBuilder("onMediaError ");
        sb.append(this.c.a());
        sb.append(" ");
        Integer num = mediaError.c;
        sb.append(num);
        sb.append(" ");
        sb.append(mediaError.b);
        Log.d("CAST_CLIENT", sb.toString());
        if (num != null) {
            i = num.intValue();
        } else {
            i = -1;
        }
        this.e = i;
    }

    @Override
    public final void c() {
        Log.d("CAST_CLIENT", "onMetadataUpdated " + this.c.a());
    }

    @Override
    public final void d() {
        Log.d("CAST_CLIENT", "onPreloadStatusUpdated " + this.c.a());
    }

    @Override
    public final void e() {
        Log.d("CAST_CLIENT", "onQueueStatusUpdated " + this.c.a());
    }

    @Override
    public final void f() {
        Log.d("CAST_CLIENT", "onSendingRemoteMediaRequest " + this.c.a());
    }

    @Override
    public final void g() {
        Log.d("CAST_CLIENT", "onStatusUpdated " + this.c.a());
        int b = this.a.b();
        if (b != this.f) {
            Log.d("CAST_CLIENT", "idleReason " + b);
            this.f = b;
            if (b == 2) {
                this.b.b(true);
            } else if (b == 4) {
                int i = this.e;
                if (i == 104) {
                    q(true);
                } else if (i == 102) {
                    q(false);
                }
            }
        }
    }

    public final void p() {
        wi2 wi2Var;
        this.e = -1;
        if (this.d == null) {
            this.d = null;
            return;
        }
        String h = ui2.h();
        if (this.g < this.d.a.size()) {
            wi2Var = this.d.c(this.g);
        } else {
            wi2Var = ui2.l;
        }
        iv6 iv6Var = new iv6(new MediaInfo(ui2.i(h, wi2Var.d).concat("?index=" + this.g + "&attempt=" + this.h), 1, wi2Var.a, wi2Var.b, -1L, null, null, null, null, null, null, null, -1L, null, null, null, null), null, Boolean.TRUE, -1L, 1.0d, null, null, null, null, null, null, 0L);
        hze.e("Must be called from the main thread.");
        nc9 nc9Var = this.a;
        if (!nc9Var.w()) {
            nc9.t();
        } else {
            nc9.x(new qhd(nc9Var, iv6Var, (byte) 1));
        }
    }

    public final void q(boolean z) {
        if (z) {
            this.g++;
        } else {
            int i = this.h + 1;
            this.h = i;
            if (i > 3) {
                this.h = 0;
                this.g++;
            }
        }
        Log.e("CAST_CLIENT", "next attempt " + this.e + " " + this.g + " " + this.h);
        p();
    }
}
