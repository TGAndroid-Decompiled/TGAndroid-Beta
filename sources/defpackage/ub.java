package defpackage;

import android.content.Context;
public final class ub extends sxa {
    public final byte r;

    public ub(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                rxa rxaVar = this.a;
                rxaVar.q = true;
                rxaVar.J = false;
                rxaVar.K = true;
                rxaVar.H = true;
                rxaVar.c();
                return;
            case 1:
                super.a();
                rxa rxaVar2 = this.a;
                rxaVar2.q = true;
                rxaVar2.J = false;
                rxaVar2.K = true;
                rxaVar2.H = true;
                rxaVar2.c();
                return;
            case 2:
                rxa rxaVar3 = this.a;
                rxaVar3.q = true;
                rxaVar3.J = false;
                rxaVar3.H = true;
                rxaVar3.I = true;
                rxaVar3.k = gl.M(-14.0f);
                rxa rxaVar4 = this.a;
                rxaVar4.x = (short) 2000;
                rxaVar4.y = (short) 3000;
                rxaVar4.r = (byte) 16;
                rxaVar4.G = false;
                rxaVar4.N = 28;
                rxaVar4.P = pqb.Dk;
                rxaVar4.c();
                return;
            case 3:
                rxa rxaVar5 = new rxa(50);
                this.a = rxaVar5;
                rxaVar5.N = 100;
                rxaVar5.L = false;
                rxaVar5.G = false;
                rxaVar5.J = true;
                rxaVar5.H = true;
                rxaVar5.I = false;
                rxaVar5.r = (byte) 4;
                rxaVar5.w = 0.98f;
                rxaVar5.v = 0.98f;
                rxaVar5.u = 0.98f;
                rxaVar5.c();
                return;
            case 4:
                rxa rxaVar6 = this.a;
                rxaVar6.q = true;
                rxaVar6.J = false;
                rxaVar6.H = true;
                rxaVar6.I = true;
                rxaVar6.k = gl.M(-14.0f);
                rxa rxaVar7 = this.a;
                rxaVar7.x = (short) 2000;
                rxaVar7.y = (short) 3000;
                rxaVar7.r = (byte) 16;
                rxaVar7.G = false;
                rxaVar7.N = 28;
                rxaVar7.P = pqb.Dk;
                rxaVar7.c();
                return;
            default:
                super.a();
                rxa rxaVar8 = this.a;
                rxaVar8.q = true;
                rxaVar8.J = false;
                rxaVar8.K = true;
                rxaVar8.H = true;
                rxaVar8.c();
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
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - gl.M(52.0f));
                return;
            case 3:
            default:
                super.onMeasure(i, i2);
                return;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - gl.M(52.0f));
                return;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - gl.M(52.0f));
                return;
        }
    }
}
