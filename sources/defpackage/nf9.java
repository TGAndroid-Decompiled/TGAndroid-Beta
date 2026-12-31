package defpackage;

import android.content.Context;
import android.opengl.GLES20;
import java.io.IOException;
import java.util.ArrayDeque;
public final class nf9 extends yh0 {
    public final zf0 h;
    public final uye[] i;
    public int j;

    public nf9(Context context, boolean z) {
        super(2, z);
        try {
            zf0 zf0Var = new zf0(context, 2131624343, 2131624038);
            this.h = zf0Var;
            float[] g = wng.g();
            zf0Var.h("uTexTransformationMatrix", g);
            zf0Var.h("uTransformationMatrix", g);
            zf0Var.h("uRgbMatrix", g);
            zf0Var.f("aFramePosition", wng.r());
            this.i = new uye[2];
        } catch (IOException | v25 e) {
            throw kmf.a(e, -9223372036854775807L);
        }
    }

    @Override
    public final void c(m25 m25Var, t25 t25Var, long j) {
        boolean z;
        t25 t25Var2;
        if (this.j < 2) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        super.c(m25Var, t25Var, j);
        int i = this.j;
        this.j = i + 1;
        ArrayDeque arrayDeque = this.a.b;
        if (arrayDeque.isEmpty()) {
            t25Var2 = null;
        } else {
            t25Var2 = (t25) arrayDeque.getLast();
        }
        t25Var2.getClass();
        this.i[i] = new uye(t25Var2, j);
    }

    @Override
    public final void flush() {
        this.j = 0;
        super.flush();
    }

    @Override
    public final void h(int i, long j) {
        zf0 zf0Var = this.h;
        try {
            GLES20.glUseProgram(zf0Var.a);
            wng.d();
            zf0Var.j(i, 0, "uTexSampler");
            zf0Var.b();
            GLES20.glDrawArrays(5, 0, 4);
        } catch (v25 e) {
            throw kmf.a(e, -9223372036854775807L);
        }
    }

    public final void j(long j) {
        int i = this.j;
        if (i >= 2) {
            uye[] uyeVarArr = this.i;
            uye uyeVar = uyeVarArr[1];
            if (j >= uyeVar.b) {
                uye uyeVar2 = uyeVarArr[0];
                uyeVarArr[0] = uyeVar;
                this.j = i - 1;
                super.d(uyeVar2.a);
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
            } catch (v25 e) {
                throw new kmf(e);
            }
        } catch (v25 e2) {
            throw new kmf(e2);
        }
    }

    @Override
    public final void d(t25 t25Var) {
    }
}
