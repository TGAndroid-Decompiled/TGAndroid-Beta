package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
public final class ik1 {
    public final hc2 a;
    public final nd0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final ore k;
    public boolean l;
    public boolean m;
    public final a61 n;
    public final TLObject o;
    private Path p;

    public ik1(hc2 hc2Var, TLObject[] tLObjectArr, int i) {
        int i2;
        Drawable mutate;
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = hc2Var;
        this.o = tLObjectArr[0];
        this.n = new hk1(hc2Var, hc2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new nd0[3];
        for (int i3 = 0; i3 < 3; i3++) {
            this.c[i3] = new ImageReceiver(hc2Var);
            this.c[i3].n0(hc2Var);
            this.c[i3].o0(pm.M(54.0f));
            this.b[i3] = new nd0((wue) null);
            if (i3 < tLObjectArr.length && (tLObject = tLObjectArr[i3]) != null) {
                this.b[i3].q(tLObject);
                this.c[i3].S(tLObjectArr[i3], this.b[i3], null);
            } else {
                Paint paint = new Paint(1);
                int[] iArr = {ave.s(ave.u0(ave.la, hc2Var.Dc), ave.q1(0.5f, ave.u0(ave.s6, hc2Var.Dc)))};
                paint.setColor(iArr[0]);
                this.c[i3].e0(new sd(hc2Var, iArr, paint));
            }
        }
        if (hc2Var.R0) {
            a();
        }
        this.d.setTextSize(pm.M(11.0f));
        boolean p = zhf.h(hc2Var.g6).p();
        if (p) {
            i2 = 2131747931;
        } else {
            i2 = 2131743267;
        }
        this.e = rf6.M0(i2, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        if (p) {
            mutate = null;
        } else {
            mutate = hc2Var.getContext().getResources().getDrawable(2131231990).mutate();
        }
        this.h = mutate;
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new ore(loa.k(i, "+"), 9.33f, pm.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof iqb) {
            int i2 = ((iqb) tLObject).participants_count;
            if (i2 > 1) {
                return rf6.S(null, i2);
            }
        } else if ((tLObject instanceof s8d) && (i = ((s8d) tLObject).bot_active_users) > 1) {
            return rf6.S(null, i);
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

    public ik1(hc2 hc2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = hc2Var;
        this.o = tLObject;
        this.n = new hk1(hc2Var, hc2Var, (byte) 1);
        this.c = r2;
        ImageReceiver imageReceiver = new ImageReceiver(hc2Var);
        ImageReceiver[] imageReceiverArr = {imageReceiver};
        imageReceiver.n0(hc2Var);
        imageReceiverArr[0].o0(pm.M(54.0f));
        if (hc2Var.R0) {
            a();
        }
        this.b = r1;
        nd0 nd0Var = new nd0((wue) null);
        nd0[] nd0VarArr = {nd0Var};
        nd0Var.q(tLObject);
        imageReceiverArr[0].S(tLObject, nd0VarArr[0], null);
        textPaint.setTextSize(pm.M(11.0f));
        if (tLObject instanceof iqb) {
            charSequence = ((iqb) tLObject).title;
        } else if (tLObject instanceof s8d) {
            charSequence = iif.r((s8d) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = wx3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = hc2Var.getContext().getResources().getDrawable(2131231984).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new ore(b(tLObject), 9.33f, pm.o());
        }
    }
}
