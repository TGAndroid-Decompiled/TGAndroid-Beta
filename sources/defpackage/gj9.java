package defpackage;

import android.content.Context;
import android.opengl.GLES20;
import java.io.IOException;
import java.util.ArrayDeque;
public final class gj9 extends ei0 {
    public final fg0 h;
    public final xme[] i;
    public int j;

    public gj9(Context context, boolean z) {
        super(2, z);
        try {
            fg0 fg0Var = new fg0(context, 2131624343, 2131624038);
            this.h = fg0Var;
            float[] g = ncg.g();
            fg0Var.h("uTexTransformationMatrix", g);
            fg0Var.h("uTransformationMatrix", g);
            fg0Var.h("uRgbMatrix", g);
            fg0Var.f("aFramePosition", ncg.r());
            this.i = new xme[2];
        } catch (IOException | o55 e) {
            throw laf.a(e, -9223372036854775807L);
        }
    }

    @Override
    public final void c(f55 f55Var, m55 m55Var, long j) {
        boolean z;
        m55 m55Var2;
        if (this.j < 2) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        super.c(f55Var, m55Var, j);
        int i = this.j;
        this.j = i + 1;
        ArrayDeque arrayDeque = this.a.b;
        if (arrayDeque.isEmpty()) {
            m55Var2 = null;
        } else {
            m55Var2 = (m55) arrayDeque.getLast();
        }
        m55Var2.getClass();
        this.i[i] = new xme(m55Var2, j);
    }

    @Override
    public final void flush() {
        this.j = 0;
        super.flush();
    }

    @Override
    public final void h(int i, long j) {
        fg0 fg0Var = this.h;
        try {
            GLES20.glUseProgram(fg0Var.a);
            ncg.d();
            fg0Var.j(i, 0, "uTexSampler");
            fg0Var.b();
            GLES20.glDrawArrays(5, 0, 4);
        } catch (o55 e) {
            throw laf.a(e, -9223372036854775807L);
        }
    }

    public final void j(long j) {
        int i = this.j;
        if (i >= 2) {
            xme[] xmeVarArr = this.i;
            xme xmeVar = xmeVarArr[1];
            if (j >= xmeVar.b) {
                xme xmeVar2 = xmeVarArr[0];
                xmeVarArr[0] = xmeVar;
                this.j = i - 1;
                super.d(xmeVar2.a);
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
            } catch (o55 e) {
                throw new laf(e);
            }
        } catch (o55 e2) {
            throw new laf(e2);
        }
    }

    @Override
    public final void d(m55 m55Var) {
    }
}
