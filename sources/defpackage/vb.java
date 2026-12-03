package defpackage;

import android.content.Context;
public final class vb extends x0b {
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
                w0b w0bVar = this.a;
                w0bVar.q = true;
                w0bVar.J = false;
                w0bVar.K = true;
                w0bVar.H = true;
                w0bVar.c();
                return;
            case 1:
                super.a();
                w0b w0bVar2 = this.a;
                w0bVar2.q = true;
                w0bVar2.J = false;
                w0bVar2.K = true;
                w0bVar2.H = true;
                w0bVar2.c();
                return;
            case 2:
                w0b w0bVar3 = this.a;
                w0bVar3.q = true;
                w0bVar3.J = false;
                w0bVar3.H = true;
                w0bVar3.I = true;
                w0bVar3.k = pl.M(-14.0f);
                w0b w0bVar4 = this.a;
                w0bVar4.x = (short) 2000;
                w0bVar4.y = (short) 3000;
                w0bVar4.r = (byte) 16;
                w0bVar4.G = false;
                w0bVar4.N = 28;
                w0bVar4.P = wtb.Dk;
                w0bVar4.c();
                return;
            case 3:
                w0b w0bVar5 = new w0b(50);
                this.a = w0bVar5;
                w0bVar5.N = 100;
                w0bVar5.L = false;
                w0bVar5.G = false;
                w0bVar5.J = true;
                w0bVar5.H = true;
                w0bVar5.I = false;
                w0bVar5.r = (byte) 4;
                w0bVar5.w = 0.98f;
                w0bVar5.v = 0.98f;
                w0bVar5.u = 0.98f;
                w0bVar5.c();
                return;
            case 4:
                w0b w0bVar6 = this.a;
                w0bVar6.q = true;
                w0bVar6.J = false;
                w0bVar6.H = true;
                w0bVar6.I = true;
                w0bVar6.k = pl.M(-14.0f);
                w0b w0bVar7 = this.a;
                w0bVar7.x = (short) 2000;
                w0bVar7.y = (short) 3000;
                w0bVar7.r = (byte) 16;
                w0bVar7.G = false;
                w0bVar7.N = 28;
                w0bVar7.P = wtb.Dk;
                w0bVar7.c();
                return;
            default:
                super.a();
                w0b w0bVar8 = this.a;
                w0bVar8.q = true;
                w0bVar8.J = false;
                w0bVar8.K = true;
                w0bVar8.H = true;
                w0bVar8.c();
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
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pl.M(52.0f));
                return;
            case 3:
            default:
                super.onMeasure(i, i2);
                return;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pl.M(52.0f));
                return;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pl.M(52.0f));
                return;
        }
    }
}
