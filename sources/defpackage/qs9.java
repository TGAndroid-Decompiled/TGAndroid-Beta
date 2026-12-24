package defpackage;

import android.content.Context;
import android.opengl.GLES20;
import java.io.IOException;
import java.util.ArrayDeque;
public final class qs9 extends aj0 {
    public final bh0 h;
    public final rcc[] i;
    public int j;

    public qs9(Context context, boolean z) {
        super(2, z);
        try {
            bh0 bh0Var = new bh0(context, 2131624343, 2131624038);
            this.h = bh0Var;
            float[] g = q2e.g();
            bh0Var.h("uTexTransformationMatrix", g);
            bh0Var.h("uTransformationMatrix", g);
            bh0Var.h("uRgbMatrix", g);
            bh0Var.f("aFramePosition", q2e.r());
            this.i = new rcc[2];
        } catch (IOException | w95 e) {
            throw v0d.a(e, -9223372036854775807L);
        }
    }

    @Override
    public final void c(n95 n95Var, u95 u95Var, long j) {
        boolean z;
        u95 u95Var2;
        if (this.j < 2) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        super.c(n95Var, u95Var, j);
        int i = this.j;
        this.j = i + 1;
        ArrayDeque arrayDeque = this.a.b;
        if (arrayDeque.isEmpty()) {
            u95Var2 = null;
        } else {
            u95Var2 = (u95) arrayDeque.getLast();
        }
        u95Var2.getClass();
        this.i[i] = new rcc(u95Var2, j);
    }

    @Override
    public final void flush() {
        this.j = 0;
        super.flush();
    }

    @Override
    public final void h(int i, long j) {
        bh0 bh0Var = this.h;
        try {
            GLES20.glUseProgram(bh0Var.a);
            q2e.d();
            bh0Var.j(i, 0, "uTexSampler");
            bh0Var.b();
            GLES20.glDrawArrays(5, 0, 4);
        } catch (w95 e) {
            throw v0d.a(e, -9223372036854775807L);
        }
    }

    public final void j(long j) {
        int i = this.j;
        if (i >= 2) {
            rcc[] rccVarArr = this.i;
            rcc rccVar = rccVarArr[1];
            if (j >= rccVar.b) {
                rcc rccVar2 = rccVarArr[0];
                rccVarArr[0] = rccVar;
                this.j = i - 1;
                super.d(rccVar2.a);
            }
        }
    }

    public final void k() {
        for (int i = 0; i < this.j; i++) {
            super.d(this.i[i].a);
        }
        this.j = 0;
    }

    @Override
    public final void release() {
        try {
            this.a.b();
            try {
                this.h.c();
            } catch (w95 e) {
                throw new v0d(e);
            }
        } catch (w95 e2) {
            throw new v0d(e2);
        }
    }

    @Override
    public final void d(u95 u95Var) {
    }
}
