package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tl1 {
    public final bf2 a;
    public final ld0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final y2c k;
    public boolean l;
    public boolean m;
    public final v61 n;
    public final TLObject o;
    private Path p;

    public tl1(bf2 bf2Var, TLObject[] tLObjectArr, int i) {
        int i2;
        Drawable mutate;
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = bf2Var;
        this.o = tLObjectArr[0];
        this.n = new sl1(bf2Var, bf2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new ld0[3];
        for (int i3 = 0; i3 < 3; i3++) {
            this.c[i3] = new ImageReceiver(bf2Var);
            this.c[i3].o0(bf2Var);
            this.c[i3].p0(cm.M(54.0f));
            this.b[i3] = new ld0((f6c) null);
            if (i3 < tLObjectArr.length && (tLObject = tLObjectArr[i3]) != null) {
                this.b[i3].o(tLObject);
                this.c[i3].T(tLObjectArr[i3], this.b[i3], null);
            } else {
                Paint paint = new Paint(1);
                int[] iArr = {j6c.s(j6c.u0(j6c.la, bf2Var.pc), j6c.p1(0.5f, j6c.u0(j6c.s6, bf2Var.pc)))};
                paint.setColor(iArr[0]);
                this.c[i3].f0(new sc(bf2Var, iArr, paint));
            }
        }
        if (bf2Var.R0) {
            a();
        }
        this.d.setTextSize(cm.M(11.0f));
        boolean p = ztc.h(bf2Var.g6).p();
        if (p) {
            i2 = 2131748005;
        } else {
            i2 = 2131743376;
        }
        this.e = on6.M0(i2, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        if (p) {
            mutate = null;
        } else {
            mutate = bf2Var.getContext().getResources().getDrawable(2131231989).mutate();
        }
        this.h = mutate;
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new y2c(le9.l(i, "+"), 9.33f, cm.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof TLRPC.Chat) {
            int i2 = ((TLRPC.Chat) tLObject).participants_count;
            if (i2 > 1) {
                return on6.S(null, i2);
            }
        } else if ((tLObject instanceof TLRPC.User) && (i = ((TLRPC.User) tLObject).bot_active_users) > 1) {
            return on6.S(null, i);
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

    public tl1(bf2 bf2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = bf2Var;
        this.o = tLObject;
        this.n = new sl1(bf2Var, bf2Var, (byte) 1);
        this.c = r2;
        ImageReceiver imageReceiver = new ImageReceiver(bf2Var);
        ImageReceiver[] imageReceiverArr = {imageReceiver};
        imageReceiver.o0(bf2Var);
        imageReceiverArr[0].p0(cm.M(54.0f));
        if (bf2Var.R0) {
            a();
        }
        this.b = r1;
        ld0 ld0Var = new ld0((f6c) null);
        ld0[] ld0VarArr = {ld0Var};
        ld0Var.o(tLObject);
        imageReceiverArr[0].T(tLObject, ld0VarArr[0], null);
        textPaint.setTextSize(cm.M(11.0f));
        if (tLObject instanceof TLRPC.Chat) {
            charSequence = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.User) {
            charSequence = muc.r((TLRPC.User) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = m14.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = bf2Var.getContext().getResources().getDrawable(2131231983).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new y2c(b(tLObject), 9.33f, cm.o());
        }
    }
}
