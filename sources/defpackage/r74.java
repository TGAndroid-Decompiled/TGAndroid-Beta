package defpackage;

import android.content.Context;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class r74 implements ll8 {
    public final byte a;
    public final Object b;
    public final Object c;

    public r74(n17 n17Var, yl8 yl8Var) {
        this.a = (byte) 2;
        this.b = new WeakReference(n17Var);
        this.c = new WeakReference(yl8Var);
    }

    @Override
    public final void A(int i, ml8 ml8Var, ml8 ml8Var2) {
        r8f r8fVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                bs6 bs6Var = (bs6) obj;
                if (i == 1) {
                    long j = bs6Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        bs6Var.d(j, ml8Var.f);
                    }
                    if (((e84) this.b).g()) {
                        j2 = ml8Var2.f;
                    }
                    bs6Var.c = j2;
                    pm.r(bs6Var.e);
                    return;
                }
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    if (((yl8) ((WeakReference) obj).get()) != null) {
                        ul8 ul8Var = a.s;
                        n74 n74Var = ul8Var.a;
                        int i2 = ul8Var.b;
                        vda vdaVar = ul8Var.c;
                        xk8 xk8Var = ul8Var.g;
                        int i3 = ul8Var.h;
                        boolean z2 = ul8Var.i;
                        zye zyeVar = ul8Var.j;
                        int i4 = ul8Var.k;
                        dpf dpfVar = ul8Var.l;
                        ex6 ex6Var = ul8Var.m;
                        float f = ul8Var.n;
                        float f2 = ul8Var.o;
                        int i5 = ul8Var.p;
                        i10 i10Var = ul8Var.q;
                        w43 w43Var = ul8Var.r;
                        qg3 qg3Var = ul8Var.s;
                        int i6 = ul8Var.t;
                        boolean z3 = ul8Var.u;
                        boolean z4 = ul8Var.v;
                        int i7 = ul8Var.w;
                        boolean z5 = ul8Var.x;
                        boolean z6 = ul8Var.y;
                        int i8 = ul8Var.z;
                        int i9 = ul8Var.A;
                        ex6 ex6Var2 = ul8Var.B;
                        long j3 = ul8Var.C;
                        long j4 = ul8Var.D;
                        long j5 = ul8Var.E;
                        t8f t8fVar = ul8Var.F;
                        r8f r8fVar2 = ul8Var.G;
                        try {
                            if (!zyeVar.p()) {
                                r8fVar = r8fVar2;
                                if (vdaVar.a.b >= zyeVar.o()) {
                                    z = false;
                                    a7i.q(z);
                                    a.s = new ul8(n74Var, i2, vdaVar, ml8Var, ml8Var2, i, xk8Var, i3, z2, dpfVar, zyeVar, i4, ex6Var, f, f2, i10Var, i5, w43Var, qg3Var, i6, z3, z4, i7, i8, i9, z5, z6, ex6Var2, j3, j4, j5, t8fVar, r8fVar);
                                    a.c.a(true, true);
                                    g27 g27Var = (g27) a.h.l.e;
                                    n17 n17Var = g27Var.j;
                                    n17Var.t();
                                    g27Var.q0(n17Var.t);
                                    return;
                                }
                            } else {
                                r8fVar = r8fVar2;
                            }
                            g27 g27Var2 = (g27) a.h.l.e;
                            n17 n17Var2 = g27Var2.j;
                            n17Var2.t();
                            g27Var2.q0(n17Var2.t);
                            return;
                        } catch (RemoteException e) {
                            log.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        a7i.q(z);
                        a.s = new ul8(n74Var, i2, vdaVar, ml8Var, ml8Var2, i, xk8Var, i3, z2, dpfVar, zyeVar, i4, ex6Var, f, f2, i10Var, i5, w43Var, qg3Var, i6, z3, z4, i7, i8, i9, z5, z6, ex6Var2, j3, j4, j5, t8fVar, r8fVar);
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
    public final void B(ex6 ex6Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    if (((yl8) ((WeakReference) this.c).get()) != null) {
                        ul8 ul8Var = a.s;
                        n74 n74Var = ul8Var.a;
                        int i = ul8Var.b;
                        vda vdaVar = ul8Var.c;
                        ml8 ml8Var = ul8Var.d;
                        ml8 ml8Var2 = ul8Var.e;
                        int i2 = ul8Var.f;
                        xk8 xk8Var = ul8Var.g;
                        int i3 = ul8Var.h;
                        boolean z2 = ul8Var.i;
                        zye zyeVar = ul8Var.j;
                        int i4 = ul8Var.k;
                        dpf dpfVar = ul8Var.l;
                        ex6 ex6Var2 = ul8Var.m;
                        float f = ul8Var.n;
                        float f2 = ul8Var.o;
                        int i5 = ul8Var.p;
                        i10 i10Var = ul8Var.q;
                        w43 w43Var = ul8Var.r;
                        qg3 qg3Var = ul8Var.s;
                        int i6 = ul8Var.t;
                        boolean z3 = ul8Var.u;
                        boolean z4 = ul8Var.v;
                        int i7 = ul8Var.w;
                        boolean z5 = ul8Var.x;
                        boolean z6 = ul8Var.y;
                        int i8 = ul8Var.z;
                        int i9 = ul8Var.A;
                        long j = ul8Var.C;
                        long j2 = ul8Var.D;
                        long j3 = ul8Var.E;
                        t8f t8fVar = ul8Var.F;
                        r8f r8fVar = ul8Var.G;
                        if (!zyeVar.p() && vdaVar.a.b >= zyeVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        a7i.q(z);
                        a.s = new ul8(n74Var, i, vdaVar, ml8Var, ml8Var2, i2, xk8Var, i3, z2, dpfVar, zyeVar, i4, ex6Var2, f, f2, i10Var, i5, w43Var, qg3Var, i6, z3, z4, i7, i8, i9, z5, z6, ex6Var, j, j2, j3, t8fVar, r8fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.R();
                            return;
                        } catch (RemoteException e) {
                            log.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void C(ex6 ex6Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    ul8 ul8Var = a.s;
                    n74 n74Var = ul8Var.a;
                    int i = ul8Var.b;
                    vda vdaVar = ul8Var.c;
                    ml8 ml8Var = ul8Var.d;
                    ml8 ml8Var2 = ul8Var.e;
                    int i2 = ul8Var.f;
                    xk8 xk8Var = ul8Var.g;
                    int i3 = ul8Var.h;
                    boolean z2 = ul8Var.i;
                    zye zyeVar = ul8Var.j;
                    int i4 = ul8Var.k;
                    dpf dpfVar = ul8Var.l;
                    float f = ul8Var.n;
                    float f2 = ul8Var.o;
                    int i5 = ul8Var.p;
                    i10 i10Var = ul8Var.q;
                    w43 w43Var = ul8Var.r;
                    qg3 qg3Var = ul8Var.s;
                    int i6 = ul8Var.t;
                    boolean z3 = ul8Var.u;
                    boolean z4 = ul8Var.v;
                    int i7 = ul8Var.w;
                    boolean z5 = ul8Var.x;
                    boolean z6 = ul8Var.y;
                    int i8 = ul8Var.z;
                    int i9 = ul8Var.A;
                    ex6 ex6Var2 = ul8Var.B;
                    long j = ul8Var.C;
                    long j2 = ul8Var.D;
                    long j3 = ul8Var.E;
                    t8f t8fVar = ul8Var.F;
                    r8f r8fVar = ul8Var.G;
                    if (!zyeVar.p() && vdaVar.a.b >= zyeVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    a7i.q(z);
                    a.s = new ul8(n74Var, i, vdaVar, ml8Var, ml8Var2, i2, xk8Var, i3, z2, dpfVar, zyeVar, i4, ex6Var, f, f2, i10Var, i5, w43Var, qg3Var, i6, z3, z4, i7, i8, i9, z5, z6, ex6Var2, j, j2, j3, t8fVar, r8fVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.C(ex6Var);
                        return;
                    } catch (RemoteException e) {
                        log.e("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void D(zye zyeVar, int i) {
        boolean z;
        byte b;
        ml8 ml8Var;
        t8f t8fVar;
        boolean z2;
        byte b2 = this.a;
        Object obj = this.c;
        switch (b2) {
            case 0:
                ry ryVar = (ry) this.b;
                pa0 pa0Var = (pa0) obj;
                try {
                    yye yyeVar = new yye();
                    zyeVar.n(0, yyeVar);
                    if (!yyeVar.j) {
                        if (pa0Var.a == 1) {
                            long j = yyeVar.l;
                            pa0Var.b = j;
                            if (j > 0 && j != -9223372036854775807L) {
                                b = 2;
                            } else {
                                b = 3;
                            }
                            pa0Var.a = b;
                            ryVar.f(j);
                        } else {
                            long j2 = pa0Var.b;
                            if (j2 != -9223372036854775807L) {
                                if (Math.abs(j2 - yyeVar.l) <= 20000) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                a7i.r(z, "Unexpected duration change: old=%s, new=%s", pa0Var.b, yyeVar.l);
                            }
                        }
                    }
                    return;
                } catch (RuntimeException e) {
                    ryVar.a(b94.a(1000, e));
                    return;
                }
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    yl8 yl8Var = (yl8) ((WeakReference) obj).get();
                    if (yl8Var != null) {
                        vda R0 = yl8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            ul8 ul8Var = a.s;
                            n74 n74Var = ul8Var.a;
                            int i2 = ul8Var.b;
                            vda vdaVar = ul8Var.c;
                            int i3 = ul8Var.f;
                            xk8 xk8Var = ul8Var.g;
                            int i4 = ul8Var.h;
                            boolean z3 = ul8Var.i;
                            zye zyeVar2 = ul8Var.j;
                            int i5 = ul8Var.k;
                            dpf dpfVar = ul8Var.l;
                            ex6 ex6Var = ul8Var.m;
                            float f = ul8Var.n;
                            float f2 = ul8Var.o;
                            int i6 = ul8Var.p;
                            i10 i10Var = ul8Var.q;
                            w43 w43Var = ul8Var.r;
                            qg3 qg3Var = ul8Var.s;
                            int i7 = ul8Var.t;
                            boolean z4 = ul8Var.u;
                            boolean z5 = ul8Var.v;
                            int i8 = ul8Var.w;
                            boolean z6 = ul8Var.x;
                            boolean z7 = ul8Var.y;
                            int i9 = ul8Var.z;
                            int i10 = ul8Var.A;
                            ex6 ex6Var2 = ul8Var.B;
                            long j3 = ul8Var.C;
                            long j4 = ul8Var.D;
                            long j5 = ul8Var.E;
                            t8f t8fVar2 = ul8Var.F;
                            r8f r8fVar = ul8Var.G;
                            ml8 ml8Var2 = ul8Var.e;
                            ml8 ml8Var3 = R0.a;
                            if (!zyeVar2.p()) {
                                ml8Var = ml8Var2;
                                t8fVar = t8fVar2;
                                if (vdaVar.a.b >= zyeVar2.o()) {
                                    z2 = false;
                                    a7i.q(z2);
                                    a.s = new ul8(n74Var, i2, vdaVar, ml8Var, ml8Var3, i3, xk8Var, i4, z3, dpfVar, zyeVar2, i5, ex6Var, f, f2, i10Var, i6, w43Var, qg3Var, i7, z4, z5, i8, i9, i10, z6, z7, ex6Var2, j3, j4, j5, t8fVar, r8fVar);
                                }
                            } else {
                                ml8Var = ml8Var2;
                                t8fVar = t8fVar2;
                            }
                            z2 = true;
                            a7i.q(z2);
                            a.s = new ul8(n74Var, i2, vdaVar, ml8Var, ml8Var3, i3, xk8Var, i4, z3, dpfVar, zyeVar2, i5, ex6Var, f, f2, i10Var, i6, w43Var, qg3Var, i7, z4, z5, i8, i9, i10, z6, z7, ex6Var2, j3, j4, j5, t8fVar, r8fVar);
                        }
                        a.s = a.s.c(zyeVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.I(zyeVar);
                            return;
                        } catch (RemoteException e2) {
                            log.e("MediaSessionImpl", "Exception in using media1 API", e2);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void E(n74 n74Var) {
        byte b = this.a;
    }

    @Override
    public final void F(n74 n74Var) {
        String str;
        r8f r8fVar;
        boolean z;
        switch (this.a) {
            case 0:
                Throwable cause = n74Var.getCause();
                if ((cause instanceof p84) && ((p84) cause).a == 1) {
                    log.e("ExoPlayerAssetLoader", "Releasing the player timed out.", n74Var);
                    return;
                }
                vd9 vd9Var = b94.b;
                int i = n74Var.a;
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
                Object obj = vd9Var.get(str);
                if (obj != null) {
                    num = obj;
                }
                ((ry) this.b).a(b94.a(num.intValue(), n74Var));
                return;
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    if (((yl8) ((WeakReference) this.c).get()) != null) {
                        ul8 ul8Var = a.s;
                        int i2 = ul8Var.b;
                        vda vdaVar = ul8Var.c;
                        ml8 ml8Var = ul8Var.d;
                        ml8 ml8Var2 = ul8Var.e;
                        int i3 = ul8Var.f;
                        xk8 xk8Var = ul8Var.g;
                        int i4 = ul8Var.h;
                        boolean z2 = ul8Var.i;
                        zye zyeVar = ul8Var.j;
                        int i5 = ul8Var.k;
                        dpf dpfVar = ul8Var.l;
                        ex6 ex6Var = ul8Var.m;
                        float f = ul8Var.n;
                        float f2 = ul8Var.o;
                        int i6 = ul8Var.p;
                        i10 i10Var = ul8Var.q;
                        w43 w43Var = ul8Var.r;
                        qg3 qg3Var = ul8Var.s;
                        int i7 = ul8Var.t;
                        boolean z3 = ul8Var.u;
                        boolean z4 = ul8Var.v;
                        int i8 = ul8Var.w;
                        boolean z5 = ul8Var.x;
                        boolean z6 = ul8Var.y;
                        int i9 = ul8Var.z;
                        int i10 = ul8Var.A;
                        ex6 ex6Var2 = ul8Var.B;
                        long j = ul8Var.C;
                        long j2 = ul8Var.D;
                        long j3 = ul8Var.E;
                        t8f t8fVar = ul8Var.F;
                        r8f r8fVar2 = ul8Var.G;
                        try {
                            if (!zyeVar.p()) {
                                r8fVar = r8fVar2;
                                if (vdaVar.a.b >= zyeVar.o()) {
                                    z = false;
                                    a7i.q(z);
                                    a.s = new ul8(n74Var, i2, vdaVar, ml8Var, ml8Var2, i3, xk8Var, i4, z2, dpfVar, zyeVar, i5, ex6Var, f, f2, i10Var, i6, w43Var, qg3Var, i7, z3, z4, i8, i9, i10, z5, z6, ex6Var2, j, j2, j3, t8fVar, r8fVar);
                                    a.c.a(true, true);
                                    g27 g27Var = (g27) a.h.l.e;
                                    n17 n17Var = g27Var.j;
                                    n17Var.t();
                                    g27Var.q0(n17Var.t);
                                    return;
                                }
                            } else {
                                r8fVar = r8fVar2;
                            }
                            g27 g27Var2 = (g27) a.h.l.e;
                            n17 n17Var2 = g27Var2.j;
                            n17Var2.t();
                            g27Var2.q0(n17Var2.t);
                            return;
                        } catch (RemoteException e) {
                            log.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        a7i.q(z);
                        a.s = new ul8(n74Var, i2, vdaVar, ml8Var, ml8Var2, i3, xk8Var, i4, z2, dpfVar, zyeVar, i5, ex6Var, f, f2, i10Var, i6, w43Var, qg3Var, i7, z3, z4, i8, i9, i10, z5, z6, ex6Var2, j, j2, j3, t8fVar, r8fVar);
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
    public final void G(wd9 wd9Var) {
        byte b = this.a;
    }

    @Override
    public final void I(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void K(xk8 xk8Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    if (((yl8) ((WeakReference) this.c).get()) != null) {
                        ul8 ul8Var = a.s;
                        n74 n74Var = ul8Var.a;
                        int i = ul8Var.b;
                        vda vdaVar = ul8Var.c;
                        ml8 ml8Var = ul8Var.d;
                        ml8 ml8Var2 = ul8Var.e;
                        int i2 = ul8Var.f;
                        int i3 = ul8Var.h;
                        boolean z2 = ul8Var.i;
                        zye zyeVar = ul8Var.j;
                        int i4 = ul8Var.k;
                        dpf dpfVar = ul8Var.l;
                        ex6 ex6Var = ul8Var.m;
                        float f = ul8Var.n;
                        float f2 = ul8Var.o;
                        int i5 = ul8Var.p;
                        i10 i10Var = ul8Var.q;
                        w43 w43Var = ul8Var.r;
                        qg3 qg3Var = ul8Var.s;
                        int i6 = ul8Var.t;
                        boolean z3 = ul8Var.u;
                        boolean z4 = ul8Var.v;
                        int i7 = ul8Var.w;
                        boolean z5 = ul8Var.x;
                        boolean z6 = ul8Var.y;
                        int i8 = ul8Var.z;
                        int i9 = ul8Var.A;
                        ex6 ex6Var2 = ul8Var.B;
                        long j = ul8Var.C;
                        long j2 = ul8Var.D;
                        long j3 = ul8Var.E;
                        t8f t8fVar = ul8Var.F;
                        r8f r8fVar = ul8Var.G;
                        if (!zyeVar.p() && vdaVar.a.b >= zyeVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        a7i.q(z);
                        a.s = new ul8(n74Var, i, vdaVar, ml8Var, ml8Var2, i2, xk8Var, i3, z2, dpfVar, zyeVar, i4, ex6Var, f, f2, i10Var, i5, w43Var, qg3Var, i6, z3, z4, i7, i8, i9, z5, z6, ex6Var2, j, j2, j3, t8fVar, r8fVar);
                        a.c.a(true, true);
                        try {
                            g27 g27Var = (g27) a.h.l.e;
                            n17 n17Var = g27Var.j;
                            n17Var.t();
                            g27Var.q0(n17Var.t);
                            return;
                        } catch (RemoteException e) {
                            log.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(jl8 jl8Var) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    if (((yl8) ((WeakReference) this.c).get()) != null) {
                        a.f(jl8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void M(ij7 ij7Var) {
        byte b = this.a;
    }

    @Override
    public final void N(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    if (((yl8) ((WeakReference) this.c).get()) != null) {
                        a.d(new fn0(i, i2, (byte) 3));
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
                e84 e84Var = (e84) this.b;
                bs6 bs6Var = (bs6) obj;
                zv5 zv5Var = bs6Var.e;
                if (z) {
                    bs6Var.c = e84Var.k();
                } else {
                    long k = e84Var.k();
                    long j = bs6Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        bs6Var.d(j, k);
                    }
                    bs6Var.c = -9223372036854775807L;
                }
                pm.r(zv5Var);
                if (!z) {
                    pm.i3(zv5Var, 60000L);
                    return;
                }
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    if (((yl8) ((WeakReference) obj).get()) != null) {
                        ul8 ul8Var = a.s;
                        n74 n74Var = ul8Var.a;
                        int i = ul8Var.b;
                        vda vdaVar = ul8Var.c;
                        ml8 ml8Var = ul8Var.d;
                        ml8 ml8Var2 = ul8Var.e;
                        int i2 = ul8Var.f;
                        xk8 xk8Var = ul8Var.g;
                        int i3 = ul8Var.h;
                        boolean z3 = ul8Var.i;
                        zye zyeVar = ul8Var.j;
                        int i4 = ul8Var.k;
                        dpf dpfVar = ul8Var.l;
                        ex6 ex6Var = ul8Var.m;
                        float f = ul8Var.n;
                        float f2 = ul8Var.o;
                        int i5 = ul8Var.p;
                        i10 i10Var = ul8Var.q;
                        w43 w43Var = ul8Var.r;
                        qg3 qg3Var = ul8Var.s;
                        int i6 = ul8Var.t;
                        boolean z4 = ul8Var.u;
                        boolean z5 = ul8Var.v;
                        int i7 = ul8Var.w;
                        boolean z6 = ul8Var.y;
                        int i8 = ul8Var.z;
                        int i9 = ul8Var.A;
                        ex6 ex6Var2 = ul8Var.B;
                        long j2 = ul8Var.C;
                        long j3 = ul8Var.D;
                        long j4 = ul8Var.E;
                        t8f t8fVar = ul8Var.F;
                        r8f r8fVar = ul8Var.G;
                        if (!zyeVar.p() && vdaVar.a.b >= zyeVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        a7i.q(z2);
                        a.s = new ul8(n74Var, i, vdaVar, ml8Var, ml8Var2, i2, xk8Var, i3, z3, dpfVar, zyeVar, i4, ex6Var, f, f2, i10Var, i5, w43Var, qg3Var, i6, z4, z5, i7, i8, i9, z, z6, ex6Var2, j2, j3, j4, t8fVar, r8fVar);
                        a.c.a(true, true);
                        try {
                            g27 g27Var = (g27) a.h.l.e;
                            n17 n17Var = g27Var.j;
                            n17Var.t();
                            g27Var.q0(n17Var.t);
                        } catch (RemoteException e) {
                            log.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final n17 a() {
        return (n17) ((WeakReference) this.b).get();
    }

    @Override
    public final void d(int i) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    if (((yl8) ((WeakReference) this.c).get()) != null) {
                        ul8 ul8Var = a.s;
                        n74 n74Var = ul8Var.a;
                        int i2 = ul8Var.b;
                        vda vdaVar = ul8Var.c;
                        ml8 ml8Var = ul8Var.d;
                        ml8 ml8Var2 = ul8Var.e;
                        int i3 = ul8Var.f;
                        xk8 xk8Var = ul8Var.g;
                        int i4 = ul8Var.h;
                        boolean z2 = ul8Var.i;
                        zye zyeVar = ul8Var.j;
                        int i5 = ul8Var.k;
                        dpf dpfVar = ul8Var.l;
                        ex6 ex6Var = ul8Var.m;
                        float f = ul8Var.n;
                        float f2 = ul8Var.o;
                        i10 i10Var = ul8Var.q;
                        w43 w43Var = ul8Var.r;
                        qg3 qg3Var = ul8Var.s;
                        int i6 = ul8Var.t;
                        boolean z3 = ul8Var.u;
                        boolean z4 = ul8Var.v;
                        int i7 = ul8Var.w;
                        boolean z5 = ul8Var.x;
                        boolean z6 = ul8Var.y;
                        int i8 = ul8Var.z;
                        int i9 = ul8Var.A;
                        ex6 ex6Var2 = ul8Var.B;
                        long j = ul8Var.C;
                        long j2 = ul8Var.D;
                        long j3 = ul8Var.E;
                        t8f t8fVar = ul8Var.F;
                        r8f r8fVar = ul8Var.G;
                        if (!zyeVar.p() && vdaVar.a.b >= zyeVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        a7i.q(z);
                        a.s = new ul8(n74Var, i2, vdaVar, ml8Var, ml8Var2, i3, xk8Var, i4, z2, dpfVar, zyeVar, i5, ex6Var, f, f2, i10Var, i, w43Var, qg3Var, i6, z3, z4, i7, i8, i9, z5, z6, ex6Var2, j, j2, j3, t8fVar, r8fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            log.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void e(dpf dpfVar) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    ul8 ul8Var = a.s;
                    n74 n74Var = ul8Var.a;
                    int i = ul8Var.b;
                    vda vdaVar = ul8Var.c;
                    ml8 ml8Var = ul8Var.d;
                    ml8 ml8Var2 = ul8Var.e;
                    int i2 = ul8Var.f;
                    xk8 xk8Var = ul8Var.g;
                    int i3 = ul8Var.h;
                    boolean z2 = ul8Var.i;
                    zye zyeVar = ul8Var.j;
                    int i4 = ul8Var.k;
                    ex6 ex6Var = ul8Var.m;
                    float f = ul8Var.n;
                    float f2 = ul8Var.o;
                    int i5 = ul8Var.p;
                    i10 i10Var = ul8Var.q;
                    w43 w43Var = ul8Var.r;
                    qg3 qg3Var = ul8Var.s;
                    int i6 = ul8Var.t;
                    boolean z3 = ul8Var.u;
                    boolean z4 = ul8Var.v;
                    int i7 = ul8Var.w;
                    boolean z5 = ul8Var.x;
                    boolean z6 = ul8Var.y;
                    int i8 = ul8Var.z;
                    int i9 = ul8Var.A;
                    ex6 ex6Var2 = ul8Var.B;
                    long j = ul8Var.C;
                    long j2 = ul8Var.D;
                    long j3 = ul8Var.E;
                    t8f t8fVar = ul8Var.F;
                    r8f r8fVar = ul8Var.G;
                    if (!zyeVar.p() && vdaVar.a.b >= zyeVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    a7i.q(z);
                    a.s = new ul8(n74Var, i, vdaVar, ml8Var, ml8Var2, i2, xk8Var, i3, z2, dpfVar, zyeVar, i4, ex6Var, f, f2, i10Var, i5, w43Var, qg3Var, i6, z3, z4, i7, i8, i9, z5, z6, ex6Var2, j, j2, j3, t8fVar, r8fVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        log.e("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    if (((yl8) ((WeakReference) this.c).get()) != null) {
                        ul8 ul8Var = a.s;
                        a.s = ul8Var.b(ul8Var.w, i, ul8Var.v);
                        a.c.a(true, true);
                        try {
                            g27 g27Var = (g27) a.h.l.e;
                            n17 n17Var = g27Var.j;
                            n17Var.t();
                            g27Var.q0(n17Var.t);
                            return;
                        } catch (RemoteException e) {
                            log.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void g(int i) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    if (((yl8) ((WeakReference) this.c).get()) != null) {
                        ul8 ul8Var = a.s;
                        n74 n74Var = ul8Var.a;
                        int i2 = ul8Var.b;
                        vda vdaVar = ul8Var.c;
                        ml8 ml8Var = ul8Var.d;
                        ml8 ml8Var2 = ul8Var.e;
                        int i3 = ul8Var.f;
                        xk8 xk8Var = ul8Var.g;
                        boolean z2 = ul8Var.i;
                        zye zyeVar = ul8Var.j;
                        int i4 = ul8Var.k;
                        dpf dpfVar = ul8Var.l;
                        ex6 ex6Var = ul8Var.m;
                        float f = ul8Var.n;
                        float f2 = ul8Var.o;
                        int i5 = ul8Var.p;
                        i10 i10Var = ul8Var.q;
                        w43 w43Var = ul8Var.r;
                        qg3 qg3Var = ul8Var.s;
                        int i6 = ul8Var.t;
                        boolean z3 = ul8Var.u;
                        boolean z4 = ul8Var.v;
                        int i7 = ul8Var.w;
                        boolean z5 = ul8Var.x;
                        boolean z6 = ul8Var.y;
                        int i8 = ul8Var.z;
                        int i9 = ul8Var.A;
                        ex6 ex6Var2 = ul8Var.B;
                        long j = ul8Var.C;
                        long j2 = ul8Var.D;
                        long j3 = ul8Var.E;
                        t8f t8fVar = ul8Var.F;
                        r8f r8fVar = ul8Var.G;
                        if (!zyeVar.p() && vdaVar.a.b >= zyeVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        a7i.q(z);
                        a.s = new ul8(n74Var, i2, vdaVar, ml8Var, ml8Var2, i3, xk8Var, i, z2, dpfVar, zyeVar, i4, ex6Var, f, f2, i10Var, i5, w43Var, qg3Var, i6, z3, z4, i7, i8, i9, z5, z6, ex6Var2, j, j2, j3, t8fVar, r8fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.G(i);
                            return;
                        } catch (RemoteException e) {
                            log.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void h(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void i(kl8 kl8Var) {
        byte b = this.a;
    }

    @Override
    public final void j(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
    }

    @Override
    public final void l(i10 i10Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    if (((yl8) ((WeakReference) this.c).get()) != null) {
                        ul8 ul8Var = a.s;
                        n74 n74Var = ul8Var.a;
                        int i = ul8Var.b;
                        vda vdaVar = ul8Var.c;
                        ml8 ml8Var = ul8Var.d;
                        ml8 ml8Var2 = ul8Var.e;
                        int i2 = ul8Var.f;
                        xk8 xk8Var = ul8Var.g;
                        int i3 = ul8Var.h;
                        boolean z2 = ul8Var.i;
                        zye zyeVar = ul8Var.j;
                        int i4 = ul8Var.k;
                        dpf dpfVar = ul8Var.l;
                        ex6 ex6Var = ul8Var.m;
                        float f = ul8Var.n;
                        float f2 = ul8Var.o;
                        int i5 = ul8Var.p;
                        w43 w43Var = ul8Var.r;
                        qg3 qg3Var = ul8Var.s;
                        int i6 = ul8Var.t;
                        boolean z3 = ul8Var.u;
                        boolean z4 = ul8Var.v;
                        int i7 = ul8Var.w;
                        boolean z5 = ul8Var.x;
                        boolean z6 = ul8Var.y;
                        int i8 = ul8Var.z;
                        int i9 = ul8Var.A;
                        ex6 ex6Var2 = ul8Var.B;
                        long j = ul8Var.C;
                        long j2 = ul8Var.D;
                        long j3 = ul8Var.E;
                        t8f t8fVar = ul8Var.F;
                        r8f r8fVar = ul8Var.G;
                        if (!zyeVar.p() && vdaVar.a.b >= zyeVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        a7i.q(z);
                        a.s = new ul8(n74Var, i, vdaVar, ml8Var, ml8Var2, i2, xk8Var, i3, z2, dpfVar, zyeVar, i4, ex6Var, f, f2, i10Var, i5, w43Var, qg3Var, i6, z3, z4, i7, i8, i9, z5, z6, ex6Var2, j, j2, j3, t8fVar, r8fVar);
                        a.c.a(true, true);
                        try {
                            g27 g27Var = (g27) a.h.l.e;
                            n17 n17Var = g27Var.j;
                            n17Var.t();
                            n17Var.t.H().getClass();
                            ((u07) g27Var.p.b).a.setPlaybackToLocal(i10Var.b());
                            return;
                        } catch (RemoteException e) {
                            log.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(r8f r8fVar) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    if (((yl8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(r8fVar);
                        a.c.a(true, true);
                        a.d(new qf6(r8fVar, (byte) 21));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(boolean z) {
        boolean z2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    if (((yl8) ((WeakReference) this.c).get()) != null) {
                        ul8 ul8Var = a.s;
                        n74 n74Var = ul8Var.a;
                        int i = ul8Var.b;
                        vda vdaVar = ul8Var.c;
                        ml8 ml8Var = ul8Var.d;
                        ml8 ml8Var2 = ul8Var.e;
                        int i2 = ul8Var.f;
                        xk8 xk8Var = ul8Var.g;
                        int i3 = ul8Var.h;
                        boolean z3 = ul8Var.i;
                        zye zyeVar = ul8Var.j;
                        int i4 = ul8Var.k;
                        dpf dpfVar = ul8Var.l;
                        ex6 ex6Var = ul8Var.m;
                        float f = ul8Var.n;
                        float f2 = ul8Var.o;
                        int i5 = ul8Var.p;
                        i10 i10Var = ul8Var.q;
                        w43 w43Var = ul8Var.r;
                        qg3 qg3Var = ul8Var.s;
                        int i6 = ul8Var.t;
                        boolean z4 = ul8Var.u;
                        boolean z5 = ul8Var.v;
                        int i7 = ul8Var.w;
                        boolean z6 = ul8Var.x;
                        int i8 = ul8Var.z;
                        int i9 = ul8Var.A;
                        ex6 ex6Var2 = ul8Var.B;
                        long j = ul8Var.C;
                        long j2 = ul8Var.D;
                        long j3 = ul8Var.E;
                        t8f t8fVar = ul8Var.F;
                        r8f r8fVar = ul8Var.G;
                        if (!zyeVar.p() && vdaVar.a.b >= zyeVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        a7i.q(z2);
                        a.s = new ul8(n74Var, i, vdaVar, ml8Var, ml8Var2, i2, xk8Var, i3, z3, dpfVar, zyeVar, i4, ex6Var, f, f2, i10Var, i5, w43Var, qg3Var, i6, z4, z5, i7, i8, i9, z6, z, ex6Var2, j, j2, j3, t8fVar, r8fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            log.e("MediaSessionImpl", "Exception in using media1 API", e);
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
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    oh2 oh2Var = a.g.b;
                    vr5 t = oh2Var.t();
                    for (int i = 0; i < t.size(); i++) {
                        l07 l07Var = (l07) t.get(i);
                        oh2Var.O();
                        et2 et2Var = (et2) ((cu) oh2Var.c).get(l07Var);
                        a.c(l07Var, new qf6((byte) 20));
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void p(int i, boolean z) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    if (((yl8) ((WeakReference) this.c).get()) != null) {
                        ul8 ul8Var = a.s;
                        a.s = ul8Var.b(i, ul8Var.z, z);
                        a.c.a(true, true);
                        try {
                            g27 g27Var = (g27) a.h.l.e;
                            n17 n17Var = g27Var.j;
                            n17Var.t();
                            g27Var.q0(n17Var.t);
                            return;
                        } catch (RemoteException e) {
                            log.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(float f) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    ul8 ul8Var = a.s;
                    n74 n74Var = ul8Var.a;
                    int i = ul8Var.b;
                    vda vdaVar = ul8Var.c;
                    ml8 ml8Var = ul8Var.d;
                    ml8 ml8Var2 = ul8Var.e;
                    int i2 = ul8Var.f;
                    xk8 xk8Var = ul8Var.g;
                    int i3 = ul8Var.h;
                    boolean z2 = ul8Var.i;
                    zye zyeVar = ul8Var.j;
                    int i4 = ul8Var.k;
                    dpf dpfVar = ul8Var.l;
                    ex6 ex6Var = ul8Var.m;
                    float f2 = ul8Var.n;
                    int i5 = ul8Var.p;
                    i10 i10Var = ul8Var.q;
                    w43 w43Var = ul8Var.r;
                    qg3 qg3Var = ul8Var.s;
                    int i6 = ul8Var.t;
                    boolean z3 = ul8Var.u;
                    boolean z4 = ul8Var.v;
                    int i7 = ul8Var.w;
                    boolean z5 = ul8Var.x;
                    boolean z6 = ul8Var.y;
                    int i8 = ul8Var.z;
                    int i9 = ul8Var.A;
                    ex6 ex6Var2 = ul8Var.B;
                    long j = ul8Var.C;
                    long j2 = ul8Var.D;
                    long j3 = ul8Var.E;
                    t8f t8fVar = ul8Var.F;
                    r8f r8fVar = ul8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!zyeVar.p() && vdaVar.a.b >= zyeVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    a7i.q(z);
                    a.s = new ul8(n74Var, i, vdaVar, ml8Var, ml8Var2, i2, xk8Var, i3, z2, dpfVar, zyeVar, i4, ex6Var, f, f2, i10Var, i5, w43Var, qg3Var, i6, z3, z4, i7, i8, i9, z5, z6, ex6Var2, j, j2, j3, t8fVar, r8fVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        log.e("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(int i, ww6 ww6Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    if (((yl8) ((WeakReference) this.c).get()) != null) {
                        ul8 ul8Var = a.s;
                        n74 n74Var = ul8Var.a;
                        vda vdaVar = ul8Var.c;
                        ml8 ml8Var = ul8Var.d;
                        ml8 ml8Var2 = ul8Var.e;
                        int i2 = ul8Var.f;
                        xk8 xk8Var = ul8Var.g;
                        int i3 = ul8Var.h;
                        boolean z2 = ul8Var.i;
                        zye zyeVar = ul8Var.j;
                        int i4 = ul8Var.k;
                        dpf dpfVar = ul8Var.l;
                        ex6 ex6Var = ul8Var.m;
                        float f = ul8Var.n;
                        float f2 = ul8Var.o;
                        int i5 = ul8Var.p;
                        i10 i10Var = ul8Var.q;
                        w43 w43Var = ul8Var.r;
                        qg3 qg3Var = ul8Var.s;
                        int i6 = ul8Var.t;
                        boolean z3 = ul8Var.u;
                        boolean z4 = ul8Var.v;
                        int i7 = ul8Var.w;
                        boolean z5 = ul8Var.x;
                        boolean z6 = ul8Var.y;
                        int i8 = ul8Var.z;
                        int i9 = ul8Var.A;
                        ex6 ex6Var2 = ul8Var.B;
                        long j = ul8Var.C;
                        long j2 = ul8Var.D;
                        long j3 = ul8Var.E;
                        t8f t8fVar = ul8Var.F;
                        r8f r8fVar = ul8Var.G;
                        if (!zyeVar.p() && vdaVar.a.b >= zyeVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        a7i.q(z);
                        a.s = new ul8(n74Var, i, vdaVar, ml8Var, ml8Var2, i2, xk8Var, i3, z2, dpfVar, zyeVar, i4, ex6Var, f, f2, i10Var, i5, w43Var, qg3Var, i6, z3, z4, i7, i8, i9, z5, z6, ex6Var2, j, j2, j3, t8fVar, r8fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.A(ww6Var);
                            return;
                        } catch (RemoteException e) {
                            log.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void t(int i) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    yl8 yl8Var = (yl8) ((WeakReference) this.c).get();
                    if (yl8Var != null) {
                        ul8 ul8Var = a.s;
                        n74 U = yl8Var.U();
                        int i2 = ul8Var.b;
                        vda vdaVar = ul8Var.c;
                        ml8 ml8Var = ul8Var.d;
                        ml8 ml8Var2 = ul8Var.e;
                        int i3 = ul8Var.f;
                        xk8 xk8Var = ul8Var.g;
                        int i4 = ul8Var.h;
                        boolean z2 = ul8Var.i;
                        zye zyeVar = ul8Var.j;
                        int i5 = ul8Var.k;
                        dpf dpfVar = ul8Var.l;
                        ex6 ex6Var = ul8Var.m;
                        float f = ul8Var.n;
                        float f2 = ul8Var.o;
                        int i6 = ul8Var.p;
                        i10 i10Var = ul8Var.q;
                        w43 w43Var = ul8Var.r;
                        qg3 qg3Var = ul8Var.s;
                        int i7 = ul8Var.t;
                        boolean z3 = ul8Var.u;
                        boolean z4 = ul8Var.v;
                        int i8 = ul8Var.w;
                        boolean z5 = ul8Var.y;
                        int i9 = ul8Var.z;
                        ex6 ex6Var2 = ul8Var.B;
                        long j = ul8Var.C;
                        long j2 = ul8Var.D;
                        long j3 = ul8Var.E;
                        t8f t8fVar = ul8Var.F;
                        r8f r8fVar = ul8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i9 == 0) {
                            z6 = true;
                        }
                        if (!zyeVar.p() && vdaVar.a.b >= zyeVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        a7i.q(z);
                        a.s = new ul8(U, i2, vdaVar, ml8Var, ml8Var2, i3, xk8Var, i4, z2, dpfVar, zyeVar, i5, ex6Var, f, f2, i10Var, i6, w43Var, qg3Var, i7, z3, z4, i8, i9, i, z6, z5, ex6Var2, j, j2, j3, t8fVar, r8fVar);
                        a.c.a(true, true);
                        try {
                            x80 x80Var = a.h.l;
                            yl8Var.U();
                            g27 g27Var = (g27) x80Var.e;
                            n17 n17Var = g27Var.j;
                            n17Var.t();
                            g27Var.q0(n17Var.t);
                            return;
                        } catch (RemoteException e) {
                            log.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void v(boolean z) {
        boolean z2;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    if (((yl8) ((WeakReference) this.c).get()) != null) {
                        ul8 ul8Var = a.s;
                        n74 n74Var = ul8Var.a;
                        int i = ul8Var.b;
                        vda vdaVar = ul8Var.c;
                        ml8 ml8Var = ul8Var.d;
                        ml8 ml8Var2 = ul8Var.e;
                        int i2 = ul8Var.f;
                        xk8 xk8Var = ul8Var.g;
                        int i3 = ul8Var.h;
                        zye zyeVar = ul8Var.j;
                        int i4 = ul8Var.k;
                        dpf dpfVar = ul8Var.l;
                        ex6 ex6Var = ul8Var.m;
                        float f = ul8Var.n;
                        float f2 = ul8Var.o;
                        int i5 = ul8Var.p;
                        i10 i10Var = ul8Var.q;
                        w43 w43Var = ul8Var.r;
                        qg3 qg3Var = ul8Var.s;
                        int i6 = ul8Var.t;
                        boolean z3 = ul8Var.u;
                        boolean z4 = ul8Var.v;
                        int i7 = ul8Var.w;
                        boolean z5 = ul8Var.x;
                        boolean z6 = ul8Var.y;
                        int i8 = ul8Var.z;
                        int i9 = ul8Var.A;
                        ex6 ex6Var2 = ul8Var.B;
                        long j = ul8Var.C;
                        long j2 = ul8Var.D;
                        long j3 = ul8Var.E;
                        t8f t8fVar = ul8Var.F;
                        r8f r8fVar = ul8Var.G;
                        if (!zyeVar.p() && vdaVar.a.b >= zyeVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        a7i.q(z2);
                        a.s = new ul8(n74Var, i, vdaVar, ml8Var, ml8Var2, i2, xk8Var, i3, z, dpfVar, zyeVar, i4, ex6Var, f, f2, i10Var, i5, w43Var, qg3Var, i6, z3, z4, i7, i8, i9, z5, z6, ex6Var2, j, j2, j3, t8fVar, r8fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.H(z);
                            return;
                        } catch (RemoteException e) {
                            log.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void x(w43 w43Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                n17 a = a();
                if (a != null) {
                    a.t();
                    if (((yl8) ((WeakReference) this.c).get()) != null) {
                        ul8 ul8Var = a.s;
                        n74 n74Var = ul8Var.a;
                        int i = ul8Var.b;
                        vda vdaVar = ul8Var.c;
                        ml8 ml8Var = ul8Var.d;
                        ml8 ml8Var2 = ul8Var.e;
                        int i2 = ul8Var.f;
                        xk8 xk8Var = ul8Var.g;
                        int i3 = ul8Var.h;
                        boolean z2 = ul8Var.i;
                        zye zyeVar = ul8Var.j;
                        int i4 = ul8Var.k;
                        dpf dpfVar = ul8Var.l;
                        ex6 ex6Var = ul8Var.m;
                        float f = ul8Var.n;
                        float f2 = ul8Var.o;
                        int i5 = ul8Var.p;
                        i10 i10Var = ul8Var.q;
                        qg3 qg3Var = ul8Var.s;
                        int i6 = ul8Var.t;
                        boolean z3 = ul8Var.u;
                        boolean z4 = ul8Var.v;
                        int i7 = ul8Var.w;
                        boolean z5 = ul8Var.x;
                        boolean z6 = ul8Var.y;
                        int i8 = ul8Var.z;
                        int i9 = ul8Var.A;
                        ex6 ex6Var2 = ul8Var.B;
                        long j = ul8Var.C;
                        long j2 = ul8Var.D;
                        long j3 = ul8Var.E;
                        t8f t8fVar = ul8Var.F;
                        r8f r8fVar = ul8Var.G;
                        if (!zyeVar.p() && vdaVar.a.b >= zyeVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        a7i.q(z);
                        a.s = new ul8(n74Var, i, vdaVar, ml8Var, ml8Var2, i2, xk8Var, i3, z2, dpfVar, zyeVar, i4, ex6Var, f, f2, i10Var, i5, w43Var, qg3Var, i6, z3, z4, i7, i8, i9, z5, z6, ex6Var2, j, j2, j3, t8fVar, r8fVar);
                        a.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void z(t8f t8fVar) {
        byte b = this.a;
        Object obj = this.c;
        boolean z = false;
        switch (b) {
            case 0:
                pa0 pa0Var = (pa0) obj;
                ry ryVar = (ry) this.b;
                try {
                    ?? a = t8fVar.a(1);
                    int i = a;
                    if (t8fVar.a(2)) {
                        i = a + 1;
                    }
                    for (int i2 = 0; i2 < t8fVar.a.size(); i2++) {
                        int i3 = ((s8f) t8fVar.a.get(i2)).b.c;
                        if (i3 != 1 && i3 != 2) {
                            qp8.q(i3, "Unsupported track type: ", "ExoPlayerAssetLoader");
                        }
                    }
                    if (i > 0) {
                        ryVar.c(i);
                        ((e84) pa0Var.f).V(true);
                        return;
                    }
                    String str = "The asset loader has no audio or video track to output.";
                    String a2 = qdi.a((Context) pa0Var.c, ((tw3) pa0Var.d).a);
                    if (a2 != null && rj7.k(a2)) {
                        z = true;
                    }
                    if (z) {
                        str = "The asset loader has no audio or video track to output. Try setting an image duration on input image MediaItems.";
                    }
                    ryVar.a(b94.a(1001, new IllegalStateException(str)));
                    return;
                } catch (RuntimeException e) {
                    ryVar.a(b94.a(1000, e));
                    return;
                }
            case 1:
                return;
            default:
                n17 a3 = a();
                if (a3 != null) {
                    a3.t();
                    if (((yl8) ((WeakReference) obj).get()) != null) {
                        a3.s = a3.s.a(t8fVar);
                        a3.c.a(true, false);
                        a3.d(new qf6(t8fVar, (byte) 19));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public r74(Object obj, Object obj2, byte b) {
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

    private final void H(wd9 wd9Var) {
    }

    private final void H0(boolean z) {
    }

    private final void I0(boolean z) {
    }

    private final void J(w43 w43Var) {
    }

    private final void J0(boolean z) {
    }

    private final void K0(boolean z) {
    }

    private final void O(wd9 wd9Var) {
    }

    private final void O0(r8f r8fVar) {
    }

    private final void P0(r8f r8fVar) {
    }

    private final void Q(wd9 wd9Var) {
    }

    private final void Q0(t8f t8fVar) {
    }

    private final void R(kl8 kl8Var) {
    }

    private final void R0(dpf dpfVar) {
    }

    private final void S(kl8 kl8Var) {
    }

    private final void S0(dpf dpfVar) {
    }

    private final void T(kl8 kl8Var) {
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

    private final void b(i10 i10Var) {
    }

    private final void c(i10 i10Var) {
    }

    private final void c0(ex6 ex6Var) {
    }

    private final void d0(ex6 ex6Var) {
    }

    private final void e0(ij7 ij7Var) {
    }

    private final void f0(ij7 ij7Var) {
    }

    private final void g0(ij7 ij7Var) {
    }

    private final void j0(xk8 xk8Var) {
    }

    private final void k0(xk8 xk8Var) {
    }

    private final void l0(int i) {
    }

    private final void m0(int i) {
    }

    private final void n(int i) {
    }

    private final void n0(int i) {
    }

    private final void o0(int i) {
    }

    private final void p0(n74 n74Var) {
    }

    private final void q0(n74 n74Var) {
    }

    private final void r0(n74 n74Var) {
    }

    private final void s(int i) {
    }

    private final void s0(n74 n74Var) {
    }

    private final void u(jl8 jl8Var) {
    }

    private final void w(jl8 jl8Var) {
    }

    private final void w0(ex6 ex6Var) {
    }

    private final void x0(ex6 ex6Var) {
    }

    private final void y(w43 w43Var) {
    }

    private final void y0(int i) {
    }

    private final void L0(int i, int i2) {
    }

    private final void M0(int i, int i2) {
    }

    private final void N0(zye zyeVar, int i) {
    }

    private final void a0(int i, ww6 ww6Var) {
    }

    private final void b0(int i, ww6 ww6Var) {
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

    private final void z0(int i, ml8 ml8Var, ml8 ml8Var2) {
    }
}
