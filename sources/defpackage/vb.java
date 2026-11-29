package defpackage;

import android.content.Context;
public final class vb extends zxa {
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
                yxa yxaVar = this.a;
                yxaVar.q = true;
                yxaVar.J = false;
                yxaVar.K = true;
                yxaVar.H = true;
                yxaVar.c();
                return;
            case 1:
                super.a();
                yxa yxaVar2 = this.a;
                yxaVar2.q = true;
                yxaVar2.J = false;
                yxaVar2.K = true;
                yxaVar2.H = true;
                yxaVar2.c();
                return;
            case 2:
                yxa yxaVar3 = this.a;
                yxaVar3.q = true;
                yxaVar3.J = false;
                yxaVar3.H = true;
                yxaVar3.I = true;
                yxaVar3.k = hm.L(-14.0f);
                yxa yxaVar4 = this.a;
                yxaVar4.x = (short) 2000;
                yxaVar4.y = (short) 3000;
                yxaVar4.r = (byte) 16;
                yxaVar4.G = false;
                yxaVar4.N = 28;
                yxaVar4.P = brb.Dk;
                yxaVar4.c();
                return;
            case 3:
                yxa yxaVar5 = new yxa(50);
                this.a = yxaVar5;
                yxaVar5.N = 100;
                yxaVar5.L = false;
                yxaVar5.G = false;
                yxaVar5.J = true;
                yxaVar5.H = true;
                yxaVar5.I = false;
                yxaVar5.r = (byte) 4;
                yxaVar5.w = 0.98f;
                yxaVar5.v = 0.98f;
                yxaVar5.u = 0.98f;
                yxaVar5.c();
                return;
            case 4:
                yxa yxaVar6 = this.a;
                yxaVar6.q = true;
                yxaVar6.J = false;
                yxaVar6.H = true;
                yxaVar6.I = true;
                yxaVar6.k = hm.L(-14.0f);
                yxa yxaVar7 = this.a;
                yxaVar7.x = (short) 2000;
                yxaVar7.y = (short) 3000;
                yxaVar7.r = (byte) 16;
                yxaVar7.G = false;
                yxaVar7.N = 28;
                yxaVar7.P = brb.Dk;
                yxaVar7.c();
                return;
            default:
                super.a();
                yxa yxaVar8 = this.a;
                yxaVar8.q = true;
                yxaVar8.J = false;
                yxaVar8.K = true;
                yxaVar8.H = true;
                yxaVar8.c();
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
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - hm.L(52.0f));
                return;
            case 3:
            default:
                super.onMeasure(i, i2);
                return;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - hm.L(52.0f));
                return;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - hm.L(52.0f));
                return;
        }
    }
}
