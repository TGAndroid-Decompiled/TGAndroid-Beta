package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class mmb {
    public final int a;
    public final km1 b;
    public final nvb c;
    public final d99 d;
    public TL_account.TL_birthday e;
    public hsb f;
    public hsb[] g;
    public hsb[] h;
    public boolean i;
    public hsb j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final z51 m;

    public mmb(int i, km1 km1Var, nvb nvbVar) {
        this.a = i;
        this.b = km1Var;
        this.c = nvbVar;
        d99 d99Var = new d99(2131623955, ul.M(66.0f), ul.M(66.0f), true, null);
        this.d = d99Var;
        d99Var.D(false);
        this.m = new z51(km1Var);
    }

    public final void a(Canvas canvas) {
        int M = ul.M(66.0f);
        km1 km1Var = this.b;
        int width = (km1Var.getWidth() - M) / 2;
        d99 d99Var = this.d;
        d99Var.setBounds(width, ul.M(13.0f), width + M, ul.M(13.0f) + M);
        d99Var.draw(canvas);
        this.f.c((km1Var.getWidth() - this.f.j()) / 2.0f, ul.M(19.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + ul.M(19.0f) + M + ul.M(17.0f));
        int i = 0;
        for (int i2 = 0; i2 < this.g.length; i2++) {
            i = (int) (Math.max(this.g[i2].j(), this.h[i2].j()) + ul.M(9.0f) + ul.M(9.0f) + i);
        }
        int width2 = (km1Var.getWidth() - i) / 2;
        int i3 = 0;
        while (i3 < this.g.length) {
            float max = Math.max(this.g[i3].j(), this.h[i3].j()) + ul.M(9.0f) + ul.M(9.0f);
            float f = width2;
            float f2 = (max / 2.0f) + f;
            int i4 = (int) (f + max);
            hsb hsbVar = this.g[i3];
            hsbVar.c(f2 - (hsbVar.j() / 2.0f), h, 0.75f, -1, canvas);
            hsb hsbVar2 = this.h[i3];
            hsbVar2.c(f2 - (hsbVar2.j() / 2.0f), ul.M(16.0f) + h, 1.0f, -1, canvas);
            i3++;
            width2 = i4;
        }
        if (this.i) {
            canvas.save();
            float j = this.j.j() + ul.M(26.0f);
            float M2 = ul.M(30.0f);
            float M3 = ul.M(38.0f) + h;
            RectF rectF = this.k;
            rectF.set((km1Var.getWidth() - j) / 2.0f, M3, (km1Var.getWidth() + j) / 2.0f, M3 + M2);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f3 = M2 / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, this.l);
            this.j.c(ul.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final void b() {
        xj.l(this.b.getContext(), fg6.M0(2131751630, null), fg6.M0(2131751629, null), this.e, new ax9(this, (byte) 18), null, true, false, this.c).P0();
    }

    public final void c(k97 k97Var) {
        int i;
        String valueOf;
        boolean o;
        int i2;
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) k97Var.k.action;
        this.e = tL_messageActionSuggestBirthday.birthday;
        hsb hsbVar = new hsb(TextUtils.concat(k97Var.v, ":"), 13.0f, null);
        hsbVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        hsbVar.a();
        hsbVar.o(ul.M(174.0f) - ul.M(32.0f));
        this.f = hsbVar;
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            i = 3;
        } else {
            i = 2;
        }
        hsb[] hsbVarArr = new hsb[i];
        this.g = hsbVarArr;
        this.h = new hsb[i];
        hsbVarArr[0] = new hsb(fg6.M0(2131751632, null), 11.0f, null);
        this.h[0] = new hsb(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, ul.o());
        this.g[1] = new hsb(fg6.M0(2131751631, null), 11.0f, null);
        hsb[] hsbVarArr2 = this.h;
        int i3 = tL_messageActionSuggestBirthday.birthday.month - 1;
        int[] iArr = {2131748833, 2131750787, 2131748427, 2131754158, 2131748406, 2131748811, 2131748813, 2131753880, 2131745238, 2131747505, 2131747510, 2131751563};
        if (i3 >= 0 && i3 < 12) {
            valueOf = fg6.M0(iArr[i3], null);
        } else {
            valueOf = String.valueOf(i3);
        }
        hsbVarArr2[1] = new hsb(valueOf, 11.0f, ul.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            this.g[2] = new hsb(fg6.M0(2131751627, null), 11.0f, null);
            this.h[2] = new hsb(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, ul.o());
        }
        this.i = !k97Var.P3();
        nvb nvbVar = this.c;
        if (nvbVar != null) {
            o = nvbVar.b();
        } else {
            o = svb.I.o();
        }
        if (o) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        this.l.setColor(svb.r1(0.12f, i2));
        this.j = new hsb(fg6.M0(2131743990, null), 14.0f, ul.o());
    }
}
