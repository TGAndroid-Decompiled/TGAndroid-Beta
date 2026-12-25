package defpackage;

import android.content.Context;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class ld4 implements cw8 {
    public final byte a;
    public final Object b;
    public final Object c;

    public ld4(ta7 ta7Var, pw8 pw8Var) {
        this.a = (byte) 2;
        this.b = new WeakReference(ta7Var);
        this.c = new WeakReference(pw8Var);
    }

    @Override
    public final void A(tlc tlcVar) {
        byte b = this.a;
        Object obj = this.c;
        boolean z = false;
        switch (b) {
            case 0:
                mb0 mb0Var = (mb0) obj;
                mz mzVar = (mz) this.b;
                try {
                    ?? a = tlcVar.a(1);
                    int i = a;
                    if (tlcVar.a(2)) {
                        i = a + 1;
                    }
                    for (int i2 = 0; i2 < tlcVar.a.size(); i2++) {
                        int i3 = ((slc) tlcVar.a.get(i2)).b.c;
                        if (i3 != 1 && i3 != 2) {
                            k09.q(i3, "Unsupported track type: ", "ExoPlayerAssetLoader");
                        }
                    }
                    if (i > 0) {
                        mzVar.c(i);
                        ((yd4) mb0Var.f).V(true);
                        return;
                    }
                    String str = "The asset loader has no audio or video track to output.";
                    String a2 = cpf.a((Context) mb0Var.c, ((o14) mb0Var.d).a);
                    if (a2 != null && lt7.k(a2)) {
                        z = true;
                    }
                    if (z) {
                        str = "The asset loader has no audio or video track to output. Try setting an image duration on input image MediaItems.";
                    }
                    mzVar.a(ve4.a(1001, new IllegalStateException(str)));
                    return;
                } catch (RuntimeException e) {
                    mzVar.a(ve4.a(1000, e));
                    return;
                }
            case 1:
                return;
            default:
                ta7 a3 = a();
                if (a3 != null) {
                    a3.t();
                    if (((pw8) ((WeakReference) obj).get()) != null) {
                        a3.s = a3.s.a(tlcVar);
                        a3.c.a(true, false);
                        a3.d(new to6(tlcVar, (byte) 19));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void B(int i, dw8 dw8Var, dw8 dw8Var2) {
        qlc qlcVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                i17 i17Var = (i17) obj;
                if (i == 1) {
                    long j = i17Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        i17Var.c(j, dw8Var.f);
                    }
                    if (((yd4) this.b).g()) {
                        j2 = dw8Var2.f;
                    }
                    i17Var.c = j2;
                    cn.r(i17Var.e);
                    return;
                }
                return;
            default:
                ta7 a = a();
                if (a != null) {
                    a.t();
                    if (((pw8) ((WeakReference) obj).get()) != null) {
                        lw8 lw8Var = a.s;
                        hd4 hd4Var = lw8Var.a;
                        int i2 = lw8Var.b;
                        zra zraVar = lw8Var.c;
                        ov8 ov8Var = lw8Var.g;
                        int i3 = lw8Var.h;
                        boolean z2 = lw8Var.i;
                        lbc lbcVar = lw8Var.j;
                        int i4 = lw8Var.k;
                        a2d a2dVar = lw8Var.l;
                        l67 l67Var = lw8Var.m;
                        float f = lw8Var.n;
                        float f2 = lw8Var.o;
                        int i5 = lw8Var.p;
                        e20 e20Var = lw8Var.q;
                        n93 n93Var = lw8Var.r;
                        jl3 jl3Var = lw8Var.s;
                        int i6 = lw8Var.t;
                        boolean z3 = lw8Var.u;
                        boolean z4 = lw8Var.v;
                        int i7 = lw8Var.w;
                        boolean z5 = lw8Var.x;
                        boolean z6 = lw8Var.y;
                        int i8 = lw8Var.z;
                        int i9 = lw8Var.A;
                        l67 l67Var2 = lw8Var.B;
                        long j3 = lw8Var.C;
                        long j4 = lw8Var.D;
                        long j5 = lw8Var.E;
                        tlc tlcVar = lw8Var.F;
                        qlc qlcVar2 = lw8Var.G;
                        try {
                            if (!lbcVar.p()) {
                                qlcVar = qlcVar2;
                                if (zraVar.a.b >= lbcVar.o()) {
                                    z = false;
                                    tjf.q(z);
                                    a.s = new lw8(hd4Var, i2, zraVar, dw8Var, dw8Var2, i, ov8Var, i3, z2, a2dVar, lbcVar, i4, l67Var, f, f2, e20Var, i5, n93Var, jl3Var, i6, z3, z4, i7, i8, i9, z5, z6, l67Var2, j3, j4, j5, tlcVar, qlcVar);
                                    a.c.a(true, true);
                                    lb7 lb7Var = (lb7) a.h.l.e;
                                    ta7 ta7Var = lb7Var.j;
                                    ta7Var.t();
                                    lb7Var.q0(ta7Var.t);
                                    return;
                                }
                            } else {
                                qlcVar = qlcVar2;
                            }
                            lb7 lb7Var2 = (lb7) a.h.l.e;
                            ta7 ta7Var2 = lb7Var2.j;
                            ta7Var2.t();
                            lb7Var2.q0(ta7Var2.t);
                            return;
                        } catch (RemoteException e) {
                            b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        tjf.q(z);
                        a.s = new lw8(hd4Var, i2, zraVar, dw8Var, dw8Var2, i, ov8Var, i3, z2, a2dVar, lbcVar, i4, l67Var, f, f2, e20Var, i5, n93Var, jl3Var, i6, z3, z4, i7, i8, i9, z5, z6, l67Var2, j3, j4, j5, tlcVar, qlcVar);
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
    public final void C(l67 l67Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ta7 a = a();
                if (a != null) {
                    a.t();
                    if (((pw8) ((WeakReference) this.c).get()) != null) {
                        lw8 lw8Var = a.s;
                        hd4 hd4Var = lw8Var.a;
                        int i = lw8Var.b;
                        zra zraVar = lw8Var.c;
                        dw8 dw8Var = lw8Var.d;
                        dw8 dw8Var2 = lw8Var.e;
                        int i2 = lw8Var.f;
                        ov8 ov8Var = lw8Var.g;
                        int i3 = lw8Var.h;
                        boolean z2 = lw8Var.i;
                        lbc lbcVar = lw8Var.j;
                        int i4 = lw8Var.k;
                        a2d a2dVar = lw8Var.l;
                        l67 l67Var2 = lw8Var.m;
                        float f = lw8Var.n;
                        float f2 = lw8Var.o;
                        int i5 = lw8Var.p;
                        e20 e20Var = lw8Var.q;
                        n93 n93Var = lw8Var.r;
                        jl3 jl3Var = lw8Var.s;
                        int i6 = lw8Var.t;
                        boolean z3 = lw8Var.u;
                        boolean z4 = lw8Var.v;
                        int i7 = lw8Var.w;
                        boolean z5 = lw8Var.x;
                        boolean z6 = lw8Var.y;
                        int i8 = lw8Var.z;
                        int i9 = lw8Var.A;
                        long j = lw8Var.C;
                        long j2 = lw8Var.D;
                        long j3 = lw8Var.E;
                        tlc tlcVar = lw8Var.F;
                        qlc qlcVar = lw8Var.G;
                        if (!lbcVar.p() && zraVar.a.b >= lbcVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        tjf.q(z);
                        a.s = new lw8(hd4Var, i, zraVar, dw8Var, dw8Var2, i2, ov8Var, i3, z2, a2dVar, lbcVar, i4, l67Var2, f, f2, e20Var, i5, n93Var, jl3Var, i6, z3, z4, i7, i8, i9, z5, z6, l67Var, j, j2, j3, tlcVar, qlcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.v();
                            return;
                        } catch (RemoteException e) {
                            b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void D(l67 l67Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ta7 a = a();
                if (a != null) {
                    a.t();
                    lw8 lw8Var = a.s;
                    hd4 hd4Var = lw8Var.a;
                    int i = lw8Var.b;
                    zra zraVar = lw8Var.c;
                    dw8 dw8Var = lw8Var.d;
                    dw8 dw8Var2 = lw8Var.e;
                    int i2 = lw8Var.f;
                    ov8 ov8Var = lw8Var.g;
                    int i3 = lw8Var.h;
                    boolean z2 = lw8Var.i;
                    lbc lbcVar = lw8Var.j;
                    int i4 = lw8Var.k;
                    a2d a2dVar = lw8Var.l;
                    float f = lw8Var.n;
                    float f2 = lw8Var.o;
                    int i5 = lw8Var.p;
                    e20 e20Var = lw8Var.q;
                    n93 n93Var = lw8Var.r;
                    jl3 jl3Var = lw8Var.s;
                    int i6 = lw8Var.t;
                    boolean z3 = lw8Var.u;
                    boolean z4 = lw8Var.v;
                    int i7 = lw8Var.w;
                    boolean z5 = lw8Var.x;
                    boolean z6 = lw8Var.y;
                    int i8 = lw8Var.z;
                    int i9 = lw8Var.A;
                    l67 l67Var2 = lw8Var.B;
                    long j = lw8Var.C;
                    long j2 = lw8Var.D;
                    long j3 = lw8Var.E;
                    tlc tlcVar = lw8Var.F;
                    qlc qlcVar = lw8Var.G;
                    if (!lbcVar.p() && zraVar.a.b >= lbcVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    tjf.q(z);
                    a.s = new lw8(hd4Var, i, zraVar, dw8Var, dw8Var2, i2, ov8Var, i3, z2, a2dVar, lbcVar, i4, l67Var, f, f2, e20Var, i5, n93Var, jl3Var, i6, z3, z4, i7, i8, i9, z5, z6, l67Var2, j, j2, j3, tlcVar, qlcVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.q(l67Var);
                        return;
                    } catch (RemoteException e) {
                        b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void E(lbc lbcVar, int i) {
        boolean z;
        byte b;
        dw8 dw8Var;
        tlc tlcVar;
        boolean z2;
        byte b2 = this.a;
        Object obj = this.c;
        switch (b2) {
            case 0:
                mz mzVar = (mz) this.b;
                mb0 mb0Var = (mb0) obj;
                try {
                    kbc kbcVar = new kbc();
                    lbcVar.n(0, kbcVar);
                    if (!kbcVar.j) {
                        if (mb0Var.a == 1) {
                            long j = kbcVar.l;
                            mb0Var.b = j;
                            if (j > 0 && j != -9223372036854775807L) {
                                b = 2;
                            } else {
                                b = 3;
                            }
                            mb0Var.a = b;
                            mzVar.f(j);
                        } else {
                            long j2 = mb0Var.b;
                            if (j2 != -9223372036854775807L) {
                                if (Math.abs(j2 - kbcVar.l) <= 20000) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                tjf.r(z, "Unexpected duration change: old=%s, new=%s", mb0Var.b, kbcVar.l);
                            }
                        }
                    }
                    return;
                } catch (RuntimeException e) {
                    mzVar.a(ve4.a(1000, e));
                    return;
                }
            case 1:
                return;
            default:
                ta7 a = a();
                if (a != null) {
                    a.t();
                    pw8 pw8Var = (pw8) ((WeakReference) obj).get();
                    if (pw8Var != null) {
                        zra R0 = pw8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            lw8 lw8Var = a.s;
                            hd4 hd4Var = lw8Var.a;
                            int i2 = lw8Var.b;
                            zra zraVar = lw8Var.c;
                            int i3 = lw8Var.f;
                            ov8 ov8Var = lw8Var.g;
                            int i4 = lw8Var.h;
                            boolean z3 = lw8Var.i;
                            lbc lbcVar2 = lw8Var.j;
                            int i5 = lw8Var.k;
                            a2d a2dVar = lw8Var.l;
                            l67 l67Var = lw8Var.m;
                            float f = lw8Var.n;
                            float f2 = lw8Var.o;
                            int i6 = lw8Var.p;
                            e20 e20Var = lw8Var.q;
                            n93 n93Var = lw8Var.r;
                            jl3 jl3Var = lw8Var.s;
                            int i7 = lw8Var.t;
                            boolean z4 = lw8Var.u;
                            boolean z5 = lw8Var.v;
                            int i8 = lw8Var.w;
                            boolean z6 = lw8Var.x;
                            boolean z7 = lw8Var.y;
                            int i9 = lw8Var.z;
                            int i10 = lw8Var.A;
                            l67 l67Var2 = lw8Var.B;
                            long j3 = lw8Var.C;
                            long j4 = lw8Var.D;
                            long j5 = lw8Var.E;
                            tlc tlcVar2 = lw8Var.F;
                            qlc qlcVar = lw8Var.G;
                            dw8 dw8Var2 = lw8Var.e;
                            dw8 dw8Var3 = R0.a;
                            if (!lbcVar2.p()) {
                                dw8Var = dw8Var2;
                                tlcVar = tlcVar2;
                                if (zraVar.a.b >= lbcVar2.o()) {
                                    z2 = false;
                                    tjf.q(z2);
                                    a.s = new lw8(hd4Var, i2, zraVar, dw8Var, dw8Var3, i3, ov8Var, i4, z3, a2dVar, lbcVar2, i5, l67Var, f, f2, e20Var, i6, n93Var, jl3Var, i7, z4, z5, i8, i9, i10, z6, z7, l67Var2, j3, j4, j5, tlcVar, qlcVar);
                                }
                            } else {
                                dw8Var = dw8Var2;
                                tlcVar = tlcVar2;
                            }
                            z2 = true;
                            tjf.q(z2);
                            a.s = new lw8(hd4Var, i2, zraVar, dw8Var, dw8Var3, i3, ov8Var, i4, z3, a2dVar, lbcVar2, i5, l67Var, f, f2, e20Var, i6, n93Var, jl3Var, i7, z4, z5, i8, i9, i10, z6, z7, l67Var2, j3, j4, j5, tlcVar, qlcVar);
                        }
                        a.s = a.s.c(lbcVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.t(lbcVar);
                            return;
                        } catch (RemoteException e2) {
                            b2e.e("MediaSessionImpl", "Exception in using media1 API", e2);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void F(hd4 hd4Var) {
        byte b = this.a;
    }

    @Override
    public final void G(hd4 hd4Var) {
        String str;
        qlc qlcVar;
        boolean z;
        switch (this.a) {
            case 0:
                Throwable cause = hd4Var.getCause();
                if ((cause instanceof je4) && ((je4) cause).a == 1) {
                    b2e.e("ExoPlayerAssetLoader", "Releasing the player timed out.", hd4Var);
                    return;
                }
                yp9 yp9Var = ve4.b;
                int i = hd4Var.a;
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
                Object obj = yp9Var.get(str);
                if (obj != null) {
                    num = obj;
                }
                ((mz) this.b).a(ve4.a(num.intValue(), hd4Var));
                return;
            case 1:
                return;
            default:
                ta7 a = a();
                if (a != null) {
                    a.t();
                    if (((pw8) ((WeakReference) this.c).get()) != null) {
                        lw8 lw8Var = a.s;
                        int i2 = lw8Var.b;
                        zra zraVar = lw8Var.c;
                        dw8 dw8Var = lw8Var.d;
                        dw8 dw8Var2 = lw8Var.e;
                        int i3 = lw8Var.f;
                        ov8 ov8Var = lw8Var.g;
                        int i4 = lw8Var.h;
                        boolean z2 = lw8Var.i;
                        lbc lbcVar = lw8Var.j;
                        int i5 = lw8Var.k;
                        a2d a2dVar = lw8Var.l;
                        l67 l67Var = lw8Var.m;
                        float f = lw8Var.n;
                        float f2 = lw8Var.o;
                        int i6 = lw8Var.p;
                        e20 e20Var = lw8Var.q;
                        n93 n93Var = lw8Var.r;
                        jl3 jl3Var = lw8Var.s;
                        int i7 = lw8Var.t;
                        boolean z3 = lw8Var.u;
                        boolean z4 = lw8Var.v;
                        int i8 = lw8Var.w;
                        boolean z5 = lw8Var.x;
                        boolean z6 = lw8Var.y;
                        int i9 = lw8Var.z;
                        int i10 = lw8Var.A;
                        l67 l67Var2 = lw8Var.B;
                        long j = lw8Var.C;
                        long j2 = lw8Var.D;
                        long j3 = lw8Var.E;
                        tlc tlcVar = lw8Var.F;
                        qlc qlcVar2 = lw8Var.G;
                        try {
                            if (!lbcVar.p()) {
                                qlcVar = qlcVar2;
                                if (zraVar.a.b >= lbcVar.o()) {
                                    z = false;
                                    tjf.q(z);
                                    a.s = new lw8(hd4Var, i2, zraVar, dw8Var, dw8Var2, i3, ov8Var, i4, z2, a2dVar, lbcVar, i5, l67Var, f, f2, e20Var, i6, n93Var, jl3Var, i7, z3, z4, i8, i9, i10, z5, z6, l67Var2, j, j2, j3, tlcVar, qlcVar);
                                    a.c.a(true, true);
                                    lb7 lb7Var = (lb7) a.h.l.e;
                                    ta7 ta7Var = lb7Var.j;
                                    ta7Var.t();
                                    lb7Var.q0(ta7Var.t);
                                    return;
                                }
                            } else {
                                qlcVar = qlcVar2;
                            }
                            lb7 lb7Var2 = (lb7) a.h.l.e;
                            ta7 ta7Var2 = lb7Var2.j;
                            ta7Var2.t();
                            lb7Var2.q0(ta7Var2.t);
                            return;
                        } catch (RemoteException e) {
                            b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        tjf.q(z);
                        a.s = new lw8(hd4Var, i2, zraVar, dw8Var, dw8Var2, i3, ov8Var, i4, z2, a2dVar, lbcVar, i5, l67Var, f, f2, e20Var, i6, n93Var, jl3Var, i7, z3, z4, i8, i9, i10, z5, z6, l67Var2, j, j2, j3, tlcVar, qlcVar);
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
    public final void H(zp9 zp9Var) {
        byte b = this.a;
    }

    @Override
    public final void I(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void K(ov8 ov8Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ta7 a = a();
                if (a != null) {
                    a.t();
                    if (((pw8) ((WeakReference) this.c).get()) != null) {
                        lw8 lw8Var = a.s;
                        hd4 hd4Var = lw8Var.a;
                        int i = lw8Var.b;
                        zra zraVar = lw8Var.c;
                        dw8 dw8Var = lw8Var.d;
                        dw8 dw8Var2 = lw8Var.e;
                        int i2 = lw8Var.f;
                        int i3 = lw8Var.h;
                        boolean z2 = lw8Var.i;
                        lbc lbcVar = lw8Var.j;
                        int i4 = lw8Var.k;
                        a2d a2dVar = lw8Var.l;
                        l67 l67Var = lw8Var.m;
                        float f = lw8Var.n;
                        float f2 = lw8Var.o;
                        int i5 = lw8Var.p;
                        e20 e20Var = lw8Var.q;
                        n93 n93Var = lw8Var.r;
                        jl3 jl3Var = lw8Var.s;
                        int i6 = lw8Var.t;
                        boolean z3 = lw8Var.u;
                        boolean z4 = lw8Var.v;
                        int i7 = lw8Var.w;
                        boolean z5 = lw8Var.x;
                        boolean z6 = lw8Var.y;
                        int i8 = lw8Var.z;
                        int i9 = lw8Var.A;
                        l67 l67Var2 = lw8Var.B;
                        long j = lw8Var.C;
                        long j2 = lw8Var.D;
                        long j3 = lw8Var.E;
                        tlc tlcVar = lw8Var.F;
                        qlc qlcVar = lw8Var.G;
                        if (!lbcVar.p() && zraVar.a.b >= lbcVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        tjf.q(z);
                        a.s = new lw8(hd4Var, i, zraVar, dw8Var, dw8Var2, i2, ov8Var, i3, z2, a2dVar, lbcVar, i4, l67Var, f, f2, e20Var, i5, n93Var, jl3Var, i6, z3, z4, i7, i8, i9, z5, z6, l67Var2, j, j2, j3, tlcVar, qlcVar);
                        a.c.a(true, true);
                        try {
                            lb7 lb7Var = (lb7) a.h.l.e;
                            ta7 ta7Var = lb7Var.j;
                            ta7Var.t();
                            lb7Var.q0(ta7Var.t);
                            return;
                        } catch (RemoteException e) {
                            b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(aw8 aw8Var) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ta7 a = a();
                if (a != null) {
                    a.t();
                    if (((pw8) ((WeakReference) this.c).get()) != null) {
                        a.f(aw8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void M(ct7 ct7Var) {
        byte b = this.a;
    }

    @Override
    public final void N(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ta7 a = a();
                if (a != null) {
                    a.t();
                    if (((pw8) ((WeakReference) this.c).get()) != null) {
                        a.d(new ko0(i, i2, (byte) 3));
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
                yd4 yd4Var = (yd4) this.b;
                i17 i17Var = (i17) obj;
                q46 q46Var = i17Var.e;
                if (z) {
                    i17Var.c = yd4Var.k();
                } else {
                    long k = yd4Var.k();
                    long j = i17Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        i17Var.c(j, k);
                    }
                    i17Var.c = -9223372036854775807L;
                }
                cn.r(q46Var);
                if (!z) {
                    cn.h3(q46Var, 60000L);
                    return;
                }
                return;
            default:
                ta7 a = a();
                if (a != null) {
                    a.t();
                    if (((pw8) ((WeakReference) obj).get()) != null) {
                        lw8 lw8Var = a.s;
                        hd4 hd4Var = lw8Var.a;
                        int i = lw8Var.b;
                        zra zraVar = lw8Var.c;
                        dw8 dw8Var = lw8Var.d;
                        dw8 dw8Var2 = lw8Var.e;
                        int i2 = lw8Var.f;
                        ov8 ov8Var = lw8Var.g;
                        int i3 = lw8Var.h;
                        boolean z3 = lw8Var.i;
                        lbc lbcVar = lw8Var.j;
                        int i4 = lw8Var.k;
                        a2d a2dVar = lw8Var.l;
                        l67 l67Var = lw8Var.m;
                        float f = lw8Var.n;
                        float f2 = lw8Var.o;
                        int i5 = lw8Var.p;
                        e20 e20Var = lw8Var.q;
                        n93 n93Var = lw8Var.r;
                        jl3 jl3Var = lw8Var.s;
                        int i6 = lw8Var.t;
                        boolean z4 = lw8Var.u;
                        boolean z5 = lw8Var.v;
                        int i7 = lw8Var.w;
                        boolean z6 = lw8Var.y;
                        int i8 = lw8Var.z;
                        int i9 = lw8Var.A;
                        l67 l67Var2 = lw8Var.B;
                        long j2 = lw8Var.C;
                        long j3 = lw8Var.D;
                        long j4 = lw8Var.E;
                        tlc tlcVar = lw8Var.F;
                        qlc qlcVar = lw8Var.G;
                        if (!lbcVar.p() && zraVar.a.b >= lbcVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        tjf.q(z2);
                        a.s = new lw8(hd4Var, i, zraVar, dw8Var, dw8Var2, i2, ov8Var, i3, z3, a2dVar, lbcVar, i4, l67Var, f, f2, e20Var, i5, n93Var, jl3Var, i6, z4, z5, i7, i8, i9, z, z6, l67Var2, j2, j3, j4, tlcVar, qlcVar);
                        a.c.a(true, true);
                        try {
                            lb7 lb7Var = (lb7) a.h.l.e;
                            ta7 ta7Var = lb7Var.j;
                            ta7Var.t();
                            lb7Var.q0(ta7Var.t);
                        } catch (RemoteException e) {
                            b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final ta7 a() {
        return (ta7) ((WeakReference) this.b).get();
    }

    @Override
    public final void b(a2d a2dVar) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ta7 a = a();
                if (a != null) {
                    a.t();
                    lw8 lw8Var = a.s;
                    hd4 hd4Var = lw8Var.a;
                    int i = lw8Var.b;
                    zra zraVar = lw8Var.c;
                    dw8 dw8Var = lw8Var.d;
                    dw8 dw8Var2 = lw8Var.e;
                    int i2 = lw8Var.f;
                    ov8 ov8Var = lw8Var.g;
                    int i3 = lw8Var.h;
                    boolean z2 = lw8Var.i;
                    lbc lbcVar = lw8Var.j;
                    int i4 = lw8Var.k;
                    l67 l67Var = lw8Var.m;
                    float f = lw8Var.n;
                    float f2 = lw8Var.o;
                    int i5 = lw8Var.p;
                    e20 e20Var = lw8Var.q;
                    n93 n93Var = lw8Var.r;
                    jl3 jl3Var = lw8Var.s;
                    int i6 = lw8Var.t;
                    boolean z3 = lw8Var.u;
                    boolean z4 = lw8Var.v;
                    int i7 = lw8Var.w;
                    boolean z5 = lw8Var.x;
                    boolean z6 = lw8Var.y;
                    int i8 = lw8Var.z;
                    int i9 = lw8Var.A;
                    l67 l67Var2 = lw8Var.B;
                    long j = lw8Var.C;
                    long j2 = lw8Var.D;
                    long j3 = lw8Var.E;
                    tlc tlcVar = lw8Var.F;
                    qlc qlcVar = lw8Var.G;
                    if (!lbcVar.p() && zraVar.a.b >= lbcVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    tjf.q(z);
                    a.s = new lw8(hd4Var, i, zraVar, dw8Var, dw8Var2, i2, ov8Var, i3, z2, a2dVar, lbcVar, i4, l67Var, f, f2, e20Var, i5, n93Var, jl3Var, i6, z3, z4, i7, i8, i9, z5, z6, l67Var2, j, j2, j3, tlcVar, qlcVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                ta7 a = a();
                if (a != null) {
                    a.t();
                    if (((pw8) ((WeakReference) this.c).get()) != null) {
                        lw8 lw8Var = a.s;
                        a.s = lw8Var.b(lw8Var.w, i, lw8Var.v);
                        a.c.a(true, true);
                        try {
                            lb7 lb7Var = (lb7) a.h.l.e;
                            ta7 ta7Var = lb7Var.j;
                            ta7Var.t();
                            lb7Var.q0(ta7Var.t);
                            return;
                        } catch (RemoteException e) {
                            b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void d(bw8 bw8Var) {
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
                ta7 a = a();
                if (a != null) {
                    a.t();
                    if (((pw8) ((WeakReference) this.c).get()) != null) {
                        lw8 lw8Var = a.s;
                        hd4 hd4Var = lw8Var.a;
                        int i2 = lw8Var.b;
                        zra zraVar = lw8Var.c;
                        dw8 dw8Var = lw8Var.d;
                        dw8 dw8Var2 = lw8Var.e;
                        int i3 = lw8Var.f;
                        ov8 ov8Var = lw8Var.g;
                        boolean z2 = lw8Var.i;
                        lbc lbcVar = lw8Var.j;
                        int i4 = lw8Var.k;
                        a2d a2dVar = lw8Var.l;
                        l67 l67Var = lw8Var.m;
                        float f = lw8Var.n;
                        float f2 = lw8Var.o;
                        int i5 = lw8Var.p;
                        e20 e20Var = lw8Var.q;
                        n93 n93Var = lw8Var.r;
                        jl3 jl3Var = lw8Var.s;
                        int i6 = lw8Var.t;
                        boolean z3 = lw8Var.u;
                        boolean z4 = lw8Var.v;
                        int i7 = lw8Var.w;
                        boolean z5 = lw8Var.x;
                        boolean z6 = lw8Var.y;
                        int i8 = lw8Var.z;
                        int i9 = lw8Var.A;
                        l67 l67Var2 = lw8Var.B;
                        long j = lw8Var.C;
                        long j2 = lw8Var.D;
                        long j3 = lw8Var.E;
                        tlc tlcVar = lw8Var.F;
                        qlc qlcVar = lw8Var.G;
                        if (!lbcVar.p() && zraVar.a.b >= lbcVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        tjf.q(z);
                        a.s = new lw8(hd4Var, i2, zraVar, dw8Var, dw8Var2, i3, ov8Var, i, z2, a2dVar, lbcVar, i4, l67Var, f, f2, e20Var, i5, n93Var, jl3Var, i6, z3, z4, i7, i8, i9, z5, z6, l67Var2, j, j2, j3, tlcVar, qlcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.r(i);
                            return;
                        } catch (RemoteException e) {
                            b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                ta7 a = a();
                if (a != null) {
                    a.t();
                    if (((pw8) ((WeakReference) this.c).get()) != null) {
                        lw8 lw8Var = a.s;
                        hd4 hd4Var = lw8Var.a;
                        int i2 = lw8Var.b;
                        zra zraVar = lw8Var.c;
                        dw8 dw8Var = lw8Var.d;
                        dw8 dw8Var2 = lw8Var.e;
                        int i3 = lw8Var.f;
                        ov8 ov8Var = lw8Var.g;
                        int i4 = lw8Var.h;
                        boolean z2 = lw8Var.i;
                        lbc lbcVar = lw8Var.j;
                        int i5 = lw8Var.k;
                        a2d a2dVar = lw8Var.l;
                        l67 l67Var = lw8Var.m;
                        float f = lw8Var.n;
                        float f2 = lw8Var.o;
                        e20 e20Var = lw8Var.q;
                        n93 n93Var = lw8Var.r;
                        jl3 jl3Var = lw8Var.s;
                        int i6 = lw8Var.t;
                        boolean z3 = lw8Var.u;
                        boolean z4 = lw8Var.v;
                        int i7 = lw8Var.w;
                        boolean z5 = lw8Var.x;
                        boolean z6 = lw8Var.y;
                        int i8 = lw8Var.z;
                        int i9 = lw8Var.A;
                        l67 l67Var2 = lw8Var.B;
                        long j = lw8Var.C;
                        long j2 = lw8Var.D;
                        long j3 = lw8Var.E;
                        tlc tlcVar = lw8Var.F;
                        qlc qlcVar = lw8Var.G;
                        if (!lbcVar.p() && zraVar.a.b >= lbcVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        tjf.q(z);
                        a.s = new lw8(hd4Var, i2, zraVar, dw8Var, dw8Var2, i3, ov8Var, i4, z2, a2dVar, lbcVar, i5, l67Var, f, f2, e20Var, i, n93Var, jl3Var, i6, z3, z4, i7, i8, i9, z5, z6, l67Var2, j, j2, j3, tlcVar, qlcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void j(boolean z) {
        byte b = this.a;
    }

    @Override
    public final void l(e20 e20Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ta7 a = a();
                if (a != null) {
                    a.t();
                    if (((pw8) ((WeakReference) this.c).get()) != null) {
                        lw8 lw8Var = a.s;
                        hd4 hd4Var = lw8Var.a;
                        int i = lw8Var.b;
                        zra zraVar = lw8Var.c;
                        dw8 dw8Var = lw8Var.d;
                        dw8 dw8Var2 = lw8Var.e;
                        int i2 = lw8Var.f;
                        ov8 ov8Var = lw8Var.g;
                        int i3 = lw8Var.h;
                        boolean z2 = lw8Var.i;
                        lbc lbcVar = lw8Var.j;
                        int i4 = lw8Var.k;
                        a2d a2dVar = lw8Var.l;
                        l67 l67Var = lw8Var.m;
                        float f = lw8Var.n;
                        float f2 = lw8Var.o;
                        int i5 = lw8Var.p;
                        n93 n93Var = lw8Var.r;
                        jl3 jl3Var = lw8Var.s;
                        int i6 = lw8Var.t;
                        boolean z3 = lw8Var.u;
                        boolean z4 = lw8Var.v;
                        int i7 = lw8Var.w;
                        boolean z5 = lw8Var.x;
                        boolean z6 = lw8Var.y;
                        int i8 = lw8Var.z;
                        int i9 = lw8Var.A;
                        l67 l67Var2 = lw8Var.B;
                        long j = lw8Var.C;
                        long j2 = lw8Var.D;
                        long j3 = lw8Var.E;
                        tlc tlcVar = lw8Var.F;
                        qlc qlcVar = lw8Var.G;
                        if (!lbcVar.p() && zraVar.a.b >= lbcVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        tjf.q(z);
                        a.s = new lw8(hd4Var, i, zraVar, dw8Var, dw8Var2, i2, ov8Var, i3, z2, a2dVar, lbcVar, i4, l67Var, f, f2, e20Var, i5, n93Var, jl3Var, i6, z3, z4, i7, i8, i9, z5, z6, l67Var2, j, j2, j3, tlcVar, qlcVar);
                        a.c.a(true, true);
                        try {
                            lb7 lb7Var = (lb7) a.h.l.e;
                            ta7 ta7Var = lb7Var.j;
                            ta7Var.t();
                            ta7Var.t.H().getClass();
                            ((ba7) lb7Var.p.b).a.setPlaybackToLocal(e20Var.b());
                            return;
                        } catch (RemoteException e) {
                            b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void n(qlc qlcVar) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ta7 a = a();
                if (a != null) {
                    a.t();
                    if (((pw8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(qlcVar);
                        a.c.a(true, true);
                        a.d(new to6(qlcVar, (byte) 21));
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
                ta7 a = a();
                if (a != null) {
                    a.t();
                    ma7 ma7Var = a.g.b;
                    x06 P = ma7Var.P();
                    for (int i = 0; i < P.size(); i++) {
                        s97 s97Var = (s97) P.get(i);
                        ma7Var.J0();
                        rx2 rx2Var = (rx2) ((ru) ma7Var.c).get(s97Var);
                        a.c(s97Var, new to6((byte) 20));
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
                ta7 a = a();
                if (a != null) {
                    a.t();
                    if (((pw8) ((WeakReference) this.c).get()) != null) {
                        lw8 lw8Var = a.s;
                        hd4 hd4Var = lw8Var.a;
                        int i = lw8Var.b;
                        zra zraVar = lw8Var.c;
                        dw8 dw8Var = lw8Var.d;
                        dw8 dw8Var2 = lw8Var.e;
                        int i2 = lw8Var.f;
                        ov8 ov8Var = lw8Var.g;
                        int i3 = lw8Var.h;
                        boolean z3 = lw8Var.i;
                        lbc lbcVar = lw8Var.j;
                        int i4 = lw8Var.k;
                        a2d a2dVar = lw8Var.l;
                        l67 l67Var = lw8Var.m;
                        float f = lw8Var.n;
                        float f2 = lw8Var.o;
                        int i5 = lw8Var.p;
                        e20 e20Var = lw8Var.q;
                        n93 n93Var = lw8Var.r;
                        jl3 jl3Var = lw8Var.s;
                        int i6 = lw8Var.t;
                        boolean z4 = lw8Var.u;
                        boolean z5 = lw8Var.v;
                        int i7 = lw8Var.w;
                        boolean z6 = lw8Var.x;
                        int i8 = lw8Var.z;
                        int i9 = lw8Var.A;
                        l67 l67Var2 = lw8Var.B;
                        long j = lw8Var.C;
                        long j2 = lw8Var.D;
                        long j3 = lw8Var.E;
                        tlc tlcVar = lw8Var.F;
                        qlc qlcVar = lw8Var.G;
                        if (!lbcVar.p() && zraVar.a.b >= lbcVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        tjf.q(z2);
                        a.s = new lw8(hd4Var, i, zraVar, dw8Var, dw8Var2, i2, ov8Var, i3, z3, a2dVar, lbcVar, i4, l67Var, f, f2, e20Var, i5, n93Var, jl3Var, i6, z4, z5, i7, i8, i9, z6, z, l67Var2, j, j2, j3, tlcVar, qlcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                ta7 a = a();
                if (a != null) {
                    a.t();
                    if (((pw8) ((WeakReference) this.c).get()) != null) {
                        lw8 lw8Var = a.s;
                        a.s = lw8Var.b(i, lw8Var.z, z);
                        a.c.a(true, true);
                        try {
                            lb7 lb7Var = (lb7) a.h.l.e;
                            ta7 ta7Var = lb7Var.j;
                            ta7Var.t();
                            lb7Var.q0(ta7Var.t);
                            return;
                        } catch (RemoteException e) {
                            b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                ta7 a = a();
                if (a != null) {
                    a.t();
                    lw8 lw8Var = a.s;
                    hd4 hd4Var = lw8Var.a;
                    int i = lw8Var.b;
                    zra zraVar = lw8Var.c;
                    dw8 dw8Var = lw8Var.d;
                    dw8 dw8Var2 = lw8Var.e;
                    int i2 = lw8Var.f;
                    ov8 ov8Var = lw8Var.g;
                    int i3 = lw8Var.h;
                    boolean z2 = lw8Var.i;
                    lbc lbcVar = lw8Var.j;
                    int i4 = lw8Var.k;
                    a2d a2dVar = lw8Var.l;
                    l67 l67Var = lw8Var.m;
                    float f2 = lw8Var.n;
                    int i5 = lw8Var.p;
                    e20 e20Var = lw8Var.q;
                    n93 n93Var = lw8Var.r;
                    jl3 jl3Var = lw8Var.s;
                    int i6 = lw8Var.t;
                    boolean z3 = lw8Var.u;
                    boolean z4 = lw8Var.v;
                    int i7 = lw8Var.w;
                    boolean z5 = lw8Var.x;
                    boolean z6 = lw8Var.y;
                    int i8 = lw8Var.z;
                    int i9 = lw8Var.A;
                    l67 l67Var2 = lw8Var.B;
                    long j = lw8Var.C;
                    long j2 = lw8Var.D;
                    long j3 = lw8Var.E;
                    tlc tlcVar = lw8Var.F;
                    qlc qlcVar = lw8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!lbcVar.p() && zraVar.a.b >= lbcVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    tjf.q(z);
                    a.s = new lw8(hd4Var, i, zraVar, dw8Var, dw8Var2, i2, ov8Var, i3, z2, a2dVar, lbcVar, i4, l67Var, f, f2, e20Var, i5, n93Var, jl3Var, i6, z3, z4, i7, i8, i9, z5, z6, l67Var2, j, j2, j3, tlcVar, qlcVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void s(int i, d67 d67Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ta7 a = a();
                if (a != null) {
                    a.t();
                    if (((pw8) ((WeakReference) this.c).get()) != null) {
                        lw8 lw8Var = a.s;
                        hd4 hd4Var = lw8Var.a;
                        zra zraVar = lw8Var.c;
                        dw8 dw8Var = lw8Var.d;
                        dw8 dw8Var2 = lw8Var.e;
                        int i2 = lw8Var.f;
                        ov8 ov8Var = lw8Var.g;
                        int i3 = lw8Var.h;
                        boolean z2 = lw8Var.i;
                        lbc lbcVar = lw8Var.j;
                        int i4 = lw8Var.k;
                        a2d a2dVar = lw8Var.l;
                        l67 l67Var = lw8Var.m;
                        float f = lw8Var.n;
                        float f2 = lw8Var.o;
                        int i5 = lw8Var.p;
                        e20 e20Var = lw8Var.q;
                        n93 n93Var = lw8Var.r;
                        jl3 jl3Var = lw8Var.s;
                        int i6 = lw8Var.t;
                        boolean z3 = lw8Var.u;
                        boolean z4 = lw8Var.v;
                        int i7 = lw8Var.w;
                        boolean z5 = lw8Var.x;
                        boolean z6 = lw8Var.y;
                        int i8 = lw8Var.z;
                        int i9 = lw8Var.A;
                        l67 l67Var2 = lw8Var.B;
                        long j = lw8Var.C;
                        long j2 = lw8Var.D;
                        long j3 = lw8Var.E;
                        tlc tlcVar = lw8Var.F;
                        qlc qlcVar = lw8Var.G;
                        if (!lbcVar.p() && zraVar.a.b >= lbcVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        tjf.q(z);
                        a.s = new lw8(hd4Var, i, zraVar, dw8Var, dw8Var2, i2, ov8Var, i3, z2, a2dVar, lbcVar, i4, l67Var, f, f2, e20Var, i5, n93Var, jl3Var, i6, z3, z4, i7, i8, i9, z5, z6, l67Var2, j, j2, j3, tlcVar, qlcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.o(d67Var);
                            return;
                        } catch (RemoteException e) {
                            b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                ta7 a = a();
                if (a != null) {
                    a.t();
                    pw8 pw8Var = (pw8) ((WeakReference) this.c).get();
                    if (pw8Var != null) {
                        lw8 lw8Var = a.s;
                        hd4 U = pw8Var.U();
                        int i2 = lw8Var.b;
                        zra zraVar = lw8Var.c;
                        dw8 dw8Var = lw8Var.d;
                        dw8 dw8Var2 = lw8Var.e;
                        int i3 = lw8Var.f;
                        ov8 ov8Var = lw8Var.g;
                        int i4 = lw8Var.h;
                        boolean z2 = lw8Var.i;
                        lbc lbcVar = lw8Var.j;
                        int i5 = lw8Var.k;
                        a2d a2dVar = lw8Var.l;
                        l67 l67Var = lw8Var.m;
                        float f = lw8Var.n;
                        float f2 = lw8Var.o;
                        int i6 = lw8Var.p;
                        e20 e20Var = lw8Var.q;
                        n93 n93Var = lw8Var.r;
                        jl3 jl3Var = lw8Var.s;
                        int i7 = lw8Var.t;
                        boolean z3 = lw8Var.u;
                        boolean z4 = lw8Var.v;
                        int i8 = lw8Var.w;
                        boolean z5 = lw8Var.y;
                        int i9 = lw8Var.z;
                        l67 l67Var2 = lw8Var.B;
                        long j = lw8Var.C;
                        long j2 = lw8Var.D;
                        long j3 = lw8Var.E;
                        tlc tlcVar = lw8Var.F;
                        qlc qlcVar = lw8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i9 == 0) {
                            z6 = true;
                        }
                        if (!lbcVar.p() && zraVar.a.b >= lbcVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        tjf.q(z);
                        a.s = new lw8(U, i2, zraVar, dw8Var, dw8Var2, i3, ov8Var, i4, z2, a2dVar, lbcVar, i5, l67Var, f, f2, e20Var, i6, n93Var, jl3Var, i7, z3, z4, i8, i9, i, z6, z5, l67Var2, j, j2, j3, tlcVar, qlcVar);
                        a.c.a(true, true);
                        try {
                            u90 u90Var = a.h.l;
                            pw8Var.U();
                            lb7 lb7Var = (lb7) u90Var.e;
                            ta7 ta7Var = lb7Var.j;
                            ta7Var.t();
                            lb7Var.q0(ta7Var.t);
                            return;
                        } catch (RemoteException e) {
                            b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                ta7 a = a();
                if (a != null) {
                    a.t();
                    if (((pw8) ((WeakReference) this.c).get()) != null) {
                        lw8 lw8Var = a.s;
                        hd4 hd4Var = lw8Var.a;
                        int i = lw8Var.b;
                        zra zraVar = lw8Var.c;
                        dw8 dw8Var = lw8Var.d;
                        dw8 dw8Var2 = lw8Var.e;
                        int i2 = lw8Var.f;
                        ov8 ov8Var = lw8Var.g;
                        int i3 = lw8Var.h;
                        lbc lbcVar = lw8Var.j;
                        int i4 = lw8Var.k;
                        a2d a2dVar = lw8Var.l;
                        l67 l67Var = lw8Var.m;
                        float f = lw8Var.n;
                        float f2 = lw8Var.o;
                        int i5 = lw8Var.p;
                        e20 e20Var = lw8Var.q;
                        n93 n93Var = lw8Var.r;
                        jl3 jl3Var = lw8Var.s;
                        int i6 = lw8Var.t;
                        boolean z3 = lw8Var.u;
                        boolean z4 = lw8Var.v;
                        int i7 = lw8Var.w;
                        boolean z5 = lw8Var.x;
                        boolean z6 = lw8Var.y;
                        int i8 = lw8Var.z;
                        int i9 = lw8Var.A;
                        l67 l67Var2 = lw8Var.B;
                        long j = lw8Var.C;
                        long j2 = lw8Var.D;
                        long j3 = lw8Var.E;
                        tlc tlcVar = lw8Var.F;
                        qlc qlcVar = lw8Var.G;
                        if (!lbcVar.p() && zraVar.a.b >= lbcVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        tjf.q(z2);
                        a.s = new lw8(hd4Var, i, zraVar, dw8Var, dw8Var2, i2, ov8Var, i3, z, a2dVar, lbcVar, i4, l67Var, f, f2, e20Var, i5, n93Var, jl3Var, i6, z3, z4, i7, i8, i9, z5, z6, l67Var2, j, j2, j3, tlcVar, qlcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.s(z);
                            return;
                        } catch (RemoteException e) {
                            b2e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(n93 n93Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ta7 a = a();
                if (a != null) {
                    a.t();
                    if (((pw8) ((WeakReference) this.c).get()) != null) {
                        lw8 lw8Var = a.s;
                        hd4 hd4Var = lw8Var.a;
                        int i = lw8Var.b;
                        zra zraVar = lw8Var.c;
                        dw8 dw8Var = lw8Var.d;
                        dw8 dw8Var2 = lw8Var.e;
                        int i2 = lw8Var.f;
                        ov8 ov8Var = lw8Var.g;
                        int i3 = lw8Var.h;
                        boolean z2 = lw8Var.i;
                        lbc lbcVar = lw8Var.j;
                        int i4 = lw8Var.k;
                        a2d a2dVar = lw8Var.l;
                        l67 l67Var = lw8Var.m;
                        float f = lw8Var.n;
                        float f2 = lw8Var.o;
                        int i5 = lw8Var.p;
                        e20 e20Var = lw8Var.q;
                        jl3 jl3Var = lw8Var.s;
                        int i6 = lw8Var.t;
                        boolean z3 = lw8Var.u;
                        boolean z4 = lw8Var.v;
                        int i7 = lw8Var.w;
                        boolean z5 = lw8Var.x;
                        boolean z6 = lw8Var.y;
                        int i8 = lw8Var.z;
                        int i9 = lw8Var.A;
                        l67 l67Var2 = lw8Var.B;
                        long j = lw8Var.C;
                        long j2 = lw8Var.D;
                        long j3 = lw8Var.E;
                        tlc tlcVar = lw8Var.F;
                        qlc qlcVar = lw8Var.G;
                        if (!lbcVar.p() && zraVar.a.b >= lbcVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        tjf.q(z);
                        a.s = new lw8(hd4Var, i, zraVar, dw8Var, dw8Var2, i2, ov8Var, i3, z2, a2dVar, lbcVar, i4, l67Var, f, f2, e20Var, i5, n93Var, jl3Var, i6, z3, z4, i7, i8, i9, z5, z6, l67Var2, j, j2, j3, tlcVar, qlcVar);
                        a.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void C0() {
    }

    private final void D0() {
    }

    public ld4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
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

    private final void J(n93 n93Var) {
    }

    private final void J0(boolean z) {
    }

    private final void K0(boolean z) {
    }

    private final void O(zp9 zp9Var) {
    }

    private final void O0(qlc qlcVar) {
    }

    private final void P0(qlc qlcVar) {
    }

    private final void Q(zp9 zp9Var) {
    }

    private final void Q0(tlc tlcVar) {
    }

    private final void R(bw8 bw8Var) {
    }

    private final void R0(a2d a2dVar) {
    }

    private final void S(bw8 bw8Var) {
    }

    private final void S0(a2d a2dVar) {
    }

    private final void T(bw8 bw8Var) {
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

    private final void c0(l67 l67Var) {
    }

    private final void d0(l67 l67Var) {
    }

    private final void e0(ct7 ct7Var) {
    }

    private final void f0(ct7 ct7Var) {
    }

    private final void g0(ct7 ct7Var) {
    }

    private final void i(e20 e20Var) {
    }

    private final void j0(ov8 ov8Var) {
    }

    private final void k(e20 e20Var) {
    }

    private final void k0(ov8 ov8Var) {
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

    private final void p0(hd4 hd4Var) {
    }

    private final void q0(hd4 hd4Var) {
    }

    private final void r0(hd4 hd4Var) {
    }

    private final void s0(hd4 hd4Var) {
    }

    private final void t(aw8 aw8Var) {
    }

    private final void v(aw8 aw8Var) {
    }

    private final void w0(l67 l67Var) {
    }

    private final void x(n93 n93Var) {
    }

    private final void x0(l67 l67Var) {
    }

    private final void y0(int i) {
    }

    private final void z(zp9 zp9Var) {
    }

    private final void L0(int i, int i2) {
    }

    private final void M0(int i, int i2) {
    }

    private final void N0(lbc lbcVar, int i) {
    }

    private final void a0(int i, d67 d67Var) {
    }

    private final void b0(int i, d67 d67Var) {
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

    private final void z0(int i, dw8 dw8Var, dw8 dw8Var2) {
    }
}
