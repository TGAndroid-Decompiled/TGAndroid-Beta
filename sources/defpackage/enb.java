package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class enb {
    public final int a;
    public final mm1 b;
    public final ewb c;
    public final z99 d;
    public TL_account.TL_birthday e;
    public ysb f;
    public ysb[] g;
    public ysb[] h;
    public boolean i;
    public ysb j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final e61 m;

    public enb(int i, mm1 mm1Var, ewb ewbVar) {
        this.a = i;
        this.b = mm1Var;
        this.c = ewbVar;
        z99 z99Var = new z99(2131623955, am.M(66.0f), am.M(66.0f), true, null);
        this.d = z99Var;
        z99Var.D(false);
        this.m = new e61(mm1Var);
    }

    public final void a(Canvas canvas) {
        int M = am.M(66.0f);
        mm1 mm1Var = this.b;
        int width = (mm1Var.getWidth() - M) / 2;
        z99 z99Var = this.d;
        z99Var.setBounds(width, am.M(13.0f), width + M, am.M(13.0f) + M);
        z99Var.draw(canvas);
        this.f.c((mm1Var.getWidth() - this.f.j()) / 2.0f, am.M(19.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + am.M(19.0f) + M + am.M(17.0f));
        int i = 0;
        for (int i2 = 0; i2 < this.g.length; i2++) {
            i = (int) (Math.max(this.g[i2].j(), this.h[i2].j()) + am.M(9.0f) + am.M(9.0f) + i);
        }
        int width2 = (mm1Var.getWidth() - i) / 2;
        int i3 = 0;
        while (i3 < this.g.length) {
            float max = Math.max(this.g[i3].j(), this.h[i3].j()) + am.M(9.0f) + am.M(9.0f);
            float f = width2;
            float f2 = (max / 2.0f) + f;
            int i4 = (int) (f + max);
            ysb ysbVar = this.g[i3];
            ysbVar.c(f2 - (ysbVar.j() / 2.0f), h, 0.75f, -1, canvas);
            ysb ysbVar2 = this.h[i3];
            ysbVar2.c(f2 - (ysbVar2.j() / 2.0f), am.M(16.0f) + h, 1.0f, -1, canvas);
            i3++;
            width2 = i4;
        }
        if (this.i) {
            canvas.save();
            float j = this.j.j() + am.M(26.0f);
            float M2 = am.M(30.0f);
            float M3 = am.M(38.0f) + h;
            RectF rectF = this.k;
            rectF.set((mm1Var.getWidth() - j) / 2.0f, M3, (mm1Var.getWidth() + j) / 2.0f, M3 + M2);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f3 = M2 / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, this.l);
            this.j.c(am.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final void b() {
        ck.l(this.b.getContext(), jh6.M0(2131751631, null), jh6.M0(2131751630, null), this.e, new ox9(this, (byte) 19), null, true, false, this.c).U0();
    }

    public final void c(ca7 ca7Var) {
        int i;
        String valueOf;
        boolean o;
        int i2;
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) ca7Var.k.action;
        this.e = tL_messageActionSuggestBirthday.birthday;
        ysb ysbVar = new ysb(TextUtils.concat(ca7Var.v, ":"), 13.0f, null);
        ysbVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        ysbVar.a();
        ysbVar.o(am.M(174.0f) - am.M(32.0f));
        this.f = ysbVar;
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            i = 3;
        } else {
            i = 2;
        }
        ysb[] ysbVarArr = new ysb[i];
        this.g = ysbVarArr;
        this.h = new ysb[i];
        ysbVarArr[0] = new ysb(jh6.M0(2131751633, null), 11.0f, null);
        this.h[0] = new ysb(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, am.o());
        this.g[1] = new ysb(jh6.M0(2131751632, null), 11.0f, null);
        ysb[] ysbVarArr2 = this.h;
        int i3 = tL_messageActionSuggestBirthday.birthday.month - 1;
        int[] iArr = {2131748816, 2131750788, 2131748410, 2131754158, 2131748389, 2131748794, 2131748796, 2131753881, 2131745215, 2131747488, 2131747493, 2131751564};
        if (i3 >= 0 && i3 < 12) {
            valueOf = jh6.M0(iArr[i3], null);
        } else {
            valueOf = String.valueOf(i3);
        }
        ysbVarArr2[1] = new ysb(valueOf, 11.0f, am.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            this.g[2] = new ysb(jh6.M0(2131751628, null), 11.0f, null);
            this.h[2] = new ysb(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, am.o());
        }
        this.i = !ca7Var.P3();
        ewb ewbVar = this.c;
        if (ewbVar != null) {
            o = ewbVar.b();
        } else {
            o = jwb.I.o();
        }
        if (o) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        this.l.setColor(jwb.r1(0.12f, i2));
        this.j = new ysb(jh6.M0(2131743967, null), 14.0f, am.o());
    }
}
