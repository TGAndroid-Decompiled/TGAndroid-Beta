package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uk1 {
    public final td2 a;
    public final zc0[] b;
    public final ImageReceiver[] c;
    public final TextPaint d;
    public final CharSequence e;
    public StaticLayout f;
    public final boolean g;
    public final Drawable h;
    public final Paint i;
    public final Paint j;
    public final ysb k;
    public boolean l;
    public boolean m;
    public final e61 n;
    public final TLObject o;
    private Path p;

    public uk1(td2 td2Var, TLObject[] tLObjectArr, int i) {
        int i2;
        Drawable mutate;
        TLObject tLObject;
        this.d = new TextPaint(1);
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = td2Var;
        this.o = tLObjectArr[0];
        this.n = new tk1(td2Var, td2Var, (byte) 0);
        this.c = new ImageReceiver[3];
        this.b = new zc0[3];
        for (int i3 = 0; i3 < 3; i3++) {
            this.c[i3] = new ImageReceiver(td2Var);
            this.c[i3].p0(td2Var);
            this.c[i3].q0(am.M(54.0f));
            this.b[i3] = new zc0((ewb) null);
            if (i3 < tLObjectArr.length && (tLObject = tLObjectArr[i3]) != null) {
                this.b[i3].o(tLObject);
                this.c[i3].U(tLObjectArr[i3], this.b[i3], null);
            } else {
                Paint paint = new Paint(1);
                int[] iArr = {jwb.v(jwb.w0(jwb.ra, td2Var.fc), jwb.r1(0.5f, jwb.w0(jwb.y6, td2Var.fc)))};
                paint.setColor(iArr[0]);
                this.c[i3].g0(new rc(td2Var, iArr, paint));
            }
        }
        if (td2Var.N0) {
            a();
        }
        this.d.setTextSize(am.M(11.0f));
        boolean p = djc.h(td2Var.c6).p();
        if (p) {
            i2 = 2131748057;
        } else {
            i2 = 2131743428;
        }
        this.e = jh6.M0(i2, null);
        this.i.setStyle(Paint.Style.STROKE);
        this.g = true;
        if (p) {
            mutate = null;
        } else {
            mutate = td2Var.getContext().getResources().getDrawable(2131231985).mutate();
        }
        this.h = mutate;
        if (b(this.o) == null) {
            this.k = null;
        } else {
            this.k = new ysb(gp9.k(i, "+"), 9.33f, am.o());
        }
    }

    public static String b(TLObject tLObject) {
        int i;
        if (tLObject instanceof TLRPC.Chat) {
            int i2 = ((TLRPC.Chat) tLObject).participants_count;
            if (i2 > 1) {
                return jh6.S(null, i2);
            }
        } else if ((tLObject instanceof TLRPC.User) && (i = ((TLRPC.User) tLObject).bot_active_users) > 1) {
            return jh6.S(null, i);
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

    public uk1(td2 td2Var, TLObject tLObject) {
        CharSequence charSequence;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        this.i = new Paint(1);
        this.j = new Paint(1);
        new Paint(1);
        this.a = td2Var;
        this.o = tLObject;
        this.n = new tk1(td2Var, td2Var, (byte) 1);
        this.c = r2;
        ImageReceiver imageReceiver = new ImageReceiver(td2Var);
        ImageReceiver[] imageReceiverArr = {imageReceiver};
        imageReceiver.p0(td2Var);
        imageReceiverArr[0].q0(am.M(54.0f));
        if (td2Var.N0) {
            a();
        }
        this.b = r1;
        zc0 zc0Var = new zc0((ewb) null);
        zc0[] zc0VarArr = {zc0Var};
        zc0Var.o(tLObject);
        imageReceiverArr[0].U(tLObject, zc0VarArr[0], null);
        textPaint.setTextSize(am.M(11.0f));
        if (tLObject instanceof TLRPC.Chat) {
            charSequence = ((TLRPC.Chat) tLObject).title;
        } else if (tLObject instanceof TLRPC.User) {
            charSequence = rjc.r((TLRPC.User) tLObject);
        } else {
            charSequence = "";
        }
        try {
            charSequence = ay3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        this.e = charSequence;
        this.i.setStyle(Paint.Style.STROKE);
        this.g = false;
        this.h = td2Var.getContext().getResources().getDrawable(2131231979).mutate();
        if (b(tLObject) == null) {
            this.k = null;
        } else {
            this.k = new ysb(b(tLObject), 9.33f, am.o());
        }
    }
}
