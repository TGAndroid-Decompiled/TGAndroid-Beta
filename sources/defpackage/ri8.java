package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
public final class ri8 extends FrameLayout {
    public final oze a;
    public final k61 b;
    public final kv3 c;
    public bof d;
    public long e;
    public float f;
    public vw4 h;
    public yjf n;
    public Runnable r;

    public ri8(Context context, wue wueVar, nn0 nn0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, wueVar);
        aVar.setBackButtonImage(2131231249);
        aVar.setTitle(rf6.M0(2131751128, null));
        aVar.L(-1, false);
        aVar.K(587202559, false);
        aVar.setActionBarMenuOnItemClick(new uv5(this, (byte) 27));
        addView(aVar, g2i.e(-1, -2, 55));
        oze ozeVar = new oze(context, null, null, wueVar, nn0Var);
        this.a = ozeVar;
        ozeVar.b1 = true;
        addView(ozeVar, g2i.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        k61 k61Var = new k61(wueVar, context, true);
        this.b = k61Var;
        k61Var.i(rf6.M0(2131751129, null), false, true);
        k61Var.f();
        addView(k61Var, g2i.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        kv3 kv3Var = new kv3(context, rf6.M0(2131751130, null));
        this.c = kv3Var;
        kv3Var.setOnClickListener(new v05(this, context, wueVar, (byte) 16));
        addView(kv3Var, g2i.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        ozeVar.setDelegate(new oj3(this));
    }

    public final void a(ds6 ds6Var, bof bofVar, wue wueVar) {
        int i;
        k61 k61Var = this.b;
        k61Var.a = wueVar;
        k61Var.I = false;
        k61Var.updateColors();
        int i2 = ds6Var.F;
        if (i2 > 0 && (i = ds6Var.G) > 0) {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        } else {
            this.f = 1.39f;
        }
        this.d = bofVar;
        long j = ds6Var.d;
        if (j >= 0) {
            this.e = j;
            bofVar.p0(j, false);
        } else {
            this.e = bofVar.S();
        }
        String path = bofVar.J.getPath();
        long U = bofVar.U();
        e84 e84Var = bofVar.d;
        e84Var.B1();
        this.a.u(false, path, U, e84Var.b0);
        long U2 = bofVar.U();
        float max = 2.8f / ((float) Math.max(60L, U2));
        float max2 = (1.0f - max) * (((float) this.e) / ((float) Math.max(1L, bofVar.U())));
        oze ozeVar = this.a;
        ozeVar.setVideoLeft(max2);
        ozeVar.setVideoRight(max2 + max);
        ozeVar.d1 = 0L;
        ozeVar.e1 = U2;
        ize izeVar = ozeVar.h;
        if (izeVar != null) {
            izeVar.a(true);
        }
        ozeVar.p();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(yjf yjfVar) {
        this.n = yjfVar;
    }
}
