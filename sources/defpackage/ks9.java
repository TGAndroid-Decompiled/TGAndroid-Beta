package defpackage;

import android.content.Context;
import android.opengl.GLES20;
import java.io.IOException;
import java.util.ArrayDeque;
public final class ks9 extends xi0 {
    public final yg0 h;
    public final vvd[] i;
    public int j;

    public ks9(Context context, boolean z) {
        super(2, z);
        try {
            yg0 yg0Var = new yg0(context, 2131624343, 2131624038);
            this.h = yg0Var;
            float[] g = ylf.g();
            yg0Var.h("uTexTransformationMatrix", g);
            yg0Var.h("uTransformationMatrix", g);
            yg0Var.h("uRgbMatrix", g);
            yg0Var.f("aFramePosition", ylf.r());
            this.i = new vvd[2];
        } catch (IOException | q95 e) {
            throw ake.a(e, -9223372036854775807L);
        }
    }

    @Override
    public final void c(h95 h95Var, o95 o95Var, long j) {
        boolean z;
        o95 o95Var2;
        if (this.j < 2) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        super.c(h95Var, o95Var, j);
        int i = this.j;
        this.j = i + 1;
        ArrayDeque arrayDeque = this.a.b;
        if (arrayDeque.isEmpty()) {
            o95Var2 = null;
        } else {
            o95Var2 = (o95) arrayDeque.getLast();
        }
        o95Var2.getClass();
        this.i[i] = new vvd(o95Var2, j);
    }

    @Override
    public final void flush() {
        this.j = 0;
        super.flush();
    }

    @Override
    public final void h(int i, long j) {
        yg0 yg0Var = this.h;
        try {
            GLES20.glUseProgram(yg0Var.a);
            ylf.d();
            yg0Var.j(i, 0, "uTexSampler");
            yg0Var.b();
            GLES20.glDrawArrays(5, 0, 4);
        } catch (q95 e) {
            throw ake.a(e, -9223372036854775807L);
        }
    }

    public final void j(long j) {
        int i = this.j;
        if (i >= 2) {
            vvd[] vvdVarArr = this.i;
            vvd vvdVar = vvdVarArr[1];
            if (j >= vvdVar.b) {
                vvd vvdVar2 = vvdVarArr[0];
                vvdVarArr[0] = vvdVar;
                this.j = i - 1;
                super.d(vvdVar2.a);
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
            } catch (q95 e) {
                throw new ake(e);
            }
        } catch (q95 e2) {
            throw new ake(e2);
        }
    }

    @Override
    public final void d(o95 o95Var) {
    }
}
