package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.Executor;
public final class pof extends vw9 {
    public final oof e;
    public final emf f;
    public final ia3 g;
    public volatile long h;
    public long i;
    public boolean j;

    public pof(Context context, qq4 qq4Var, n9f n9fVar, rfi rfiVar, List list, final ef3 ef3Var, wk2 wk2Var, tn7 tn7Var, i9b i9bVar, hm2 hm2Var, long j, boolean z, wd9 wd9Var, LogSessionId logSessionId) {
        super(qq4Var, tn7Var);
        jm2 jm2Var;
        bnf bnfVar;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        jm2 jm2Var2 = qq4Var.L;
        jm2Var2.getClass();
        if (Objects.equals(qq4Var.t, "image/jpeg_r") && jm2Var2.c == 2) {
            jm2Var = new jm2(6, 1, 7, null, -1, -1);
        } else {
            int i = jm2Var2.c;
            if (i != 2 && i != 10) {
                jm2Var = jm2Var2;
            } else {
                jm2Var = jm2.h;
            }
        }
        pq4 a = qq4Var.a();
        a.K = jm2Var;
        emf emfVar = new emf(wk2Var, new qq4(a), wd9Var, ((ms5) tn7Var.b.a).a(2), n9fVar, hm2Var, logSessionId);
        this.f = emfVar;
        this.g = new ia3(0, 0);
        if (emfVar.h == 2 && jm2.h(jm2Var2)) {
            jm2Var = jm2.h;
        }
        jm2 jm2Var3 = jm2Var;
        try {
            if (z) {
                bnfVar = new wm7(ef3Var);
            } else {
                bnfVar = new bnf(ef3Var) {
                    public final rmf a;

                    {
                        this.a = ef3Var;
                    }

                    @Override
                    public final dnf a(Context context2, jm2 jm2Var4, cnf cnfVar, Executor executor, long j2, boolean z2) {
                        return new mpa(context2, this.a, jm2Var4, cnfVar, executor, z2);
                    }
                };
            }
            oof oofVar = new oof(this, context, bnfVar, jm2Var3, rfiVar, list, i9bVar, j, true);
            this.e = oofVar;
            oofVar.a.f();
        } catch (kmf e) {
            throw b94.e(e);
        }
    }

    @Override
    public final pa5 j(tw3 tw3Var, qq4 qq4Var, int i) {
        try {
            oof oofVar = this.e;
            dnf dnfVar = oofVar.a;
            dnfVar.j(i);
            return new cmf(dnfVar, i, oofVar.e);
        } catch (kmf e) {
            throw b94.e(e);
        }
    }

    @Override
    public final ia3 k() {
        ByteBuffer byteBuffer;
        ia3 ia3Var = this.g;
        emf emfVar = this.f;
        MediaCodec.BufferInfo bufferInfo = null;
        if (emfVar.k != null) {
            byteBuffer = emfVar.k.d();
        } else {
            byteBuffer = null;
        }
        ia3Var.c = byteBuffer;
        if (this.g.c == null) {
            return null;
        }
        emf emfVar2 = this.f;
        if (emfVar2.k != null) {
            gb3 gb3Var = emfVar2.k;
            if (gb3Var.g(false)) {
                bufferInfo = gb3Var.a;
            }
        }
        bufferInfo.getClass();
        if (bufferInfo.presentationTimeUs == 0 && this.e.a.p() == this.j && this.h != -9223372036854775807L && bufferInfo.size > 0) {
            bufferInfo.presentationTimeUs = this.h;
        }
        ia3 ia3Var2 = this.g;
        ia3Var2.e = bufferInfo.presentationTimeUs;
        ia3Var2.setFlags(bufferInfo.flags);
        this.i = bufferInfo.presentationTimeUs;
        return this.g;
    }

    @Override
    public final qq4 l() {
        emf emfVar = this.f;
        if (emfVar.k == null) {
            return null;
        }
        gb3 gb3Var = emfVar.k;
        gb3Var.g(false);
        qq4 qq4Var = gb3Var.j;
        if (qq4Var != null && emfVar.l != 0) {
            pq4 a = qq4Var.a();
            a.F = emfVar.l;
            return new qq4(a);
        }
        return qq4Var;
    }

    @Override
    public final boolean m() {
        boolean z;
        boolean z2;
        emf emfVar = this.f;
        if (emfVar.k == null || !emfVar.k.e()) {
            oof oofVar = this.e;
            if (oofVar.d) {
                z2 = false;
            } else {
                if (oofVar.h.h != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                synchronized (oofVar.b) {
                    if (oofVar.f == 0 && z) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
            if (!z2) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void o() {
        this.e.a.release();
        emf emfVar = this.f;
        if (emfVar.k != null) {
            emfVar.k.i();
        }
        emfVar.m = true;
    }

    @Override
    public final void p() {
        boolean z;
        if (this.i == 0) {
            this.j = true;
        }
        emf emfVar = this.f;
        if (emfVar.k != null) {
            emfVar.k.j();
        }
        oof oofVar = this.e;
        if (!oofVar.d) {
            synchronized (oofVar.b) {
                if (oofVar.f > 0) {
                    z = true;
                } else {
                    z = false;
                }
                a7i.q(z);
                oofVar.f--;
            }
            oofVar.b();
        }
    }
}
