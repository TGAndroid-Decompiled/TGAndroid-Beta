package defpackage;

import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
public final class sh2 extends cc9 {
    public final dc9 a;
    public final oca b;
    public final od1 c;
    public yh2 d;
    public int e;
    public int f;
    public int g;
    public int h;

    public sh2(od1 od1Var, oca ocaVar, dc9 dc9Var) {
        this.c = od1Var;
        this.b = ocaVar;
        this.a = dc9Var;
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
        xh2 xh2Var;
        this.e = -1;
        if (this.d == null) {
            this.d = null;
            return;
        }
        String h = vh2.h();
        if (this.g < this.d.a.size()) {
            xh2Var = this.d.h(this.g);
        } else {
            xh2Var = vh2.l;
        }
        ou6 ou6Var = new ou6(new MediaInfo(vh2.i(h, xh2Var.d).concat("?index=" + this.g + "&attempt=" + this.h), 1, xh2Var.a, xh2Var.b, -1L, null, null, null, null, null, null, null, -1L, null, null, null, null), null, Boolean.TRUE, -1L, 1.0d, null, null, null, null, null, null, 0L);
        vye.e("Must be called from the main thread.");
        dc9 dc9Var = this.a;
        if (!dc9Var.w()) {
            dc9.t();
        } else {
            dc9.x(new ehd(dc9Var, ou6Var, (byte) 1));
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
