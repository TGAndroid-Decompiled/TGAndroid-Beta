package defpackage;

import android.content.Context;
public final class vb extends zya {
    public final byte r;

    public vb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                yya yyaVar = this.a;
                yyaVar.q = true;
                yyaVar.J = false;
                yyaVar.K = true;
                yyaVar.H = true;
                yyaVar.c();
                return;
            case 1:
                super.a();
                yya yyaVar2 = this.a;
                yyaVar2.q = true;
                yyaVar2.J = false;
                yyaVar2.K = true;
                yyaVar2.H = true;
                yyaVar2.c();
                return;
            case 2:
                yya yyaVar3 = this.a;
                yyaVar3.q = true;
                yyaVar3.J = false;
                yyaVar3.H = true;
                yyaVar3.I = true;
                yyaVar3.k = hl.M(-14.0f);
                yya yyaVar4 = this.a;
                yyaVar4.x = (short) 2000;
                yyaVar4.y = (short) 3000;
                yyaVar4.r = (byte) 16;
                yyaVar4.G = false;
                yyaVar4.N = 28;
                yyaVar4.P = xrb.Dk;
                yyaVar4.c();
                return;
            case 3:
                yya yyaVar5 = new yya(50);
                this.a = yyaVar5;
                yyaVar5.N = 100;
                yyaVar5.L = false;
                yyaVar5.G = false;
                yyaVar5.J = true;
                yyaVar5.H = true;
                yyaVar5.I = false;
                yyaVar5.r = (byte) 4;
                yyaVar5.w = 0.98f;
                yyaVar5.v = 0.98f;
                yyaVar5.u = 0.98f;
                yyaVar5.c();
                return;
            case 4:
                yya yyaVar6 = this.a;
                yyaVar6.q = true;
                yyaVar6.J = false;
                yyaVar6.H = true;
                yyaVar6.I = true;
                yyaVar6.k = hl.M(-14.0f);
                yya yyaVar7 = this.a;
                yyaVar7.x = (short) 2000;
                yyaVar7.y = (short) 3000;
                yyaVar7.r = (byte) 16;
                yyaVar7.G = false;
                yyaVar7.N = 28;
                yyaVar7.P = xrb.Dk;
                yyaVar7.c();
                return;
            default:
                super.a();
                yya yyaVar8 = this.a;
                yyaVar8.q = true;
                yyaVar8.J = false;
                yyaVar8.K = true;
                yyaVar8.H = true;
                yyaVar8.c();
                return;
        }
    }

    @Override
    public final int getStarsRectWidth() {
        switch (this.r) {
            case 0:
                return getMeasuredWidth();
            case 1:
                return getMeasuredWidth();
            case 2:
            default:
                return super.getStarsRectWidth();
            case 3:
                return getMeasuredWidth();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.r) {
            case 2:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - hl.M(52.0f));
                return;
            case 3:
            default:
                super.onMeasure(i, i2);
                return;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - hl.M(52.0f));
                return;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - hl.M(52.0f));
                return;
        }
    }
}
