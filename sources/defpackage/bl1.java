package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
public final class bl1 {
    public final pd2 a;
    public final sd0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final mie k;
    public boolean l;
    public boolean m;
    public final m61 n;
    public final TLObject o;
    private Path p;

    public bl1(pd2 pd2Var, TLObject[] tLObjectArr, int i) {
        int i2;
        Drawable mutate;
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = pd2Var;
        this.o = tLObjectArr[0];
        this.n = new al1(pd2Var, pd2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new sd0[3];
        for (int i3 = 0; i3 < 3; i3++) {
            this.c[i3] = new ImageReceiver(pd2Var);
            this.c[i3].n0(pd2Var);
            this.c[i3].o0(nm.M(54.0f));
            this.b[i3] = new sd0((ule) null);
            if (i3 < tLObjectArr.length && (tLObject = tLObjectArr[i3]) != null) {
                this.b[i3].q(tLObject);
                this.c[i3].S(tLObjectArr[i3], this.b[i3], null);
            } else {
                Paint paint = new Paint(1);
                int[] iArr = {yle.s(yle.u0(yle.la, pd2Var.Dc), yle.q1(0.5f, yle.u0(yle.s6, pd2Var.Dc)))};
                paint.setColor(iArr[0]);
                this.c[i3].e0(new qd(pd2Var, iArr, paint));
            }
        }
        if (pd2Var.R0) {
            a();
        }
        this.d.setTextSize(nm.M(11.0f));
        boolean p = t9f.h(pd2Var.g6).p();
        if (p) {
            i2 = 2131747931;
        } else {
            i2 = 2131743269;
        }
        this.e = fj6.M0(i2, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        if (p) {
            mutate = null;
        } else {
            mutate = pd2Var.getContext().getResources().getDrawable(2131231990).mutate();
        }
        this.h = mutate;
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new mie(mob.j(i, "+"), 9.33f, nm.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof bxb) {
            int i2 = ((bxb) tLObject).participants_count;
            if (i2 > 1) {
                return fj6.S(null, i2);
            }
        } else if ((tLObject instanceof k2d) && (i = ((k2d) tLObject).bot_active_users) > 1) {
            return fj6.S(null, i);
        }
        return null;
    }

    public final void a() {
        int i = 0;
        while (true) {
            ImageReceiver[] imageReceiverArr = this.c;
            if (i < imageReceiverArr.length) {
                imageReceiverArr[i].H();
                i++;
            } else {
                return;
            }
        }
    }

    public bl1(pd2 pd2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = pd2Var;
        this.o = tLObject;
        this.n = new al1(pd2Var, pd2Var, (byte) 1);
        this.c = r2;
        ImageReceiver imageReceiver = new ImageReceiver(pd2Var);
        ImageReceiver[] imageReceiverArr = {imageReceiver};
        imageReceiver.n0(pd2Var);
        imageReceiverArr[0].o0(nm.M(54.0f));
        if (pd2Var.R0) {
            a();
        }
        this.b = r1;
        sd0 sd0Var = new sd0((ule) null);
        sd0[] sd0VarArr = {sd0Var};
        sd0Var.q(tLObject);
        imageReceiverArr[0].S(tLObject, sd0VarArr[0], null);
        textPaint.setTextSize(nm.M(11.0f));
        if (tLObject instanceof bxb) {
            charSequence = ((bxb) tLObject).title;
        } else if (tLObject instanceof k2d) {
            charSequence = faf.r((k2d) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = oz3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = pd2Var.getContext().getResources().getDrawable(2131231984).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new mie(b(tLObject), 9.33f, nm.o());
        }
    }
}
