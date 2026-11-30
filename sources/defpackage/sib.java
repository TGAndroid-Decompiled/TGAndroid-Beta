package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class sib {
    public final int a;
    public final fl1 b;
    public final trb c;
    public final p59 d;
    public TL_account.TL_birthday e;
    public mob f;
    public mob[] g;
    public mob[] h;
    public boolean i;
    public mob j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final w41 m;

    public sib(int i, fl1 fl1Var, trb trbVar) {
        this.a = i;
        this.b = fl1Var;
        this.c = trbVar;
        p59 p59Var = new p59(2131623955, hl.M(66.0f), hl.M(66.0f), true, null);
        this.d = p59Var;
        p59Var.C(false);
        this.m = new w41(fl1Var);
    }

    public final void a(Canvas canvas) {
        int M = hl.M(66.0f);
        fl1 fl1Var = this.b;
        int width = (fl1Var.getWidth() - M) / 2;
        p59 p59Var = this.d;
        p59Var.setBounds(width, hl.M(13.0f), width + M, hl.M(13.0f) + M);
        p59Var.draw(canvas);
        this.f.c((fl1Var.getWidth() - this.f.j()) / 2.0f, hl.M(19.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + hl.M(19.0f) + M + hl.M(17.0f));
        int i = 0;
        for (int i2 = 0; i2 < this.g.length; i2++) {
            i = (int) (Math.max(this.g[i2].j(), this.h[i2].j()) + hl.M(9.0f) + hl.M(9.0f) + i);
        }
        int width2 = (fl1Var.getWidth() - i) / 2;
        int i3 = 0;
        while (i3 < this.g.length) {
            float max = Math.max(this.g[i3].j(), this.h[i3].j()) + hl.M(9.0f) + hl.M(9.0f);
            float f = width2;
            float f2 = (max / 2.0f) + f;
            int i4 = (int) (f + max);
            mob mobVar = this.g[i3];
            mobVar.c(f2 - (mobVar.j() / 2.0f), h, 0.75f, -1, canvas);
            mob mobVar2 = this.h[i3];
            mobVar2.c(f2 - (mobVar2.j() / 2.0f), hl.M(16.0f) + h, 1.0f, -1, canvas);
            i3++;
            width2 = i4;
        }
        if (this.i) {
            canvas.save();
            float j = this.j.j() + hl.M(26.0f);
            float M2 = hl.M(30.0f);
            float M3 = hl.M(38.0f) + h;
            RectF rectF = this.k;
            rectF.set((fl1Var.getWidth() - j) / 2.0f, M3, (fl1Var.getWidth() + j) / 2.0f, M3 + M2);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f3 = M2 / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, this.l);
            this.j.c(hl.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final void b() {
        jj.l(this.b.getContext(), xd6.M0(2131751629, null), xd6.M0(2131751628, null), this.e, new hl9(this, (byte) 19), null, true, false, this.c).p1();
    }

    public final void c(a77 a77Var) {
        int i;
        String valueOf;
        boolean o;
        int i2;
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) a77Var.k.action;
        this.e = tL_messageActionSuggestBirthday.birthday;
        mob mobVar = new mob(TextUtils.concat(a77Var.v, ":"), 13.0f, null);
        mobVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mobVar.a();
        mobVar.o(hl.M(174.0f) - hl.M(32.0f));
        this.f = mobVar;
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            i = 3;
        } else {
            i = 2;
        }
        mob[] mobVarArr = new mob[i];
        this.g = mobVarArr;
        this.h = new mob[i];
        mobVarArr[0] = new mob(xd6.M0(2131751631, null), 11.0f, null);
        this.h[0] = new mob(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, hl.o());
        this.g[1] = new mob(xd6.M0(2131751630, null), 11.0f, null);
        mob[] mobVarArr2 = this.h;
        int i3 = tL_messageActionSuggestBirthday.birthday.month - 1;
        int[] iArr = {2131748832, 2131750786, 2131748429, 2131754158, 2131748408, 2131748810, 2131748812, 2131753880, 2131745285, 2131747549, 2131747554, 2131751562};
        if (i3 >= 0 && i3 < 12) {
            valueOf = xd6.M0(iArr[i3], null);
        } else {
            valueOf = String.valueOf(i3);
        }
        mobVarArr2[1] = new mob(valueOf, 11.0f, hl.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            this.g[2] = new mob(xd6.M0(2131751626, null), 11.0f, null);
            this.h[2] = new mob(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, hl.o());
        }
        this.i = !a77Var.O3();
        trb trbVar = this.c;
        if (trbVar != null) {
            o = trbVar.a();
        } else {
            o = xrb.I.o();
        }
        if (o) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        this.l.setColor(xrb.p1(0.12f, i2));
        this.j = new mob(xd6.M0(2131744040, null), 14.0f, hl.o());
    }
}
