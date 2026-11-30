package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nj1 {
    public final fc2 a;
    public final rb0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final mob k;
    public boolean l;
    public boolean m;
    public final w41 n;
    public final TLObject o;
    private Path p;

    public nj1(fc2 fc2Var, TLObject[] tLObjectArr, int i) {
        int i2;
        Drawable mutate;
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = fc2Var;
        this.o = tLObjectArr[0];
        this.n = new mj1(fc2Var, fc2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new rb0[3];
        for (int i3 = 0; i3 < 3; i3++) {
            this.c[i3] = new ImageReceiver(fc2Var);
            this.c[i3].p0(fc2Var);
            this.c[i3].q0(hl.M(54.0f));
            this.b[i3] = new rb0((trb) null);
            if (i3 < tLObjectArr.length && (tLObject = tLObjectArr[i3]) != null) {
                this.b[i3].o(tLObject);
                this.c[i3].U(tLObjectArr[i3], this.b[i3], null);
            } else {
                Paint paint = new Paint(1);
                int[] iArr = {xrb.v(xrb.v0(xrb.ra, fc2Var.dc), xrb.p1(0.5f, xrb.v0(xrb.y6, fc2Var.dc)))};
                paint.setColor(iArr[0]);
                this.c[i3].g0(new hc(fc2Var, iArr, paint));
            }
        }
        if (fc2Var.O0) {
            a();
        }
        this.d.setTextSize(hl.M(11.0f));
        boolean p = wec.h(fc2Var.a6).p();
        if (p) {
            i2 = 2131748076;
        } else {
            i2 = 2131743501;
        }
        this.e = xd6.M0(i2, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        if (p) {
            mutate = null;
        } else {
            mutate = fc2Var.getContext().getResources().getDrawable(2131231983).mutate();
        }
        this.h = mutate;
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new mob(jl9.j(i, "+"), 9.33f, hl.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof TLRPC.Chat) {
            int i2 = ((TLRPC.Chat) tLObject).participants_count;
            if (i2 > 1) {
                return xd6.S(null, i2);
            }
        } else if ((tLObject instanceof TLRPC.User) && (i = ((TLRPC.User) tLObject).bot_active_users) > 1) {
            return xd6.S(null, i);
        }
        return null;
    }

    public final void a() {
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.c;
            if (i < imageReceiverArr.length) {
                imageReceiverArr[i].I();
                i++;
            } else {
                return;
            }
        }
    }

    public nj1(fc2 fc2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = fc2Var;
        this.o = tLObject;
        this.n = new mj1(fc2Var, fc2Var, (byte) 1);
        this.c = r2;
        ImageReceiver imageReceiver = new ImageReceiver(fc2Var);
        ImageReceiver[] imageReceiverArr = {imageReceiver};
        imageReceiver.p0(fc2Var);
        imageReceiverArr[0].q0(hl.M(54.0f));
        if (fc2Var.O0) {
            a();
        }
        this.b = r1;
        rb0 rb0Var = new rb0((trb) null);
        rb0[] rb0VarArr = {rb0Var};
        rb0Var.o(tLObject);
        imageReceiverArr[0].U(tLObject, rb0VarArr[0], null);
        textPaint.setTextSize(hl.M(11.0f));
        if (tLObject instanceof TLRPC.Chat) {
            charSequence = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.User) {
            charSequence = jfc.r((TLRPC.User) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = bw3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = fc2Var.getContext().getResources().getDrawable(2131231977).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new mob(b(tLObject), 9.33f, hl.o());
        }
    }
}
