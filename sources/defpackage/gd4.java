package defpackage;

import android.content.Context;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class gd4 implements xw8 {
    public final byte a;
    public final Object b;
    public final Object c;

    public gd4(ab7 ab7Var, kx8 kx8Var) {
        this.a = (byte) 2;
        this.b = new WeakReference(ab7Var);
        this.c = new WeakReference(kx8Var);
    }

    @Override
    public final void A(g6e g6eVar) {
        byte b = this.a;
        Object obj = this.c;
        boolean z = false;
        switch (b) {
            case 0:
                kb0 kb0Var = (kb0) obj;
                kz kzVar = (kz) this.b;
                try {
                    ?? a = g6eVar.a(1);
                    int i = a;
                    if (g6eVar.a(2)) {
                        i = a + 1;
                    }
                    for (int i2 = 0; i2 < g6eVar.a.size(); i2++) {
                        int i3 = ((f6e) g6eVar.a.get(i2)).b.c;
                        if (i3 != 1 && i3 != 2) {
                            g19.q(i3, "Unsupported track type: ", "ExoPlayerAssetLoader");
                        }
                    }
                    if (i > 0) {
                        kzVar.c(i);
                        ((td4) kb0Var.f).V(true);
                        return;
                    }
                    String str = "The asset loader has no audio or video track to output.";
                    String a2 = x9h.a((Context) kb0Var.c, ((l14) kb0Var.d).a);
                    if (a2 != null && vt7.k(a2)) {
                        z = true;
                    }
                    if (z) {
                        str = "The asset loader has no audio or video track to output. Try setting an image duration on input image MediaItems.";
                    }
                    kzVar.a(qe4.a(1001, new IllegalStateException(str)));
                    return;
                } catch (RuntimeException e) {
                    kzVar.a(qe4.a(1000, e));
                    return;
                }
            case 1:
                return;
            default:
                ab7 a3 = a();
                if (a3 != null) {
                    a3.t();
                    if (((kx8) ((WeakReference) obj).get()) != null) {
                        a3.s = a3.s.a(g6eVar);
                        a3.c.a(true, false);
                        a3.d(new po6(g6eVar, (byte) 19));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void B(int i, yw8 yw8Var, yw8 yw8Var2) {
        e6e e6eVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                q17 q17Var = (q17) obj;
                if (i == 1) {
                    long j = q17Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        q17Var.c(j, yw8Var.f);
                    }
                    if (((td4) this.b).g()) {
                        j2 = yw8Var2.f;
                    }
                    q17Var.c = j2;
                    an.r(q17Var.e);
                    return;
                }
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    if (((kx8) ((WeakReference) obj).get()) != null) {
                        gx8 gx8Var = a.s;
                        cd4 cd4Var = gx8Var.a;
                        int i2 = gx8Var.b;
                        rsa rsaVar = gx8Var.c;
                        jw8 jw8Var = gx8Var.g;
                        int i3 = gx8Var.h;
                        boolean z2 = gx8Var.i;
                        awd awdVar = gx8Var.j;
                        int i4 = gx8Var.k;
                        rme rmeVar = gx8Var.l;
                        t67 t67Var = gx8Var.m;
                        float f = gx8Var.n;
                        float f2 = gx8Var.o;
                        int i5 = gx8Var.p;
                        c20 c20Var = gx8Var.q;
                        g93 g93Var = gx8Var.r;
                        el3 el3Var = gx8Var.s;
                        int i6 = gx8Var.t;
                        boolean z3 = gx8Var.u;
                        boolean z4 = gx8Var.v;
                        int i7 = gx8Var.w;
                        boolean z5 = gx8Var.x;
                        boolean z6 = gx8Var.y;
                        int i8 = gx8Var.z;
                        int i9 = gx8Var.A;
                        t67 t67Var2 = gx8Var.B;
                        long j3 = gx8Var.C;
                        long j4 = gx8Var.D;
                        long j5 = gx8Var.E;
                        g6e g6eVar = gx8Var.F;
                        e6e e6eVar2 = gx8Var.G;
                        try {
                            if (!awdVar.p()) {
                                e6eVar = e6eVar2;
                                if (rsaVar.a.b >= awdVar.o()) {
                                    z = false;
                                    i4h.q(z);
                                    a.s = new gx8(cd4Var, i2, rsaVar, yw8Var, yw8Var2, i, jw8Var, i3, z2, rmeVar, awdVar, i4, t67Var, f, f2, c20Var, i5, g93Var, el3Var, i6, z3, z4, i7, i8, i9, z5, z6, t67Var2, j3, j4, j5, g6eVar, e6eVar);
                                    a.c.a(true, true);
                                    sb7 sb7Var = (sb7) a.h.l.e;
                                    ab7 ab7Var = sb7Var.j;
                                    ab7Var.t();
                                    sb7Var.q0(ab7Var.t);
                                    return;
                                }
                            } else {
                                e6eVar = e6eVar2;
                            }
                            sb7 sb7Var2 = (sb7) a.h.l.e;
                            ab7 ab7Var2 = sb7Var2.j;
                            ab7Var2.t();
                            sb7Var2.q0(ab7Var2.t);
                            return;
                        } catch (RemoteException e) {
                            rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        i4h.q(z);
                        a.s = new gx8(cd4Var, i2, rsaVar, yw8Var, yw8Var2, i, jw8Var, i3, z2, rmeVar, awdVar, i4, t67Var, f, f2, c20Var, i5, g93Var, el3Var, i6, z3, z4, i7, i8, i9, z5, z6, t67Var2, j3, j4, j5, g6eVar, e6eVar);
                        a.c.a(true, true);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    @Override
    public final void C(t67 t67Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    if (((kx8) ((WeakReference) this.c).get()) != null) {
                        gx8 gx8Var = a.s;
                        cd4 cd4Var = gx8Var.a;
                        int i = gx8Var.b;
                        rsa rsaVar = gx8Var.c;
                        yw8 yw8Var = gx8Var.d;
                        yw8 yw8Var2 = gx8Var.e;
                        int i2 = gx8Var.f;
                        jw8 jw8Var = gx8Var.g;
                        int i3 = gx8Var.h;
                        boolean z2 = gx8Var.i;
                        awd awdVar = gx8Var.j;
                        int i4 = gx8Var.k;
                        rme rmeVar = gx8Var.l;
                        t67 t67Var2 = gx8Var.m;
                        float f = gx8Var.n;
                        float f2 = gx8Var.o;
                        int i5 = gx8Var.p;
                        c20 c20Var = gx8Var.q;
                        g93 g93Var = gx8Var.r;
                        el3 el3Var = gx8Var.s;
                        int i6 = gx8Var.t;
                        boolean z3 = gx8Var.u;
                        boolean z4 = gx8Var.v;
                        int i7 = gx8Var.w;
                        boolean z5 = gx8Var.x;
                        boolean z6 = gx8Var.y;
                        int i8 = gx8Var.z;
                        int i9 = gx8Var.A;
                        long j = gx8Var.C;
                        long j2 = gx8Var.D;
                        long j3 = gx8Var.E;
                        g6e g6eVar = gx8Var.F;
                        e6e e6eVar = gx8Var.G;
                        if (!awdVar.p() && rsaVar.a.b >= awdVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        i4h.q(z);
                        a.s = new gx8(cd4Var, i, rsaVar, yw8Var, yw8Var2, i2, jw8Var, i3, z2, rmeVar, awdVar, i4, t67Var2, f, f2, c20Var, i5, g93Var, el3Var, i6, z3, z4, i7, i8, i9, z5, z6, t67Var, j, j2, j3, g6eVar, e6eVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.v();
                            return;
                        } catch (RemoteException e) {
                            rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void D(t67 t67Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    gx8 gx8Var = a.s;
                    cd4 cd4Var = gx8Var.a;
                    int i = gx8Var.b;
                    rsa rsaVar = gx8Var.c;
                    yw8 yw8Var = gx8Var.d;
                    yw8 yw8Var2 = gx8Var.e;
                    int i2 = gx8Var.f;
                    jw8 jw8Var = gx8Var.g;
                    int i3 = gx8Var.h;
                    boolean z2 = gx8Var.i;
                    awd awdVar = gx8Var.j;
                    int i4 = gx8Var.k;
                    rme rmeVar = gx8Var.l;
                    float f = gx8Var.n;
                    float f2 = gx8Var.o;
                    int i5 = gx8Var.p;
                    c20 c20Var = gx8Var.q;
                    g93 g93Var = gx8Var.r;
                    el3 el3Var = gx8Var.s;
                    int i6 = gx8Var.t;
                    boolean z3 = gx8Var.u;
                    boolean z4 = gx8Var.v;
                    int i7 = gx8Var.w;
                    boolean z5 = gx8Var.x;
                    boolean z6 = gx8Var.y;
                    int i8 = gx8Var.z;
                    int i9 = gx8Var.A;
                    t67 t67Var2 = gx8Var.B;
                    long j = gx8Var.C;
                    long j2 = gx8Var.D;
                    long j3 = gx8Var.E;
                    g6e g6eVar = gx8Var.F;
                    e6e e6eVar = gx8Var.G;
                    if (!awdVar.p() && rsaVar.a.b >= awdVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    i4h.q(z);
                    a.s = new gx8(cd4Var, i, rsaVar, yw8Var, yw8Var2, i2, jw8Var, i3, z2, rmeVar, awdVar, i4, t67Var, f, f2, c20Var, i5, g93Var, el3Var, i6, z3, z4, i7, i8, i9, z5, z6, t67Var2, j, j2, j3, g6eVar, e6eVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.q(t67Var);
                        return;
                    } catch (RemoteException e) {
                        rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void E(awd awdVar, int i) {
        boolean z;
        byte b;
        yw8 yw8Var;
        g6e g6eVar;
        boolean z2;
        byte b2 = this.a;
        Object obj = this.c;
        switch (b2) {
            case 0:
                kz kzVar = (kz) this.b;
                kb0 kb0Var = (kb0) obj;
                try {
                    zvd zvdVar = new zvd();
                    awdVar.n(0, zvdVar);
                    if (!zvdVar.j) {
                        if (kb0Var.a == 1) {
                            long j = zvdVar.l;
                            kb0Var.b = j;
                            if (j > 0 && j != -9223372036854775807L) {
                                b = 2;
                            } else {
                                b = 3;
                            }
                            kb0Var.a = b;
                            kzVar.f(j);
                        } else {
                            long j2 = kb0Var.b;
                            if (j2 != -9223372036854775807L) {
                                if (Math.abs(j2 - zvdVar.l) <= 20000) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                i4h.r(z, "Unexpected duration change: old=%s, new=%s", kb0Var.b, zvdVar.l);
                            }
                        }
                    }
                    return;
                } catch (RuntimeException e) {
                    kzVar.a(qe4.a(1000, e));
                    return;
                }
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    kx8 kx8Var = (kx8) ((WeakReference) obj).get();
                    if (kx8Var != null) {
                        rsa R0 = kx8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            gx8 gx8Var = a.s;
                            cd4 cd4Var = gx8Var.a;
                            int i2 = gx8Var.b;
                            rsa rsaVar = gx8Var.c;
                            int i3 = gx8Var.f;
                            jw8 jw8Var = gx8Var.g;
                            int i4 = gx8Var.h;
                            boolean z3 = gx8Var.i;
                            awd awdVar2 = gx8Var.j;
                            int i5 = gx8Var.k;
                            rme rmeVar = gx8Var.l;
                            t67 t67Var = gx8Var.m;
                            float f = gx8Var.n;
                            float f2 = gx8Var.o;
                            int i6 = gx8Var.p;
                            c20 c20Var = gx8Var.q;
                            g93 g93Var = gx8Var.r;
                            el3 el3Var = gx8Var.s;
                            int i7 = gx8Var.t;
                            boolean z4 = gx8Var.u;
                            boolean z5 = gx8Var.v;
                            int i8 = gx8Var.w;
                            boolean z6 = gx8Var.x;
                            boolean z7 = gx8Var.y;
                            int i9 = gx8Var.z;
                            int i10 = gx8Var.A;
                            t67 t67Var2 = gx8Var.B;
                            long j3 = gx8Var.C;
                            long j4 = gx8Var.D;
                            long j5 = gx8Var.E;
                            g6e g6eVar2 = gx8Var.F;
                            e6e e6eVar = gx8Var.G;
                            yw8 yw8Var2 = gx8Var.e;
                            yw8 yw8Var3 = R0.a;
                            if (!awdVar2.p()) {
                                yw8Var = yw8Var2;
                                g6eVar = g6eVar2;
                                if (rsaVar.a.b >= awdVar2.o()) {
                                    z2 = false;
                                    i4h.q(z2);
                                    a.s = new gx8(cd4Var, i2, rsaVar, yw8Var, yw8Var3, i3, jw8Var, i4, z3, rmeVar, awdVar2, i5, t67Var, f, f2, c20Var, i6, g93Var, el3Var, i7, z4, z5, i8, i9, i10, z6, z7, t67Var2, j3, j4, j5, g6eVar, e6eVar);
                                }
                            } else {
                                yw8Var = yw8Var2;
                                g6eVar = g6eVar2;
                            }
                            z2 = true;
                            i4h.q(z2);
                            a.s = new gx8(cd4Var, i2, rsaVar, yw8Var, yw8Var3, i3, jw8Var, i4, z3, rmeVar, awdVar2, i5, t67Var, f, f2, c20Var, i6, g93Var, el3Var, i7, z4, z5, i8, i9, i10, z6, z7, t67Var2, j3, j4, j5, g6eVar, e6eVar);
                        }
                        a.s = a.s.c(awdVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.t(awdVar);
                            return;
                        } catch (RemoteException e2) {
                            rmf.e("MediaSessionImpl", "Exception in using media1 API", e2);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void F(cd4 cd4Var) {
        byte b = this.a;
    }

    @Override
    public final void G(cd4 cd4Var) {
        String str;
        e6e e6eVar;
        boolean z;
        switch (this.a) {
            case 0:
                Throwable cause = cd4Var.getCause();
                if ((cause instanceof ee4) && ((ee4) cause).a == 1) {
                    rmf.e("ExoPlayerAssetLoader", "Releasing the player timed out.", cd4Var);
                    return;
                }
                sq9 sq9Var = qe4.b;
                int i = cd4Var.a;
                if (i != -100) {
                    if (i != -6) {
                        if (i != -4) {
                            if (i != -3) {
                                if (i != -2) {
                                    if (i != 7000) {
                                        if (i != 7001) {
                                            switch (i) {
                                                case -110:
                                                    str = "ERROR_CODE_CONTENT_ALREADY_PLAYING";
                                                    break;
                                                case -109:
                                                    str = "ERROR_CODE_END_OF_PLAYLIST";
                                                    break;
                                                case -108:
                                                    str = "ERROR_CODE_SETUP_REQUIRED";
                                                    break;
                                                case -107:
                                                    str = "ERROR_CODE_SKIP_LIMIT_REACHED";
                                                    break;
                                                case -106:
                                                    str = "ERROR_CODE_NOT_AVAILABLE_IN_REGION";
                                                    break;
                                                case -105:
                                                    str = "ERROR_CODE_PARENTAL_CONTROL_RESTRICTED";
                                                    break;
                                                case -104:
                                                    str = "ERROR_CODE_CONCURRENT_STREAM_LIMIT";
                                                    break;
                                                case -103:
                                                    str = "ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED";
                                                    break;
                                                case -102:
                                                    str = "ERROR_CODE_AUTHENTICATION_EXPIRED";
                                                    break;
                                                default:
                                                    switch (i) {
                                                        case 1000:
                                                            str = "ERROR_CODE_UNSPECIFIED";
                                                            break;
                                                        case 1001:
                                                            str = "ERROR_CODE_REMOTE_ERROR";
                                                            break;
                                                        case 1002:
                                                            str = "ERROR_CODE_BEHIND_LIVE_WINDOW";
                                                            break;
                                                        case 1003:
                                                            str = "ERROR_CODE_TIMEOUT";
                                                            break;
                                                        case 1004:
                                                            str = "ERROR_CODE_FAILED_RUNTIME_CHECK";
                                                            break;
                                                        default:
                                                            switch (i) {
                                                                case 2000:
                                                                    str = "ERROR_CODE_IO_UNSPECIFIED";
                                                                    break;
                                                                case 2001:
                                                                    str = "ERROR_CODE_IO_NETWORK_CONNECTION_FAILED";
                                                                    break;
                                                                case 2002:
                                                                    str = "ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT";
                                                                    break;
                                                                case 2003:
                                                                    str = "ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE";
                                                                    break;
                                                                case 2004:
                                                                    str = "ERROR_CODE_IO_BAD_HTTP_STATUS";
                                                                    break;
                                                                case 2005:
                                                                    str = "ERROR_CODE_IO_FILE_NOT_FOUND";
                                                                    break;
                                                                case 2006:
                                                                    str = "ERROR_CODE_IO_NO_PERMISSION";
                                                                    break;
                                                                case 2007:
                                                                    str = "ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED";
                                                                    break;
                                                                case 2008:
                                                                    str = "ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE";
                                                                    break;
                                                                default:
                                                                    switch (i) {
                                                                        case 3001:
                                                                            str = "ERROR_CODE_PARSING_CONTAINER_MALFORMED";
                                                                            break;
                                                                        case 3002:
                                                                            str = "ERROR_CODE_PARSING_MANIFEST_MALFORMED";
                                                                            break;
                                                                        case 3003:
                                                                            str = "ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED";
                                                                            break;
                                                                        case 3004:
                                                                            str = "ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED";
                                                                            break;
                                                                        default:
                                                                            switch (i) {
                                                                                case 4001:
                                                                                    str = "ERROR_CODE_DECODER_INIT_FAILED";
                                                                                    break;
                                                                                case 4002:
                                                                                    str = "ERROR_CODE_DECODER_QUERY_FAILED";
                                                                                    break;
                                                                                case 4003:
                                                                                    str = "ERROR_CODE_DECODING_FAILED";
                                                                                    break;
                                                                                case 4004:
                                                                                    str = "ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES";
                                                                                    break;
                                                                                case 4005:
                                                                                    str = "ERROR_CODE_DECODING_FORMAT_UNSUPPORTED";
                                                                                    break;
                                                                                case 4006:
                                                                                    str = "ERROR_CODE_DECODING_RESOURCES_RECLAIMED";
                                                                                    break;
                                                                                default:
                                                                                    switch (i) {
                                                                                        case 5001:
                                                                                            str = "ERROR_CODE_AUDIO_TRACK_INIT_FAILED";
                                                                                            break;
                                                                                        case 5002:
                                                                                            str = "ERROR_CODE_AUDIO_TRACK_WRITE_FAILED";
                                                                                            break;
                                                                                        case 5003:
                                                                                            str = "ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED";
                                                                                            break;
                                                                                        case 5004:
                                                                                            str = "ERROR_CODE_AUDIO_TRACK_OFFLOAD_INIT_FAILED";
                                                                                            break;
                                                                                        default:
                                                                                            switch (i) {
                                                                                                case 6000:
                                                                                                    str = "ERROR_CODE_DRM_UNSPECIFIED";
                                                                                                    break;
                                                                                                case 6001:
                                                                                                    str = "ERROR_CODE_DRM_SCHEME_UNSUPPORTED";
                                                                                                    break;
                                                                                                case 6002:
                                                                                                    str = "ERROR_CODE_DRM_PROVISIONING_FAILED";
                                                                                                    break;
                                                                                                case 6003:
                                                                                                    str = "ERROR_CODE_DRM_CONTENT_ERROR";
                                                                                                    break;
                                                                                                case 6004:
                                                                                                    str = "ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED";
                                                                                                    break;
                                                                                                case 6005:
                                                                                                    str = "ERROR_CODE_DRM_DISALLOWED_OPERATION";
                                                                                                    break;
                                                                                                case 6006:
                                                                                                    str = "ERROR_CODE_DRM_SYSTEM_ERROR";
                                                                                                    break;
                                                                                                case 6007:
                                                                                                    str = "ERROR_CODE_DRM_DEVICE_REVOKED";
                                                                                                    break;
                                                                                                case 6008:
                                                                                                    str = "ERROR_CODE_DRM_LICENSE_EXPIRED";
                                                                                                    break;
                                                                                                default:
                                                                                                    if (i >= 1000000) {
                                                                                                        str = "custom error code";
                                                                                                        break;
                                                                                                    } else {
                                                                                                        str = "invalid error code";
                                                                                                        break;
                                                                                                    }
                                                                                            }
                                                                                    }
                                                                            }
                                                                    }
                                                            }
                                                    }
                                            }
                                        } else {
                                            str = "ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED";
                                        }
                                    } else {
                                        str = "ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED";
                                    }
                                } else {
                                    str = "ERROR_CODE_INVALID_STATE";
                                }
                            } else {
                                str = "ERROR_CODE_BAD_VALUE";
                            }
                        } else {
                            str = "ERROR_CODE_PERMISSION_DENIED";
                        }
                    } else {
                        str = "ERROR_CODE_NOT_SUPPORTED";
                    }
                } else {
                    str = "ERROR_CODE_DISCONNECTED";
                }
                Integer num = 1000;
                Object obj = sq9Var.get(str);
                if (obj != null) {
                    num = obj;
                }
                ((kz) this.b).a(qe4.a(num.intValue(), cd4Var));
                return;
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    if (((kx8) ((WeakReference) this.c).get()) != null) {
                        gx8 gx8Var = a.s;
                        int i2 = gx8Var.b;
                        rsa rsaVar = gx8Var.c;
                        yw8 yw8Var = gx8Var.d;
                        yw8 yw8Var2 = gx8Var.e;
                        int i3 = gx8Var.f;
                        jw8 jw8Var = gx8Var.g;
                        int i4 = gx8Var.h;
                        boolean z2 = gx8Var.i;
                        awd awdVar = gx8Var.j;
                        int i5 = gx8Var.k;
                        rme rmeVar = gx8Var.l;
                        t67 t67Var = gx8Var.m;
                        float f = gx8Var.n;
                        float f2 = gx8Var.o;
                        int i6 = gx8Var.p;
                        c20 c20Var = gx8Var.q;
                        g93 g93Var = gx8Var.r;
                        el3 el3Var = gx8Var.s;
                        int i7 = gx8Var.t;
                        boolean z3 = gx8Var.u;
                        boolean z4 = gx8Var.v;
                        int i8 = gx8Var.w;
                        boolean z5 = gx8Var.x;
                        boolean z6 = gx8Var.y;
                        int i9 = gx8Var.z;
                        int i10 = gx8Var.A;
                        t67 t67Var2 = gx8Var.B;
                        long j = gx8Var.C;
                        long j2 = gx8Var.D;
                        long j3 = gx8Var.E;
                        g6e g6eVar = gx8Var.F;
                        e6e e6eVar2 = gx8Var.G;
                        try {
                            if (!awdVar.p()) {
                                e6eVar = e6eVar2;
                                if (rsaVar.a.b >= awdVar.o()) {
                                    z = false;
                                    i4h.q(z);
                                    a.s = new gx8(cd4Var, i2, rsaVar, yw8Var, yw8Var2, i3, jw8Var, i4, z2, rmeVar, awdVar, i5, t67Var, f, f2, c20Var, i6, g93Var, el3Var, i7, z3, z4, i8, i9, i10, z5, z6, t67Var2, j, j2, j3, g6eVar, e6eVar);
                                    a.c.a(true, true);
                                    sb7 sb7Var = (sb7) a.h.l.e;
                                    ab7 ab7Var = sb7Var.j;
                                    ab7Var.t();
                                    sb7Var.q0(ab7Var.t);
                                    return;
                                }
                            } else {
                                e6eVar = e6eVar2;
                            }
                            sb7 sb7Var2 = (sb7) a.h.l.e;
                            ab7 ab7Var2 = sb7Var2.j;
                            ab7Var2.t();
                            sb7Var2.q0(ab7Var2.t);
                            return;
                        } catch (RemoteException e) {
                            rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        i4h.q(z);
                        a.s = new gx8(cd4Var, i2, rsaVar, yw8Var, yw8Var2, i3, jw8Var, i4, z2, rmeVar, awdVar, i5, t67Var, f, f2, c20Var, i6, g93Var, el3Var, i7, z3, z4, i8, i9, i10, z5, z6, t67Var2, j, j2, j3, g6eVar, e6eVar);
                        a.c.a(true, true);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    @Override
    public final void H(tq9 tq9Var) {
        byte b = this.a;
    }

    @Override
    public final void I(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void K(jw8 jw8Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    if (((kx8) ((WeakReference) this.c).get()) != null) {
                        gx8 gx8Var = a.s;
                        cd4 cd4Var = gx8Var.a;
                        int i = gx8Var.b;
                        rsa rsaVar = gx8Var.c;
                        yw8 yw8Var = gx8Var.d;
                        yw8 yw8Var2 = gx8Var.e;
                        int i2 = gx8Var.f;
                        int i3 = gx8Var.h;
                        boolean z2 = gx8Var.i;
                        awd awdVar = gx8Var.j;
                        int i4 = gx8Var.k;
                        rme rmeVar = gx8Var.l;
                        t67 t67Var = gx8Var.m;
                        float f = gx8Var.n;
                        float f2 = gx8Var.o;
                        int i5 = gx8Var.p;
                        c20 c20Var = gx8Var.q;
                        g93 g93Var = gx8Var.r;
                        el3 el3Var = gx8Var.s;
                        int i6 = gx8Var.t;
                        boolean z3 = gx8Var.u;
                        boolean z4 = gx8Var.v;
                        int i7 = gx8Var.w;
                        boolean z5 = gx8Var.x;
                        boolean z6 = gx8Var.y;
                        int i8 = gx8Var.z;
                        int i9 = gx8Var.A;
                        t67 t67Var2 = gx8Var.B;
                        long j = gx8Var.C;
                        long j2 = gx8Var.D;
                        long j3 = gx8Var.E;
                        g6e g6eVar = gx8Var.F;
                        e6e e6eVar = gx8Var.G;
                        if (!awdVar.p() && rsaVar.a.b >= awdVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        i4h.q(z);
                        a.s = new gx8(cd4Var, i, rsaVar, yw8Var, yw8Var2, i2, jw8Var, i3, z2, rmeVar, awdVar, i4, t67Var, f, f2, c20Var, i5, g93Var, el3Var, i6, z3, z4, i7, i8, i9, z5, z6, t67Var2, j, j2, j3, g6eVar, e6eVar);
                        a.c.a(true, true);
                        try {
                            sb7 sb7Var = (sb7) a.h.l.e;
                            ab7 ab7Var = sb7Var.j;
                            ab7Var.t();
                            sb7Var.q0(ab7Var.t);
                            return;
                        } catch (RemoteException e) {
                            rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(vw8 vw8Var) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    if (((kx8) ((WeakReference) this.c).get()) != null) {
                        a.f(vw8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void M(mt7 mt7Var) {
        byte b = this.a;
    }

    @Override
    public final void N(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    if (((kx8) ((WeakReference) this.c).get()) != null) {
                        a.d(new ho0(i, i2, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void P(boolean z) {
        boolean z2;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                td4 td4Var = (td4) this.b;
                q17 q17Var = (q17) obj;
                m46 m46Var = q17Var.e;
                if (z) {
                    q17Var.c = td4Var.j();
                } else {
                    long j = td4Var.j();
                    long j2 = q17Var.c;
                    if (j2 != -9223372036854775807L && j > j2) {
                        q17Var.c(j2, j);
                    }
                    q17Var.c = -9223372036854775807L;
                }
                an.r(m46Var);
                if (!z) {
                    an.i3(m46Var, 60000L);
                    return;
                }
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    if (((kx8) ((WeakReference) obj).get()) != null) {
                        gx8 gx8Var = a.s;
                        cd4 cd4Var = gx8Var.a;
                        int i = gx8Var.b;
                        rsa rsaVar = gx8Var.c;
                        yw8 yw8Var = gx8Var.d;
                        yw8 yw8Var2 = gx8Var.e;
                        int i2 = gx8Var.f;
                        jw8 jw8Var = gx8Var.g;
                        int i3 = gx8Var.h;
                        boolean z3 = gx8Var.i;
                        awd awdVar = gx8Var.j;
                        int i4 = gx8Var.k;
                        rme rmeVar = gx8Var.l;
                        t67 t67Var = gx8Var.m;
                        float f = gx8Var.n;
                        float f2 = gx8Var.o;
                        int i5 = gx8Var.p;
                        c20 c20Var = gx8Var.q;
                        g93 g93Var = gx8Var.r;
                        el3 el3Var = gx8Var.s;
                        int i6 = gx8Var.t;
                        boolean z4 = gx8Var.u;
                        boolean z5 = gx8Var.v;
                        int i7 = gx8Var.w;
                        boolean z6 = gx8Var.y;
                        int i8 = gx8Var.z;
                        int i9 = gx8Var.A;
                        t67 t67Var2 = gx8Var.B;
                        long j3 = gx8Var.C;
                        long j4 = gx8Var.D;
                        long j5 = gx8Var.E;
                        g6e g6eVar = gx8Var.F;
                        e6e e6eVar = gx8Var.G;
                        if (!awdVar.p() && rsaVar.a.b >= awdVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        i4h.q(z2);
                        a.s = new gx8(cd4Var, i, rsaVar, yw8Var, yw8Var2, i2, jw8Var, i3, z3, rmeVar, awdVar, i4, t67Var, f, f2, c20Var, i5, g93Var, el3Var, i6, z4, z5, i7, i8, i9, z, z6, t67Var2, j3, j4, j5, g6eVar, e6eVar);
                        a.c.a(true, true);
                        try {
                            sb7 sb7Var = (sb7) a.h.l.e;
                            ab7 ab7Var = sb7Var.j;
                            ab7Var.t();
                            sb7Var.q0(ab7Var.t);
                        } catch (RemoteException e) {
                            rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final ab7 a() {
        return (ab7) ((WeakReference) this.b).get();
    }

    @Override
    public final void b(rme rmeVar) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    gx8 gx8Var = a.s;
                    cd4 cd4Var = gx8Var.a;
                    int i = gx8Var.b;
                    rsa rsaVar = gx8Var.c;
                    yw8 yw8Var = gx8Var.d;
                    yw8 yw8Var2 = gx8Var.e;
                    int i2 = gx8Var.f;
                    jw8 jw8Var = gx8Var.g;
                    int i3 = gx8Var.h;
                    boolean z2 = gx8Var.i;
                    awd awdVar = gx8Var.j;
                    int i4 = gx8Var.k;
                    t67 t67Var = gx8Var.m;
                    float f = gx8Var.n;
                    float f2 = gx8Var.o;
                    int i5 = gx8Var.p;
                    c20 c20Var = gx8Var.q;
                    g93 g93Var = gx8Var.r;
                    el3 el3Var = gx8Var.s;
                    int i6 = gx8Var.t;
                    boolean z3 = gx8Var.u;
                    boolean z4 = gx8Var.v;
                    int i7 = gx8Var.w;
                    boolean z5 = gx8Var.x;
                    boolean z6 = gx8Var.y;
                    int i8 = gx8Var.z;
                    int i9 = gx8Var.A;
                    t67 t67Var2 = gx8Var.B;
                    long j = gx8Var.C;
                    long j2 = gx8Var.D;
                    long j3 = gx8Var.E;
                    g6e g6eVar = gx8Var.F;
                    e6e e6eVar = gx8Var.G;
                    if (!awdVar.p() && rsaVar.a.b >= awdVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    i4h.q(z);
                    a.s = new gx8(cd4Var, i, rsaVar, yw8Var, yw8Var2, i2, jw8Var, i3, z2, rmeVar, awdVar, i4, t67Var, f, f2, c20Var, i5, g93Var, el3Var, i6, z3, z4, i7, i8, i9, z5, z6, t67Var2, j, j2, j3, g6eVar, e6eVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    if (((kx8) ((WeakReference) this.c).get()) != null) {
                        gx8 gx8Var = a.s;
                        a.s = gx8Var.b(gx8Var.w, i, gx8Var.v);
                        a.c.a(true, true);
                        try {
                            sb7 sb7Var = (sb7) a.h.l.e;
                            ab7 ab7Var = sb7Var.j;
                            ab7Var.t();
                            sb7Var.q0(ab7Var.t);
                            return;
                        } catch (RemoteException e) {
                            rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void d(ww8 ww8Var) {
        byte b = this.a;
    }

    @Override
    public final void e(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void f(int i) {
        byte b = this.a;
    }

    @Override
    public final void g(int i) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    if (((kx8) ((WeakReference) this.c).get()) != null) {
                        gx8 gx8Var = a.s;
                        cd4 cd4Var = gx8Var.a;
                        int i2 = gx8Var.b;
                        rsa rsaVar = gx8Var.c;
                        yw8 yw8Var = gx8Var.d;
                        yw8 yw8Var2 = gx8Var.e;
                        int i3 = gx8Var.f;
                        jw8 jw8Var = gx8Var.g;
                        boolean z2 = gx8Var.i;
                        awd awdVar = gx8Var.j;
                        int i4 = gx8Var.k;
                        rme rmeVar = gx8Var.l;
                        t67 t67Var = gx8Var.m;
                        float f = gx8Var.n;
                        float f2 = gx8Var.o;
                        int i5 = gx8Var.p;
                        c20 c20Var = gx8Var.q;
                        g93 g93Var = gx8Var.r;
                        el3 el3Var = gx8Var.s;
                        int i6 = gx8Var.t;
                        boolean z3 = gx8Var.u;
                        boolean z4 = gx8Var.v;
                        int i7 = gx8Var.w;
                        boolean z5 = gx8Var.x;
                        boolean z6 = gx8Var.y;
                        int i8 = gx8Var.z;
                        int i9 = gx8Var.A;
                        t67 t67Var2 = gx8Var.B;
                        long j = gx8Var.C;
                        long j2 = gx8Var.D;
                        long j3 = gx8Var.E;
                        g6e g6eVar = gx8Var.F;
                        e6e e6eVar = gx8Var.G;
                        if (!awdVar.p() && rsaVar.a.b >= awdVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        i4h.q(z);
                        a.s = new gx8(cd4Var, i2, rsaVar, yw8Var, yw8Var2, i3, jw8Var, i, z2, rmeVar, awdVar, i4, t67Var, f, f2, c20Var, i5, g93Var, el3Var, i6, z3, z4, i7, i8, i9, z5, z6, t67Var2, j, j2, j3, g6eVar, e6eVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.r(i);
                            return;
                        } catch (RemoteException e) {
                            rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void h(int i) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    if (((kx8) ((WeakReference) this.c).get()) != null) {
                        gx8 gx8Var = a.s;
                        cd4 cd4Var = gx8Var.a;
                        int i2 = gx8Var.b;
                        rsa rsaVar = gx8Var.c;
                        yw8 yw8Var = gx8Var.d;
                        yw8 yw8Var2 = gx8Var.e;
                        int i3 = gx8Var.f;
                        jw8 jw8Var = gx8Var.g;
                        int i4 = gx8Var.h;
                        boolean z2 = gx8Var.i;
                        awd awdVar = gx8Var.j;
                        int i5 = gx8Var.k;
                        rme rmeVar = gx8Var.l;
                        t67 t67Var = gx8Var.m;
                        float f = gx8Var.n;
                        float f2 = gx8Var.o;
                        c20 c20Var = gx8Var.q;
                        g93 g93Var = gx8Var.r;
                        el3 el3Var = gx8Var.s;
                        int i6 = gx8Var.t;
                        boolean z3 = gx8Var.u;
                        boolean z4 = gx8Var.v;
                        int i7 = gx8Var.w;
                        boolean z5 = gx8Var.x;
                        boolean z6 = gx8Var.y;
                        int i8 = gx8Var.z;
                        int i9 = gx8Var.A;
                        t67 t67Var2 = gx8Var.B;
                        long j = gx8Var.C;
                        long j2 = gx8Var.D;
                        long j3 = gx8Var.E;
                        g6e g6eVar = gx8Var.F;
                        e6e e6eVar = gx8Var.G;
                        if (!awdVar.p() && rsaVar.a.b >= awdVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        i4h.q(z);
                        a.s = new gx8(cd4Var, i2, rsaVar, yw8Var, yw8Var2, i3, jw8Var, i4, z2, rmeVar, awdVar, i5, t67Var, f, f2, c20Var, i, g93Var, el3Var, i6, z3, z4, i7, i8, i9, z5, z6, t67Var2, j, j2, j3, g6eVar, e6eVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void k(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void l(c20 c20Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    if (((kx8) ((WeakReference) this.c).get()) != null) {
                        gx8 gx8Var = a.s;
                        cd4 cd4Var = gx8Var.a;
                        int i = gx8Var.b;
                        rsa rsaVar = gx8Var.c;
                        yw8 yw8Var = gx8Var.d;
                        yw8 yw8Var2 = gx8Var.e;
                        int i2 = gx8Var.f;
                        jw8 jw8Var = gx8Var.g;
                        int i3 = gx8Var.h;
                        boolean z2 = gx8Var.i;
                        awd awdVar = gx8Var.j;
                        int i4 = gx8Var.k;
                        rme rmeVar = gx8Var.l;
                        t67 t67Var = gx8Var.m;
                        float f = gx8Var.n;
                        float f2 = gx8Var.o;
                        int i5 = gx8Var.p;
                        g93 g93Var = gx8Var.r;
                        el3 el3Var = gx8Var.s;
                        int i6 = gx8Var.t;
                        boolean z3 = gx8Var.u;
                        boolean z4 = gx8Var.v;
                        int i7 = gx8Var.w;
                        boolean z5 = gx8Var.x;
                        boolean z6 = gx8Var.y;
                        int i8 = gx8Var.z;
                        int i9 = gx8Var.A;
                        t67 t67Var2 = gx8Var.B;
                        long j = gx8Var.C;
                        long j2 = gx8Var.D;
                        long j3 = gx8Var.E;
                        g6e g6eVar = gx8Var.F;
                        e6e e6eVar = gx8Var.G;
                        if (!awdVar.p() && rsaVar.a.b >= awdVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        i4h.q(z);
                        a.s = new gx8(cd4Var, i, rsaVar, yw8Var, yw8Var2, i2, jw8Var, i3, z2, rmeVar, awdVar, i4, t67Var, f, f2, c20Var, i5, g93Var, el3Var, i6, z3, z4, i7, i8, i9, z5, z6, t67Var2, j, j2, j3, g6eVar, e6eVar);
                        a.c.a(true, true);
                        try {
                            sb7 sb7Var = (sb7) a.h.l.e;
                            ab7 ab7Var = sb7Var.j;
                            ab7Var.t();
                            ab7Var.t.H().getClass();
                            ((ia7) sb7Var.p.b).a.setPlaybackToLocal(c20Var.b());
                            return;
                        } catch (RemoteException e) {
                            rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void n(e6e e6eVar) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    if (((kx8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(e6eVar);
                        a.c.a(true, true);
                        a.d(new po6(e6eVar, (byte) 21));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    ta7 ta7Var = a.g.b;
                    t06 K = ta7Var.K();
                    for (int i = 0; i < K.size(); i++) {
                        z97 z97Var = (z97) K.get(i);
                        ta7Var.L0();
                        lx2 lx2Var = (lx2) ((pu) ta7Var.c).get(z97Var);
                        a.c(z97Var, new po6((byte) 20));
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void p(boolean z) {
        boolean z2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    if (((kx8) ((WeakReference) this.c).get()) != null) {
                        gx8 gx8Var = a.s;
                        cd4 cd4Var = gx8Var.a;
                        int i = gx8Var.b;
                        rsa rsaVar = gx8Var.c;
                        yw8 yw8Var = gx8Var.d;
                        yw8 yw8Var2 = gx8Var.e;
                        int i2 = gx8Var.f;
                        jw8 jw8Var = gx8Var.g;
                        int i3 = gx8Var.h;
                        boolean z3 = gx8Var.i;
                        awd awdVar = gx8Var.j;
                        int i4 = gx8Var.k;
                        rme rmeVar = gx8Var.l;
                        t67 t67Var = gx8Var.m;
                        float f = gx8Var.n;
                        float f2 = gx8Var.o;
                        int i5 = gx8Var.p;
                        c20 c20Var = gx8Var.q;
                        g93 g93Var = gx8Var.r;
                        el3 el3Var = gx8Var.s;
                        int i6 = gx8Var.t;
                        boolean z4 = gx8Var.u;
                        boolean z5 = gx8Var.v;
                        int i7 = gx8Var.w;
                        boolean z6 = gx8Var.x;
                        int i8 = gx8Var.z;
                        int i9 = gx8Var.A;
                        t67 t67Var2 = gx8Var.B;
                        long j = gx8Var.C;
                        long j2 = gx8Var.D;
                        long j3 = gx8Var.E;
                        g6e g6eVar = gx8Var.F;
                        e6e e6eVar = gx8Var.G;
                        if (!awdVar.p() && rsaVar.a.b >= awdVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        i4h.q(z2);
                        a.s = new gx8(cd4Var, i, rsaVar, yw8Var, yw8Var2, i2, jw8Var, i3, z3, rmeVar, awdVar, i4, t67Var, f, f2, c20Var, i5, g93Var, el3Var, i6, z4, z5, i7, i8, i9, z6, z, t67Var2, j, j2, j3, g6eVar, e6eVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(int i, boolean z) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    if (((kx8) ((WeakReference) this.c).get()) != null) {
                        gx8 gx8Var = a.s;
                        a.s = gx8Var.b(i, gx8Var.z, z);
                        a.c.a(true, true);
                        try {
                            sb7 sb7Var = (sb7) a.h.l.e;
                            ab7 ab7Var = sb7Var.j;
                            ab7Var.t();
                            sb7Var.q0(ab7Var.t);
                            return;
                        } catch (RemoteException e) {
                            rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(float f) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    gx8 gx8Var = a.s;
                    cd4 cd4Var = gx8Var.a;
                    int i = gx8Var.b;
                    rsa rsaVar = gx8Var.c;
                    yw8 yw8Var = gx8Var.d;
                    yw8 yw8Var2 = gx8Var.e;
                    int i2 = gx8Var.f;
                    jw8 jw8Var = gx8Var.g;
                    int i3 = gx8Var.h;
                    boolean z2 = gx8Var.i;
                    awd awdVar = gx8Var.j;
                    int i4 = gx8Var.k;
                    rme rmeVar = gx8Var.l;
                    t67 t67Var = gx8Var.m;
                    float f2 = gx8Var.n;
                    int i5 = gx8Var.p;
                    c20 c20Var = gx8Var.q;
                    g93 g93Var = gx8Var.r;
                    el3 el3Var = gx8Var.s;
                    int i6 = gx8Var.t;
                    boolean z3 = gx8Var.u;
                    boolean z4 = gx8Var.v;
                    int i7 = gx8Var.w;
                    boolean z5 = gx8Var.x;
                    boolean z6 = gx8Var.y;
                    int i8 = gx8Var.z;
                    int i9 = gx8Var.A;
                    t67 t67Var2 = gx8Var.B;
                    long j = gx8Var.C;
                    long j2 = gx8Var.D;
                    long j3 = gx8Var.E;
                    g6e g6eVar = gx8Var.F;
                    e6e e6eVar = gx8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!awdVar.p() && rsaVar.a.b >= awdVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    i4h.q(z);
                    a.s = new gx8(cd4Var, i, rsaVar, yw8Var, yw8Var2, i2, jw8Var, i3, z2, rmeVar, awdVar, i4, t67Var, f, f2, c20Var, i5, g93Var, el3Var, i6, z3, z4, i7, i8, i9, z5, z6, t67Var2, j, j2, j3, g6eVar, e6eVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void s(int i, l67 l67Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    if (((kx8) ((WeakReference) this.c).get()) != null) {
                        gx8 gx8Var = a.s;
                        cd4 cd4Var = gx8Var.a;
                        rsa rsaVar = gx8Var.c;
                        yw8 yw8Var = gx8Var.d;
                        yw8 yw8Var2 = gx8Var.e;
                        int i2 = gx8Var.f;
                        jw8 jw8Var = gx8Var.g;
                        int i3 = gx8Var.h;
                        boolean z2 = gx8Var.i;
                        awd awdVar = gx8Var.j;
                        int i4 = gx8Var.k;
                        rme rmeVar = gx8Var.l;
                        t67 t67Var = gx8Var.m;
                        float f = gx8Var.n;
                        float f2 = gx8Var.o;
                        int i5 = gx8Var.p;
                        c20 c20Var = gx8Var.q;
                        g93 g93Var = gx8Var.r;
                        el3 el3Var = gx8Var.s;
                        int i6 = gx8Var.t;
                        boolean z3 = gx8Var.u;
                        boolean z4 = gx8Var.v;
                        int i7 = gx8Var.w;
                        boolean z5 = gx8Var.x;
                        boolean z6 = gx8Var.y;
                        int i8 = gx8Var.z;
                        int i9 = gx8Var.A;
                        t67 t67Var2 = gx8Var.B;
                        long j = gx8Var.C;
                        long j2 = gx8Var.D;
                        long j3 = gx8Var.E;
                        g6e g6eVar = gx8Var.F;
                        e6e e6eVar = gx8Var.G;
                        if (!awdVar.p() && rsaVar.a.b >= awdVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        i4h.q(z);
                        a.s = new gx8(cd4Var, i, rsaVar, yw8Var, yw8Var2, i2, jw8Var, i3, z2, rmeVar, awdVar, i4, t67Var, f, f2, c20Var, i5, g93Var, el3Var, i6, z3, z4, i7, i8, i9, z5, z6, t67Var2, j, j2, j3, g6eVar, e6eVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.o(l67Var);
                            return;
                        } catch (RemoteException e) {
                            rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void u(int i) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    kx8 kx8Var = (kx8) ((WeakReference) this.c).get();
                    if (kx8Var != null) {
                        gx8 gx8Var = a.s;
                        cd4 U = kx8Var.U();
                        int i2 = gx8Var.b;
                        rsa rsaVar = gx8Var.c;
                        yw8 yw8Var = gx8Var.d;
                        yw8 yw8Var2 = gx8Var.e;
                        int i3 = gx8Var.f;
                        jw8 jw8Var = gx8Var.g;
                        int i4 = gx8Var.h;
                        boolean z2 = gx8Var.i;
                        awd awdVar = gx8Var.j;
                        int i5 = gx8Var.k;
                        rme rmeVar = gx8Var.l;
                        t67 t67Var = gx8Var.m;
                        float f = gx8Var.n;
                        float f2 = gx8Var.o;
                        int i6 = gx8Var.p;
                        c20 c20Var = gx8Var.q;
                        g93 g93Var = gx8Var.r;
                        el3 el3Var = gx8Var.s;
                        int i7 = gx8Var.t;
                        boolean z3 = gx8Var.u;
                        boolean z4 = gx8Var.v;
                        int i8 = gx8Var.w;
                        boolean z5 = gx8Var.y;
                        int i9 = gx8Var.z;
                        t67 t67Var2 = gx8Var.B;
                        long j = gx8Var.C;
                        long j2 = gx8Var.D;
                        long j3 = gx8Var.E;
                        g6e g6eVar = gx8Var.F;
                        e6e e6eVar = gx8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i9 == 0) {
                            z6 = true;
                        }
                        if (!awdVar.p() && rsaVar.a.b >= awdVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        i4h.q(z);
                        a.s = new gx8(U, i2, rsaVar, yw8Var, yw8Var2, i3, jw8Var, i4, z2, rmeVar, awdVar, i5, t67Var, f, f2, c20Var, i6, g93Var, el3Var, i7, z3, z4, i8, i9, i, z6, z5, t67Var2, j, j2, j3, g6eVar, e6eVar);
                        a.c.a(true, true);
                        try {
                            s90 s90Var = a.h.l;
                            kx8Var.U();
                            sb7 sb7Var = (sb7) s90Var.e;
                            ab7 ab7Var = sb7Var.j;
                            ab7Var.t();
                            sb7Var.q0(ab7Var.t);
                            return;
                        } catch (RemoteException e) {
                            rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void w(boolean z) {
        boolean z2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    if (((kx8) ((WeakReference) this.c).get()) != null) {
                        gx8 gx8Var = a.s;
                        cd4 cd4Var = gx8Var.a;
                        int i = gx8Var.b;
                        rsa rsaVar = gx8Var.c;
                        yw8 yw8Var = gx8Var.d;
                        yw8 yw8Var2 = gx8Var.e;
                        int i2 = gx8Var.f;
                        jw8 jw8Var = gx8Var.g;
                        int i3 = gx8Var.h;
                        awd awdVar = gx8Var.j;
                        int i4 = gx8Var.k;
                        rme rmeVar = gx8Var.l;
                        t67 t67Var = gx8Var.m;
                        float f = gx8Var.n;
                        float f2 = gx8Var.o;
                        int i5 = gx8Var.p;
                        c20 c20Var = gx8Var.q;
                        g93 g93Var = gx8Var.r;
                        el3 el3Var = gx8Var.s;
                        int i6 = gx8Var.t;
                        boolean z3 = gx8Var.u;
                        boolean z4 = gx8Var.v;
                        int i7 = gx8Var.w;
                        boolean z5 = gx8Var.x;
                        boolean z6 = gx8Var.y;
                        int i8 = gx8Var.z;
                        int i9 = gx8Var.A;
                        t67 t67Var2 = gx8Var.B;
                        long j = gx8Var.C;
                        long j2 = gx8Var.D;
                        long j3 = gx8Var.E;
                        g6e g6eVar = gx8Var.F;
                        e6e e6eVar = gx8Var.G;
                        if (!awdVar.p() && rsaVar.a.b >= awdVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        i4h.q(z2);
                        a.s = new gx8(cd4Var, i, rsaVar, yw8Var, yw8Var2, i2, jw8Var, i3, z, rmeVar, awdVar, i4, t67Var, f, f2, c20Var, i5, g93Var, el3Var, i6, z3, z4, i7, i8, i9, z5, z6, t67Var2, j, j2, j3, g6eVar, e6eVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.s(z);
                            return;
                        } catch (RemoteException e) {
                            rmf.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(g93 g93Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ab7 a = a();
                if (a != null) {
                    a.t();
                    if (((kx8) ((WeakReference) this.c).get()) != null) {
                        gx8 gx8Var = a.s;
                        cd4 cd4Var = gx8Var.a;
                        int i = gx8Var.b;
                        rsa rsaVar = gx8Var.c;
                        yw8 yw8Var = gx8Var.d;
                        yw8 yw8Var2 = gx8Var.e;
                        int i2 = gx8Var.f;
                        jw8 jw8Var = gx8Var.g;
                        int i3 = gx8Var.h;
                        boolean z2 = gx8Var.i;
                        awd awdVar = gx8Var.j;
                        int i4 = gx8Var.k;
                        rme rmeVar = gx8Var.l;
                        t67 t67Var = gx8Var.m;
                        float f = gx8Var.n;
                        float f2 = gx8Var.o;
                        int i5 = gx8Var.p;
                        c20 c20Var = gx8Var.q;
                        el3 el3Var = gx8Var.s;
                        int i6 = gx8Var.t;
                        boolean z3 = gx8Var.u;
                        boolean z4 = gx8Var.v;
                        int i7 = gx8Var.w;
                        boolean z5 = gx8Var.x;
                        boolean z6 = gx8Var.y;
                        int i8 = gx8Var.z;
                        int i9 = gx8Var.A;
                        t67 t67Var2 = gx8Var.B;
                        long j = gx8Var.C;
                        long j2 = gx8Var.D;
                        long j3 = gx8Var.E;
                        g6e g6eVar = gx8Var.F;
                        e6e e6eVar = gx8Var.G;
                        if (!awdVar.p() && rsaVar.a.b >= awdVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        i4h.q(z);
                        a.s = new gx8(cd4Var, i, rsaVar, yw8Var, yw8Var2, i2, jw8Var, i3, z2, rmeVar, awdVar, i4, t67Var, f, f2, c20Var, i5, g93Var, el3Var, i6, z3, z4, i7, i8, i9, z5, z6, t67Var2, j, j2, j3, g6eVar, e6eVar);
                        a.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public gd4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    private final void C0() {
    }

    private final void D0() {
    }

    private final void A0(int i) {
    }

    private final void B0(int i) {
    }

    private final void E0(int i) {
    }

    private final void F0(int i) {
    }

    private final void G0(boolean z) {
    }

    private final void H0(boolean z) {
    }

    private final void I0(boolean z) {
    }

    private final void J(g93 g93Var) {
    }

    private final void J0(boolean z) {
    }

    private final void K0(boolean z) {
    }

    private final void O(tq9 tq9Var) {
    }

    private final void O0(e6e e6eVar) {
    }

    private final void P0(e6e e6eVar) {
    }

    private final void Q(tq9 tq9Var) {
    }

    private final void Q0(g6e g6eVar) {
    }

    private final void R(ww8 ww8Var) {
    }

    private final void R0(rme rmeVar) {
    }

    private final void S(ww8 ww8Var) {
    }

    private final void S0(rme rmeVar) {
    }

    private final void T(ww8 ww8Var) {
    }

    private final void T0(float f) {
    }

    private final void U(boolean z) {
    }

    private final void U0(float f) {
    }

    private final void V(boolean z) {
    }

    private final void W(boolean z) {
    }

    private final void X(boolean z) {
    }

    private final void Y(boolean z) {
    }

    private final void Z(boolean z) {
    }

    private final void c0(t67 t67Var) {
    }

    private final void d0(t67 t67Var) {
    }

    private final void e0(mt7 mt7Var) {
    }

    private final void f0(mt7 mt7Var) {
    }

    private final void g0(mt7 mt7Var) {
    }

    private final void i(c20 c20Var) {
    }

    private final void j(c20 c20Var) {
    }

    private final void j0(jw8 jw8Var) {
    }

    private final void k0(jw8 jw8Var) {
    }

    private final void l0(int i) {
    }

    private final void m(int i) {
    }

    private final void m0(int i) {
    }

    private final void n0(int i) {
    }

    private final void o(int i) {
    }

    private final void o0(int i) {
    }

    private final void p0(cd4 cd4Var) {
    }

    private final void q0(cd4 cd4Var) {
    }

    private final void r0(cd4 cd4Var) {
    }

    private final void s0(cd4 cd4Var) {
    }

    private final void t(vw8 vw8Var) {
    }

    private final void v(vw8 vw8Var) {
    }

    private final void w0(t67 t67Var) {
    }

    private final void x(g93 g93Var) {
    }

    private final void x0(t67 t67Var) {
    }

    private final void y0(int i) {
    }

    private final void z(tq9 tq9Var) {
    }

    private final void L0(int i, int i2) {
    }

    private final void M0(int i, int i2) {
    }

    private final void N0(awd awdVar, int i) {
    }

    private final void a0(int i, l67 l67Var) {
    }

    private final void b0(int i, l67 l67Var) {
    }

    private final void h0(int i, boolean z) {
    }

    private final void i0(int i, boolean z) {
    }

    private final void t0(int i, boolean z) {
    }

    private final void u0(int i, boolean z) {
    }

    private final void v0(int i, boolean z) {
    }

    private final void z0(int i, yw8 yw8Var, yw8 yw8Var2) {
    }
}
