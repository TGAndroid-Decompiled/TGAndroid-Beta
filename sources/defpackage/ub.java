package defpackage;

import android.content.Context;
public final class ub extends e0b {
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
                d0b d0bVar = this.a;
                d0bVar.q = true;
                d0bVar.J = false;
                d0bVar.K = true;
                d0bVar.H = true;
                d0bVar.c();
                return;
            case 1:
                super.a();
                d0b d0bVar2 = this.a;
                d0bVar2.q = true;
                d0bVar2.J = false;
                d0bVar2.K = true;
                d0bVar2.H = true;
                d0bVar2.c();
                return;
            case 2:
                d0b d0bVar3 = this.a;
                d0bVar3.q = true;
                d0bVar3.J = false;
                d0bVar3.H = true;
                d0bVar3.I = true;
                d0bVar3.k = gl.M(-14.0f);
                d0b d0bVar4 = this.a;
                d0bVar4.x = (short) 2000;
                d0bVar4.y = (short) 3000;
                d0bVar4.r = (byte) 16;
                d0bVar4.G = false;
                d0bVar4.N = 28;
                d0bVar4.P = etb.Dk;
                d0bVar4.c();
                return;
            case 3:
                d0b d0bVar5 = new d0b(50);
                this.a = d0bVar5;
                d0bVar5.N = 100;
                d0bVar5.L = false;
                d0bVar5.G = false;
                d0bVar5.J = true;
                d0bVar5.H = true;
                d0bVar5.I = false;
                d0bVar5.r = (byte) 4;
                d0bVar5.w = 0.98f;
                d0bVar5.v = 0.98f;
                d0bVar5.u = 0.98f;
                d0bVar5.c();
                return;
            case 4:
                d0b d0bVar6 = this.a;
                d0bVar6.q = true;
                d0bVar6.J = false;
                d0bVar6.H = true;
                d0bVar6.I = true;
                d0bVar6.k = gl.M(-14.0f);
                d0b d0bVar7 = this.a;
                d0bVar7.x = (short) 2000;
                d0bVar7.y = (short) 3000;
                d0bVar7.r = (byte) 16;
                d0bVar7.G = false;
                d0bVar7.N = 28;
                d0bVar7.P = etb.Dk;
                d0bVar7.c();
                return;
            default:
                super.a();
                d0b d0bVar8 = this.a;
                d0bVar8.q = true;
                d0bVar8.J = false;
                d0bVar8.K = true;
                d0bVar8.H = true;
                d0bVar8.c();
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
