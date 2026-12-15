package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;
public final class j9b extends FrameLayout implements qv7 {
    public final akc a;
    public final cyb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final h9b h;
    public ucc n;
    public String r;

    public j9b(Context context, boolean z, long j, int i, int i2, int i3, cyb cybVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = cybVar;
        this.h = new h9b(i2, i, j, z);
        akc akcVar = new akc(context, i2, i3, true, new i9b(this, (byte) 0), new ppa(this, (byte) 11), null, cybVar);
        this.a = akcVar;
        addView(akcVar, l3f.c(-1.0f, -1));
        akcVar.setOnScrollListener(new r8b(this, (byte) 1));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.C3;
        akc akcVar = this.a;
        if (i == i3) {
            akcVar.h3.O(true);
            if (akcVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < akcVar.getChildCount(); i4++) {
                    if (!(akcVar.getChildAt(i4) instanceof ro4)) {
                    }
                }
                return;
            }
            this.h.run();
        } else if (i == uv7.G3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                akcVar.h3.O(true);
            }
        } else if (i == uv7.e4 && this.n != null && !TextUtils.equals(this.r, c.D(this.c).y())) {
            akcVar.h3.O(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            uv7.f(i2).b(this, uv7.G3);
        } else {
            uv7.f(i2).b(this, uv7.C3);
            if (this.e) {
                uv7.f(i2).b(this, uv7.e4);
            }
        }
        this.a.h3.O(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = (this.f > 0L ? 1 : (this.f == 0L ? 0 : -1));
        int i2 = this.c;
        if (i != 0) {
            uv7.f(i2).n(this, uv7.G3);
            return;
        }
        uv7.f(i2).n(this, uv7.C3);
        if (this.e) {
            uv7.f(i2).n(this, uv7.e4);
        }
    }
}
