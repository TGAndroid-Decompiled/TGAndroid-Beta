package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import org.telegram.tgnet.TLRPC;
public final class gqd {
    public int a;
    public int b;
    public int c;
    public TLRPC.MessageEntity d;
    public boolean e;

    public gqd(gqd gqdVar) {
        this.a = gqdVar.a;
        this.b = gqdVar.b;
        this.c = gqdVar.c;
        this.d = gqdVar.d;
        this.e = gqdVar.e;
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
            textPaint.bgColor = ord.v0(null, ord.L9, false);
        }
        int i2 = this.a;
        if ((i2 & 8192) != 0) {
            textPaint.setColor(ord.v0(null, ord.k7, false));
        } else if ((i2 & 4096) != 0) {
            textPaint.setColor(ord.v0(null, ord.xi, false));
        }
    }

    public final Typeface b() {
        boolean z = this.e;
        int i = this.a;
        if (z) {
            if ((i & 2) != 0) {
                return an.r1("fonts/mw_bolditalic.ttf");
            }
            return an.r1("fonts/mw_bold.ttf");
        } else if ((i & 4) == 0 && (i & 2048) == 0) {
            int i2 = i & 1;
            int i3 = i & 2;
            if (i2 != 0) {
                if (i3 != 0) {
                    return an.r1("fonts/rmediumitalic.ttf");
                }
                return an.o();
            } else if (i3 != 0) {
                return an.r1("fonts/ritalic.ttf");
            } else {
                return null;
            }
        } else {
            return Typeface.MONOSPACE;
        }
    }

    public final void c(gqd gqdVar) {
        TLRPC.MessageEntity messageEntity;
        this.a |= gqdVar.a;
        if (this.d == null && (messageEntity = gqdVar.d) != null) {
            this.d = messageEntity;
        }
    }
}
