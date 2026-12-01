package defpackage;

import android.content.Context;
public final class ub extends d0b {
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
                c0b c0bVar = this.a;
                c0bVar.q = true;
                c0bVar.J = false;
                c0bVar.K = true;
                c0bVar.H = true;
                c0bVar.c();
                return;
            case 1:
                super.a();
                c0b c0bVar2 = this.a;
                c0bVar2.q = true;
                c0bVar2.J = false;
                c0bVar2.K = true;
                c0bVar2.H = true;
                c0bVar2.c();
                return;
            case 2:
                c0b c0bVar3 = this.a;
                c0bVar3.q = true;
                c0bVar3.J = false;
                c0bVar3.H = true;
                c0bVar3.I = true;
                c0bVar3.k = gl.M(-14.0f);
                c0b c0bVar4 = this.a;
                c0bVar4.x = (short) 2000;
                c0bVar4.y = (short) 3000;
                c0bVar4.r = (byte) 16;
                c0bVar4.G = false;
                c0bVar4.N = 28;
                c0bVar4.P = ctb.Dk;
                c0bVar4.c();
                return;
            case 3:
                c0b c0bVar5 = new c0b(50);
                this.a = c0bVar5;
                c0bVar5.N = 100;
                c0bVar5.L = false;
                c0bVar5.G = false;
                c0bVar5.J = true;
                c0bVar5.H = true;
                c0bVar5.I = false;
                c0bVar5.r = (byte) 4;
                c0bVar5.w = 0.98f;
                c0bVar5.v = 0.98f;
                c0bVar5.u = 0.98f;
                c0bVar5.c();
                return;
            case 4:
                c0b c0bVar6 = this.a;
                c0bVar6.q = true;
                c0bVar6.J = false;
                c0bVar6.H = true;
                c0bVar6.I = true;
                c0bVar6.k = gl.M(-14.0f);
                c0b c0bVar7 = this.a;
                c0bVar7.x = (short) 2000;
                c0bVar7.y = (short) 3000;
                c0bVar7.r = (byte) 16;
                c0bVar7.G = false;
                c0bVar7.N = 28;
                c0bVar7.P = ctb.Dk;
                c0bVar7.c();
                return;
            default:
                super.a();
                c0b c0bVar8 = this.a;
                c0bVar8.q = true;
                c0bVar8.J = false;
                c0bVar8.K = true;
                c0bVar8.H = true;
                c0bVar8.c();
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
