package defpackage;

import android.content.Context;
public final class ub extends a0b {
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
                zza zzaVar = this.a;
                zzaVar.q = true;
                zzaVar.J = false;
                zzaVar.K = true;
                zzaVar.H = true;
                zzaVar.c();
                return;
            case 1:
                super.a();
                zza zzaVar2 = this.a;
                zzaVar2.q = true;
                zzaVar2.J = false;
                zzaVar2.K = true;
                zzaVar2.H = true;
                zzaVar2.c();
                return;
            case 2:
                zza zzaVar3 = this.a;
                zzaVar3.q = true;
                zzaVar3.J = false;
                zzaVar3.H = true;
                zzaVar3.I = true;
                zzaVar3.k = gl.M(-14.0f);
                zza zzaVar4 = this.a;
                zzaVar4.x = (short) 2000;
                zzaVar4.y = (short) 3000;
                zzaVar4.r = (byte) 16;
                zzaVar4.G = false;
                zzaVar4.N = 28;
                zzaVar4.P = zsb.Dk;
                zzaVar4.c();
                return;
            case 3:
                zza zzaVar5 = new zza(50);
                this.a = zzaVar5;
                zzaVar5.N = 100;
                zzaVar5.L = false;
                zzaVar5.G = false;
                zzaVar5.J = true;
                zzaVar5.H = true;
                zzaVar5.I = false;
                zzaVar5.r = (byte) 4;
                zzaVar5.w = 0.98f;
                zzaVar5.v = 0.98f;
                zzaVar5.u = 0.98f;
                zzaVar5.c();
                return;
            case 4:
                zza zzaVar6 = this.a;
                zzaVar6.q = true;
                zzaVar6.J = false;
                zzaVar6.H = true;
                zzaVar6.I = true;
                zzaVar6.k = gl.M(-14.0f);
                zza zzaVar7 = this.a;
                zzaVar7.x = (short) 2000;
                zzaVar7.y = (short) 3000;
                zzaVar7.r = (byte) 16;
                zzaVar7.G = false;
                zzaVar7.N = 28;
                zzaVar7.P = zsb.Dk;
                zzaVar7.c();
                return;
            default:
                super.a();
                zza zzaVar8 = this.a;
                zzaVar8.q = true;
                zzaVar8.J = false;
                zzaVar8.K = true;
                zzaVar8.H = true;
                zzaVar8.c();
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
