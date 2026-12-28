package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
public final class al1 {
    public final od2 a;
    public final sd0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final qfe k;
    public boolean l;
    public boolean m;
    public final l61 n;
    public final TLObject o;
    private Path p;

    public al1(od2 od2Var, TLObject[] tLObjectArr, int i) {
        int i2;
        Drawable mutate;
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = od2Var;
        this.o = tLObjectArr[0];
        this.n = new zk1(od2Var, od2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new sd0[3];
        for (int i3 = 0; i3 < 3; i3++) {
            this.c[i3] = new ImageReceiver(od2Var);
            this.c[i3].n0(od2Var);
            this.c[i3].o0(nm.M(54.0f));
            this.b[i3] = new sd0((wie) null);
            if (i3 < tLObjectArr.length && (tLObject = tLObjectArr[i3]) != null) {
                this.b[i3].q(tLObject);
                this.c[i3].S(tLObjectArr[i3], this.b[i3], null);
            } else {
                Paint paint = new Paint(1);
                int[] iArr = {aje.s(aje.u0(aje.la, od2Var.pc), aje.q1(0.5f, aje.u0(aje.s6, od2Var.pc)))};
                paint.setColor(iArr[0]);
                this.c[i3].e0(new qd(od2Var, iArr, paint));
            }
        }
        if (od2Var.R0) {
            a();
        }
        this.d.setTextSize(nm.M(11.0f));
        boolean p = b6f.h(od2Var.g6).p();
        if (p) {
            i2 = 2131747964;
        } else {
            i2 = 2131743303;
        }
        this.e = ki6.M0(i2, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        if (p) {
            mutate = null;
        } else {
            mutate = od2Var.getContext().getResources().getDrawable(2131231990).mutate();
        }
        this.h = mutate;
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new qfe(emb.j(i, "+"), 9.33f, nm.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof tub) {
            int i2 = ((tub) tLObject).participants_count;
            if (i2 > 1) {
                return ki6.S(null, i2);
            }
        } else if ((tLObject instanceof qzc) && (i = ((qzc) tLObject).bot_active_users) > 1) {
            return ki6.S(null, i);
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

    public al1(od2 od2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = od2Var;
        this.o = tLObject;
        this.n = new zk1(od2Var, od2Var, (byte) 1);
        this.c = r2;
        ImageReceiver imageReceiver = new ImageReceiver(od2Var);
        ImageReceiver[] imageReceiverArr = {imageReceiver};
        imageReceiver.n0(od2Var);
        imageReceiverArr[0].o0(nm.M(54.0f));
        if (od2Var.R0) {
            a();
        }
        this.b = r1;
        sd0 sd0Var = new sd0((wie) null);
        sd0[] sd0VarArr = {sd0Var};
        sd0Var.q(tLObject);
        imageReceiverArr[0].S(tLObject, sd0VarArr[0], null);
        textPaint.setTextSize(nm.M(11.0f));
        if (tLObject instanceof tub) {
            charSequence = ((tub) tLObject).title;
        } else if (tLObject instanceof qzc) {
            charSequence = n6f.r((qzc) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = nz3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = od2Var.getContext().getResources().getDrawable(2131231984).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new qfe(b(tLObject), 9.33f, nm.o());
        }
    }
}
