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
    public final ec2 a;
    public final rb0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final enb k;
    public boolean l;
    public boolean m;
    public final w41 n;
    public final TLObject o;
    private Path p;

    public nj1(ec2 ec2Var, TLObject[] tLObjectArr, int i) {
        int i2;
        Drawable mutate;
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = ec2Var;
        this.o = tLObjectArr[0];
        this.n = new mj1(ec2Var, ec2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new rb0[3];
        for (int i3 = 0; i3 < 3; i3++) {
            this.c[i3] = new ImageReceiver(ec2Var);
            this.c[i3].p0(ec2Var);
            this.c[i3].q0(gl.M(54.0f));
            this.b[i3] = new rb0((kqb) null);
            if (i3 < tLObjectArr.length && (tLObject = tLObjectArr[i3]) != null) {
                this.b[i3].o(tLObject);
                this.c[i3].U(tLObjectArr[i3], this.b[i3], null);
            } else {
                Paint paint = new Paint(1);
                int[] iArr = {pqb.v(pqb.v0(pqb.ra, ec2Var.dc), pqb.p1(0.5f, pqb.v0(pqb.y6, ec2Var.dc)))};
                paint.setColor(iArr[0]);
                this.c[i3].g0(new gc(ec2Var, iArr, paint));
            }
        }
        if (ec2Var.O0) {
            a();
        }
        this.d.setTextSize(gl.M(11.0f));
        boolean p = pdc.h(ec2Var.a6).p();
        if (p) {
            i2 = 2131748076;
        } else {
            i2 = 2131743501;
        }
        this.e = sc6.M0(i2, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        if (p) {
            mutate = null;
        } else {
            mutate = ec2Var.getContext().getResources().getDrawable(2131231983).mutate();
        }
        this.h = mutate;
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new enb(ck9.k(i, "+"), 9.33f, gl.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof TLRPC.Chat) {
            int i2 = ((TLRPC.Chat) tLObject).participants_count;
            if (i2 > 1) {
                return sc6.S(null, i2);
            }
        } else if ((tLObject instanceof TLRPC.User) && (i = ((TLRPC.User) tLObject).bot_active_users) > 1) {
            return sc6.S(null, i);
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

    public nj1(ec2 ec2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = ec2Var;
        this.o = tLObject;
        this.n = new mj1(ec2Var, ec2Var, (byte) 1);
        this.c = r2;
        ImageReceiver imageReceiver = new ImageReceiver(ec2Var);
        ImageReceiver[] imageReceiverArr = {imageReceiver};
        imageReceiver.p0(ec2Var);
        imageReceiverArr[0].q0(gl.M(54.0f));
        if (ec2Var.O0) {
            a();
        }
        this.b = r1;
        rb0 rb0Var = new rb0((kqb) null);
        rb0[] rb0VarArr = {rb0Var};
        rb0Var.o(tLObject);
        imageReceiverArr[0].U(tLObject, rb0VarArr[0], null);
        textPaint.setTextSize(gl.M(11.0f));
        if (tLObject instanceof TLRPC.Chat) {
            charSequence = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.User) {
            charSequence = cec.r((TLRPC.User) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = yv3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = ec2Var.getContext().getResources().getDrawable(2131231977).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new enb(b(tLObject), 9.33f, gl.o());
        }
    }
}
