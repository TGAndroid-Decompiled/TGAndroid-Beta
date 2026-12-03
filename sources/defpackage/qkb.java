package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class qkb {
    public final int a;
    public final em1 b;
    public final rtb c;
    public final k79 d;
    public TL_account.TL_birthday e;
    public mqb f;
    public mqb[] g;
    public mqb[] h;
    public boolean i;
    public mqb j;
    public final RectF k = new RectF();
    public final Paint l = new Paint(1);
    public final t51 m;

    public qkb(int i, em1 em1Var, rtb rtbVar) {
        this.a = i;
        this.b = em1Var;
        this.c = rtbVar;
        k79 k79Var = new k79(2131623955, ol.M(66.0f), ol.M(66.0f), true, null);
        this.d = k79Var;
        k79Var.D(false);
        this.m = new t51(em1Var);
    }

    public final void a(Canvas canvas) {
        int M = ol.M(66.0f);
        em1 em1Var = this.b;
        int width = (em1Var.getWidth() - M) / 2;
        k79 k79Var = this.d;
        k79Var.setBounds(width, ol.M(13.0f), width + M, ol.M(13.0f) + M);
        k79Var.draw(canvas);
        this.f.c((em1Var.getWidth() - this.f.j()) / 2.0f, ol.M(19.0f) + M, 1.0f, -1, canvas);
        int h = (int) (this.f.h() + ol.M(19.0f) + M + ol.M(17.0f));
        int i = 0;
        for (int i2 = 0; i2 < this.g.length; i2++) {
            i = (int) (Math.max(this.g[i2].j(), this.h[i2].j()) + ol.M(9.0f) + ol.M(9.0f) + i);
        }
        int width2 = (em1Var.getWidth() - i) / 2;
        int i3 = 0;
        while (i3 < this.g.length) {
            float max = Math.max(this.g[i3].j(), this.h[i3].j()) + ol.M(9.0f) + ol.M(9.0f);
            float f = width2;
            float f2 = (max / 2.0f) + f;
            int i4 = (int) (f + max);
            mqb mqbVar = this.g[i3];
            mqbVar.c(f2 - (mqbVar.j() / 2.0f), h, 0.75f, -1, canvas);
            mqb mqbVar2 = this.h[i3];
            mqbVar2.c(f2 - (mqbVar2.j() / 2.0f), ol.M(16.0f) + h, 1.0f, -1, canvas);
            i3++;
            width2 = i4;
        }
        if (this.i) {
            canvas.save();
            float j = this.j.j() + ol.M(26.0f);
            float M2 = ol.M(30.0f);
            float M3 = ol.M(38.0f) + h;
            RectF rectF = this.k;
            rectF.set((em1Var.getWidth() - j) / 2.0f, M3, (em1Var.getWidth() + j) / 2.0f, M3 + M2);
            float a = this.m.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            float f3 = M2 / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, this.l);
            this.j.c(ol.M(13.0f) + rectF.left, rectF.centerY(), 1.0f, -1, canvas);
            canvas.restore();
        }
    }

    public final void b() {
        qj.l(this.b.getContext(), of6.M0(2131751629, null), of6.M0(2131751628, null), this.e, new an9(this, (byte) 19), null, true, false, this.c).W0();
    }

    public final void c(s87 s87Var) {
        int i;
        String valueOf;
        boolean o;
        int i2;
        TLRPC.TL_messageActionSuggestBirthday tL_messageActionSuggestBirthday = (TLRPC.TL_messageActionSuggestBirthday) s87Var.k.action;
        this.e = tL_messageActionSuggestBirthday.birthday;
        mqb mqbVar = new mqb(TextUtils.concat(s87Var.v, ":"), 13.0f, null);
        mqbVar.l(6);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mqbVar.a();
        mqbVar.o(ol.M(174.0f) - ol.M(32.0f));
        this.f = mqbVar;
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            i = 3;
        } else {
            i = 2;
        }
        mqb[] mqbVarArr = new mqb[i];
        this.g = mqbVarArr;
        this.h = new mqb[i];
        mqbVarArr[0] = new mqb(of6.M0(2131751631, null), 11.0f, null);
        this.h[0] = new mqb(String.valueOf(tL_messageActionSuggestBirthday.birthday.day), 11.0f, ol.o());
        this.g[1] = new mqb(of6.M0(2131751630, null), 11.0f, null);
        mqb[] mqbVarArr2 = this.h;
        int i3 = tL_messageActionSuggestBirthday.birthday.month - 1;
        int[] iArr = {2131748832, 2131750786, 2131748426, 2131754158, 2131748405, 2131748810, 2131748812, 2131753880, 2131745280, 2131747544, 2131747549, 2131751562};
        if (i3 >= 0 && i3 < 12) {
            valueOf = of6.M0(iArr[i3], null);
        } else {
            valueOf = String.valueOf(i3);
        }
        mqbVarArr2[1] = new mqb(valueOf, 11.0f, ol.o());
        if ((tL_messageActionSuggestBirthday.birthday.flags & 1) != 0) {
            this.g[2] = new mqb(of6.M0(2131751626, null), 11.0f, null);
            this.h[2] = new mqb(String.valueOf(tL_messageActionSuggestBirthday.birthday.year), 11.0f, ol.o());
        }
        this.i = !s87Var.O3();
        rtb rtbVar = this.c;
        if (rtbVar != null) {
            o = rtbVar.b();
        } else {
            o = wtb.I.o();
        }
        if (o) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        this.l.setColor(wtb.p1(0.12f, i2));
        this.j = new mqb(of6.M0(2131744034, null), 14.0f, ol.o());
    }
}
