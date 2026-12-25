package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import org.telegram.tgnet.TLRPC;
public final class v5c {
    public int a;
    public int b;
    public int c;
    public TLRPC.MessageEntity d;
    public boolean e;

    public v5c(v5c v5cVar) {
        this.a = v5cVar.a;
        this.b = v5cVar.b;
        this.c = v5cVar.c;
        this.d = v5cVar.d;
        this.e = v5cVar.e;
    }

    public final void a(TextPaint textPaint) {
        Typeface b = b();
        if (b != null) {
            textPaint.setTypeface(b);
        }
        if ((this.a & 16) != 0) {
            textPaint.setFlags(textPaint.getFlags() | 8);
        } else {
            textPaint.setFlags(textPaint.getFlags() & (-9));
        }
        int i = this.a;
        if ((i & 8) == 0 && (i & 8192) == 0) {
            textPaint.setFlags(textPaint.getFlags() & (-17));
        } else {
            textPaint.setFlags(textPaint.getFlags() | 16);
        }
        if ((this.a & 512) != 0) {
            textPaint.bgColor = d7c.v0(null, d7c.L9, false);
        }
        int i2 = this.a;
        if ((i2 & 8192) != 0) {
            textPaint.setColor(d7c.v0(null, d7c.k7, false));
        } else if ((i2 & 4096) != 0) {
            textPaint.setColor(d7c.v0(null, d7c.xi, false));
        }
    }

    public final Typeface b() {
        boolean z = this.e;
        int i = this.a;
        if (z) {
            if ((i & 2) != 0) {
                return cn.r1("fonts/mw_bolditalic.ttf");
            }
            return cn.r1("fonts/mw_bold.ttf");
        } else if ((i & 4) == 0 && (i & 2048) == 0) {
            int i2 = i & 1;
            int i3 = i & 2;
            if (i2 != 0) {
                if (i3 != 0) {
                    return cn.r1("fonts/rmediumitalic.ttf");
                }
                return cn.o();
            } else if (i3 != 0) {
                return cn.r1("fonts/ritalic.ttf");
            } else {
                return null;
            }
        } else {
            return Typeface.MONOSPACE;
        }
    }

    public final void c(v5c v5cVar) {
        TLRPC.MessageEntity messageEntity;
        this.a |= v5cVar.a;
        if (this.d == null && (messageEntity = v5cVar.d) != null) {
            this.d = messageEntity;
        }
    }
}
