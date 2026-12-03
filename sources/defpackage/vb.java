package defpackage;

import android.content.Context;
public final class vb extends w0b {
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
                v0b v0bVar = this.a;
                v0bVar.q = true;
                v0bVar.J = false;
                v0bVar.K = true;
                v0bVar.H = true;
                v0bVar.c();
                return;
            case 1:
                super.a();
                v0b v0bVar2 = this.a;
                v0bVar2.q = true;
                v0bVar2.J = false;
                v0bVar2.K = true;
                v0bVar2.H = true;
                v0bVar2.c();
                return;
            case 2:
                v0b v0bVar3 = this.a;
                v0bVar3.q = true;
                v0bVar3.J = false;
                v0bVar3.H = true;
                v0bVar3.I = true;
                v0bVar3.k = ol.M(-14.0f);
                v0b v0bVar4 = this.a;
                v0bVar4.x = (short) 2000;
                v0bVar4.y = (short) 3000;
                v0bVar4.r = (byte) 16;
                v0bVar4.G = false;
                v0bVar4.N = 28;
                v0bVar4.P = wtb.Dk;
                v0bVar4.c();
                return;
            case 3:
                v0b v0bVar5 = new v0b(50);
                this.a = v0bVar5;
                v0bVar5.N = 100;
                v0bVar5.L = false;
                v0bVar5.G = false;
                v0bVar5.J = true;
                v0bVar5.H = true;
                v0bVar5.I = false;
                v0bVar5.r = (byte) 4;
                v0bVar5.w = 0.98f;
                v0bVar5.v = 0.98f;
                v0bVar5.u = 0.98f;
                v0bVar5.c();
                return;
            case 4:
                v0b v0bVar6 = this.a;
                v0bVar6.q = true;
                v0bVar6.J = false;
                v0bVar6.H = true;
                v0bVar6.I = true;
                v0bVar6.k = ol.M(-14.0f);
                v0b v0bVar7 = this.a;
                v0bVar7.x = (short) 2000;
                v0bVar7.y = (short) 3000;
                v0bVar7.r = (byte) 16;
                v0bVar7.G = false;
                v0bVar7.N = 28;
                v0bVar7.P = wtb.Dk;
                v0bVar7.c();
                return;
            default:
                super.a();
                v0b v0bVar8 = this.a;
                v0bVar8.q = true;
                v0bVar8.J = false;
                v0bVar8.K = true;
                v0bVar8.H = true;
                v0bVar8.c();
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
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - ol.M(52.0f));
                return;
            case 3:
            default:
                super.onMeasure(i, i2);
                return;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - ol.M(52.0f));
                return;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - ol.M(52.0f));
                return;
        }
    }
}
