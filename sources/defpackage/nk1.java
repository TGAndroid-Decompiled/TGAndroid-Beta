package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nk1 {
    public final md2 a;
    public final pc0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final nqb k;
    public boolean l;
    public boolean m;
    public final u51 n;
    public final TLObject o;
    private Path p;

    public nk1(md2 md2Var, TLObject[] tLObjectArr, int i) {
        int i2;
        Drawable mutate;
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = md2Var;
        this.o = tLObjectArr[0];
        this.n = new mk1(md2Var, md2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new pc0[3];
        for (int i3 = 0; i3 < 3; i3++) {
            this.c[i3] = new ImageReceiver(md2Var);
            this.c[i3].p0(md2Var);
            this.c[i3].q0(pl.M(54.0f));
            this.b[i3] = new pc0((stb) null);
            if (i3 < tLObjectArr.length && (tLObject = tLObjectArr[i3]) != null) {
                this.b[i3].o(tLObject);
                this.c[i3].U(tLObjectArr[i3], this.b[i3], null);
            } else {
                Paint paint = new Paint(1);
                int[] iArr = {wtb.v(wtb.v0(wtb.ra, md2Var.gc), wtb.p1(0.5f, wtb.v0(wtb.y6, md2Var.gc)))};
                paint.setColor(iArr[0]);
                this.c[i3].g0(new pc(md2Var, iArr, paint));
            }
        }
        if (md2Var.O0) {
            a();
        }
        this.d.setTextSize(pl.M(11.0f));
        boolean p = ygc.h(md2Var.d6).p();
        if (p) {
            i2 = 2131748073;
        } else {
            i2 = 2131743493;
        }
        this.e = qf6.M0(i2, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        if (p) {
            mutate = null;
        } else {
            mutate = md2Var.getContext().getResources().getDrawable(2131231983).mutate();
        }
        this.h = mutate;
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new nqb(ep9.j(i, "+"), 9.33f, pl.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof TLRPC.Chat) {
            int i2 = ((TLRPC.Chat) tLObject).participants_count;
            if (i2 > 1) {
                return qf6.S(null, i2);
            }
        } else if ((tLObject instanceof TLRPC.User) && (i = ((TLRPC.User) tLObject).bot_active_users) > 1) {
            return qf6.S(null, i);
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

    public nk1(md2 md2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = md2Var;
        this.o = tLObject;
        this.n = new mk1(md2Var, md2Var, (byte) 1);
        this.c = r2;
        ImageReceiver imageReceiver = new ImageReceiver(md2Var);
        ImageReceiver[] imageReceiverArr = {imageReceiver};
        imageReceiver.p0(md2Var);
        imageReceiverArr[0].q0(pl.M(54.0f));
        if (md2Var.O0) {
            a();
        }
        this.b = r1;
        pc0 pc0Var = new pc0((stb) null);
        pc0[] pc0VarArr = {pc0Var};
        pc0Var.o(tLObject);
        imageReceiverArr[0].U(tLObject, pc0VarArr[0], null);
        textPaint.setTextSize(pl.M(11.0f));
        if (tLObject instanceof TLRPC.Chat) {
            charSequence = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.User) {
            charSequence = mhc.r((TLRPC.User) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = tx3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = md2Var.getContext().getResources().getDrawable(2131231977).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new nqb(b(tLObject), 9.33f, pl.o());
        }
    }
}
