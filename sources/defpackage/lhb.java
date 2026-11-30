package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class lhb {
    public final int a;
    public final fl1 b;
    public final kqb c;
    public final j49 d;
    public TL_account.TL_birthday e;
    public enb f;
    public enb[] g;
    public enb[] h;
    public boolean i;
    public enb j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final w41 m;

    public lhb(int i, fl1 fl1Var, kqb kqbVar) {
        this.a = i;
        this.b = fl1Var;
        this.c = kqbVar;
        j49 j49Var = new j49(2131623955, gl.M(66.0f), gl.M(66.0f), true, null);
        this.d = j49Var;
        j49Var.C(false);
        this.m = new w41(fl1Var);
    }

    public final void a(Canvas canvas) {
        int M = gl.M(66.0f);
        fl1 fl1Var = this.b;
        int width = (fl1Var.getWidth() - M) / 2;
        j49 j49Var = this.d;
        j49Var.setBounds(width, gl.M(13.0f), width + M, gl.M(13.0f) + M);
        j49Var.draw(canvas);
        this.f.c((fl1Var.getWidth() - this.f.j()) / 2.0f, gl.M(19.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + gl.M(19.0f) + M + gl.M(17.0f));
        int i = 0;
        for (int i2 = 0; i2 < this.g.length; i2++) {
            i = (int) (Math.max(this.g[i2].j(), this.h[i2].j()) + gl.M(9.0f) + gl.M(9.0f) + i);
        }
        int width2 = (fl1Var.getWidth() - i) / 2;
        int i3 = 0;
        while (i3 < this.g.length) {
            float max = Math.max(this.g[i3].j(), this.h[i3].j()) + gl.M(9.0f) + gl.M(9.0f);
            float f = width2;
            float f2 = (max / 2.0f) + f;
            int i4 = (int) (f + max);
            enb enbVar = this.g[i3];
            enbVar.c(f2 - (enbVar.j() / 2.0f), h, 0.75f, -1, canvas);
            enb enbVar2 = this.h[i3];
            enbVar2.c(f2 - (enbVar2.j() / 2.0f), gl.M(16.0f) + h, 1.0f, -1, canvas);
            i3++;
            width2 = i4;
        }
        if (this.i) {
            canvas.save();
            float j = this.j.j() + gl.M(26.0f);
            float M2 = gl.M(30.0f);
            float M3 = gl.M(38.0f) + h;
            RectF rectF = this.k;
            rectF.set((fl1Var.getWidth() - j) / 2.0f, M3, (fl1Var.getWidth() + j) / 2.0f, M3 + M2);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f3 = M2 / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, this.l);
            this.j.c(gl.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final void b() {
        ij.l(this.b.getContext(), sc6.M0(2131751629, null), sc6.M0(2131751628, null), this.e, new ak9(this, (byte) 19), null, true, false, this.c).o1();
    }

    public final void c(y57 y57Var) {
        int i;
        String valueOf;
        boolean o;
        int i2;
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) y57Var.k.action;
        this.e = tL_messageActionSuggestBirthday.birthday;
        enb enbVar = new enb(TextUtils.concat(y57Var.v, ":"), 13.0f, null);
        enbVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        enbVar.a();
        enbVar.o(gl.M(174.0f) - gl.M(32.0f));
        this.f = enbVar;
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            i = 3;
        } else {
            i = 2;
        }
        enb[] enbVarArr = new enb[i];
        this.g = enbVarArr;
        this.h = new enb[i];
        enbVarArr[0] = new enb(sc6.M0(2131751631, null), 11.0f, null);
        this.h[0] = new enb(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, gl.o());
        this.g[1] = new enb(sc6.M0(2131751630, null), 11.0f, null);
        enb[] enbVarArr2 = this.h;
        int i3 = tL_messageActionSuggestBirthday.birthday.month - 1;
        int[] iArr = {2131748832, 2131750786, 2131748429, 2131754158, 2131748408, 2131748810, 2131748812, 2131753880, 2131745285, 2131747549, 2131747554, 2131751562};
        if (i3 >= 0 && i3 < 12) {
            valueOf = sc6.M0(iArr[i3], null);
        } else {
            valueOf = String.valueOf(i3);
        }
        enbVarArr2[1] = new enb(valueOf, 11.0f, gl.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            this.g[2] = new enb(sc6.M0(2131751626, null), 11.0f, null);
            this.h[2] = new enb(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, gl.o());
        }
        this.i = !y57Var.O3();
        kqb kqbVar = this.c;
        if (kqbVar != null) {
            o = kqbVar.a();
        } else {
            o = pqb.I.o();
        }
        if (o) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        this.l.setColor(pqb.p1(0.12f, i2));
        this.j = new enb(sc6.M0(2131744040, null), 14.0f, gl.o());
    }
}
