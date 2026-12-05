package defpackage;

import android.content.Context;
public final class vb extends k2b {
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
                j2b j2bVar = this.a;
                j2bVar.q = true;
                j2bVar.J = false;
                j2bVar.K = true;
                j2bVar.H = true;
                j2bVar.c();
                return;
            case 1:
                super.a();
                j2b j2bVar2 = this.a;
                j2bVar2.q = true;
                j2bVar2.J = false;
                j2bVar2.K = true;
                j2bVar2.H = true;
                j2bVar2.c();
                return;
            case 2:
                j2b j2bVar3 = this.a;
                j2bVar3.q = true;
                j2bVar3.J = false;
                j2bVar3.H = true;
                j2bVar3.I = true;
                j2bVar3.k = pl.M(-14.0f);
                j2b j2bVar4 = this.a;
                j2bVar4.x = (short) 2000;
                j2bVar4.y = (short) 3000;
                j2bVar4.r = (byte) 16;
                j2bVar4.G = false;
                j2bVar4.N = 28;
                j2bVar4.P = lvb.Dk;
                j2bVar4.c();
                return;
            case 3:
                j2b j2bVar5 = new j2b(50);
                this.a = j2bVar5;
                j2bVar5.N = 100;
                j2bVar5.L = false;
                j2bVar5.G = false;
                j2bVar5.J = true;
                j2bVar5.H = true;
                j2bVar5.I = false;
                j2bVar5.r = (byte) 4;
                j2bVar5.w = 0.98f;
                j2bVar5.v = 0.98f;
                j2bVar5.u = 0.98f;
                j2bVar5.c();
                return;
            case 4:
                j2b j2bVar6 = this.a;
                j2bVar6.q = true;
                j2bVar6.J = false;
                j2bVar6.H = true;
                j2bVar6.I = true;
                j2bVar6.k = pl.M(-14.0f);
                j2b j2bVar7 = this.a;
                j2bVar7.x = (short) 2000;
                j2bVar7.y = (short) 3000;
                j2bVar7.r = (byte) 16;
                j2bVar7.G = false;
                j2bVar7.N = 28;
                j2bVar7.P = lvb.Dk;
                j2bVar7.c();
                return;
            default:
                super.a();
                j2b j2bVar8 = this.a;
                j2bVar8.q = true;
                j2bVar8.J = false;
                j2bVar8.K = true;
                j2bVar8.H = true;
                j2bVar8.c();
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
