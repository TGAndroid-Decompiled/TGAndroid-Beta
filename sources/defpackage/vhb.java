package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class vhb {
    public final int a;
    public final dm1 b;
    public final wqb c;
    public final q49 d;
    public TL_account.TL_birthday e;
    public qnb f;
    public qnb[] g;
    public qnb[] h;
    public boolean i;
    public qnb j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final v51 m;

    public vhb(int i, dm1 dm1Var, wqb wqbVar) {
        this.a = i;
        this.b = dm1Var;
        this.c = wqbVar;
        q49 q49Var = new q49(2131623955, hm.L(66.0f), hm.L(66.0f), true, null);
        this.d = q49Var;
        q49Var.C(false);
        this.m = new v51(dm1Var);
    }

    public final void a(Canvas canvas) {
        int L = hm.L(66.0f);
        dm1 dm1Var = this.b;
        int width = (dm1Var.getWidth() - L) / 2;
        q49 q49Var = this.d;
        q49Var.setBounds(width, hm.L(13.0f), width + L, hm.L(13.0f) + L);
        q49Var.draw(canvas);
        this.f.c((dm1Var.getWidth() - this.f.j()) / 2.0f, hm.L(19.0f) + L, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + hm.L(19.0f) + L + hm.L(17.0f));
        int i = 0;
        for (int i2 = 0; i2 < this.g.length; i2++) {
            i = (int) (Math.max(this.g[i2].j(), this.h[i2].j()) + hm.L(9.0f) + hm.L(9.0f) + i);
        }
        int width2 = (dm1Var.getWidth() - i) / 2;
        int i3 = 0;
        while (i3 < this.g.length) {
            float max = Math.max(this.g[i3].j(), this.h[i3].j()) + hm.L(9.0f) + hm.L(9.0f);
            float f = width2;
            float f2 = (max / 2.0f) + f;
            int i4 = (int) (f + max);
            qnb qnbVar = this.g[i3];
            qnbVar.c(f2 - (qnbVar.j() / 2.0f), h, 0.75f, -1, canvas);
            qnb qnbVar2 = this.h[i3];
            qnbVar2.c(f2 - (qnbVar2.j() / 2.0f), hm.L(16.0f) + h, 1.0f, -1, canvas);
            i3++;
            width2 = i4;
        }
        if (this.i) {
            canvas.save();
            float j = this.j.j() + hm.L(26.0f);
            float L2 = hm.L(30.0f);
            float L3 = hm.L(38.0f) + h;
            RectF rectF = this.k;
            rectF.set((dm1Var.getWidth() - j) / 2.0f, L3, (dm1Var.getWidth() + j) / 2.0f, L3 + L2);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f3 = L2 / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, this.l);
            this.j.c(hm.L(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final void b() {
        jk.l(this.b.getContext(), nd6.M0(2131751605, null), nd6.M0(2131751604, null), this.e, new kk9(this, (byte) 19), null, true, false, this.c).p1();
    }

    public final void c(s67 s67Var) {
        int i;
        String valueOf;
        boolean o;
        int i2;
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) s67Var.k.action;
        this.e = tL_messageActionSuggestBirthday.birthday;
        qnb qnbVar = new qnb(TextUtils.concat(s67Var.v, ":"), 13.0f, null);
        qnbVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        qnbVar.a();
        qnbVar.o(hm.L(174.0f) - hm.L(32.0f));
        this.f = qnbVar;
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            i = 3;
        } else {
            i = 2;
        }
        qnb[] qnbVarArr = new qnb[i];
        this.g = qnbVarArr;
        this.h = new qnb[i];
        qnbVarArr[0] = new qnb(nd6.M0(2131751607, null), 11.0f, null);
        this.h[0] = new qnb(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, hm.o());
        this.g[1] = new qnb(nd6.M0(2131751606, null), 11.0f, null);
        qnb[] qnbVarArr2 = this.h;
        int i3 = tL_messageActionSuggestBirthday.birthday.month - 1;
        int[] iArr = {2131748808, 2131750762, 2131748405, 2131754134, 2131748384, 2131748786, 2131748788, 2131753856, 2131745261, 2131747525, 2131747530, 2131751538};
        if (i3 >= 0 && i3 < 12) {
            valueOf = nd6.M0(iArr[i3], null);
        } else {
            valueOf = String.valueOf(i3);
        }
        qnbVarArr2[1] = new qnb(valueOf, 11.0f, hm.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            this.g[2] = new qnb(nd6.M0(2131751602, null), 11.0f, null);
            this.h[2] = new qnb(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, hm.o());
        }
        this.i = !s67Var.O3();
        wqb wqbVar = this.c;
        if (wqbVar != null) {
            o = wqbVar.a();
        } else {
            o = brb.I.o();
        }
        if (o) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        this.l.setColor(brb.p1(0.12f, i2));
        this.j = new qnb(nd6.M0(2131744016, null), 14.0f, hm.o());
    }
}
