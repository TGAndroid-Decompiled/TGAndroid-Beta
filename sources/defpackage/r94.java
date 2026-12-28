package defpackage;

import android.content.Context;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class r94 implements no8 {
    public final byte a;
    public final Object b;
    public final Object c;

    public r94(d47 d47Var, ap8 ap8Var) {
        this.a = (byte) 2;
        this.b = new WeakReference(d47Var);
        this.c = new WeakReference(ap8Var);
    }

    @Override
    public final void A(ixe ixeVar) {
        byte b = this.a;
        Object obj = this.c;
        boolean z = false;
        switch (b) {
            case 0:
                ua0 ua0Var = (ua0) obj;
                vy vyVar = (vy) this.b;
                try {
                    ?? a = ixeVar.a(1);
                    int i = a;
                    if (ixeVar.a(2)) {
                        i = a + 1;
                    }
                    for (int i2 = 0; i2 < ixeVar.a.size(); i2++) {
                        int i3 = ((hxe) ixeVar.a.get(i2)).b.c;
                        if (i3 != 1 && i3 != 2) {
                            vs8.q(i3, "Unsupported track type: ", "ExoPlayerAssetLoader");
                        }
                    }
                    if (i > 0) {
                        vyVar.c(i);
                        ((ea4) ua0Var.f).V(true);
                        return;
                    }
                    String str = "The asset loader has no audio or video track to output.";
                    String a2 = t0i.a((Context) ua0Var.c, ((jy3) ua0Var.d).a);
                    if (a2 != null && sm7.k(a2)) {
                        z = true;
                    }
                    if (z) {
                        str = "The asset loader has no audio or video track to output. Try setting an image duration on input image MediaItems.";
                    }
                    vyVar.a(bb4.a(1001, new IllegalStateException(str)));
                    return;
                } catch (RuntimeException e) {
                    vyVar.a(bb4.a(1000, e));
                    return;
                }
            case 1:
                return;
            default:
                d47 a3 = a();
                if (a3 != null) {
                    a3.t();
                    if (((ap8) ((WeakReference) obj).get()) != null) {
                        a3.s = a3.s.a(ixeVar);
                        a3.c.a(true, false);
                        a3.d(new ji6(ixeVar, (byte) 19));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void B(int i, oo8 oo8Var, oo8 oo8Var2) {
        fxe fxeVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                su6 su6Var = (su6) obj;
                if (i == 1) {
                    long j = su6Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        su6Var.d(j, oo8Var.f);
                    }
                    if (((ea4) this.b).g()) {
                        j2 = oo8Var2.f;
                    }
                    su6Var.c = j2;
                    nm.r(su6Var.e);
                    return;
                }
                return;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ap8) ((WeakReference) obj).get()) != null) {
                        wo8 wo8Var = a.s;
                        n94 n94Var = wo8Var.a;
                        int i2 = wo8Var.b;
                        jia jiaVar = wo8Var.c;
                        zn8 zn8Var = wo8Var.g;
                        int i3 = wo8Var.h;
                        boolean z2 = wo8Var.i;
                        cne cneVar = wo8Var.j;
                        int i4 = wo8Var.k;
                        edf edfVar = wo8Var.l;
                        vz6 vz6Var = wo8Var.m;
                        float f = wo8Var.n;
                        float f2 = wo8Var.o;
                        int i5 = wo8Var.p;
                        n10 n10Var = wo8Var.q;
                        k63 k63Var = wo8Var.r;
                        hi3 hi3Var = wo8Var.s;
                        int i6 = wo8Var.t;
                        boolean z3 = wo8Var.u;
                        boolean z4 = wo8Var.v;
                        int i7 = wo8Var.w;
                        boolean z5 = wo8Var.x;
                        boolean z6 = wo8Var.y;
                        int i8 = wo8Var.z;
                        int i9 = wo8Var.A;
                        vz6 vz6Var2 = wo8Var.B;
                        long j3 = wo8Var.C;
                        long j4 = wo8Var.D;
                        long j5 = wo8Var.E;
                        ixe ixeVar = wo8Var.F;
                        fxe fxeVar2 = wo8Var.G;
                        try {
                            if (!cneVar.p()) {
                                fxeVar = fxeVar2;
                                if (jiaVar.a.b >= cneVar.o()) {
                                    z = false;
                                    evh.q(z);
                                    a.s = new wo8(n94Var, i2, jiaVar, oo8Var, oo8Var2, i, zn8Var, i3, z2, edfVar, cneVar, i4, vz6Var, f, f2, n10Var, i5, k63Var, hi3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j3, j4, j5, ixeVar, fxeVar);
                                    a.c.a(true, true);
                                    v47 v47Var = (v47) a.h.l.e;
                                    d47 d47Var = v47Var.j;
                                    d47Var.t();
                                    v47Var.q0(d47Var.t);
                                    return;
                                }
                            } else {
                                fxeVar = fxeVar2;
                            }
                            v47 v47Var2 = (v47) a.h.l.e;
                            d47 d47Var2 = v47Var2.j;
                            d47Var2.t();
                            v47Var2.q0(d47Var2.t);
                            return;
                        } catch (RemoteException e) {
                            cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        evh.q(z);
                        a.s = new wo8(n94Var, i2, jiaVar, oo8Var, oo8Var2, i, zn8Var, i3, z2, edfVar, cneVar, i4, vz6Var, f, f2, n10Var, i5, k63Var, hi3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j3, j4, j5, ixeVar, fxeVar);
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
    public final void C(vz6 vz6Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ap8) ((WeakReference) this.c).get()) != null) {
                        wo8 wo8Var = a.s;
                        n94 n94Var = wo8Var.a;
                        int i = wo8Var.b;
                        jia jiaVar = wo8Var.c;
                        oo8 oo8Var = wo8Var.d;
                        oo8 oo8Var2 = wo8Var.e;
                        int i2 = wo8Var.f;
                        zn8 zn8Var = wo8Var.g;
                        int i3 = wo8Var.h;
                        boolean z2 = wo8Var.i;
                        cne cneVar = wo8Var.j;
                        int i4 = wo8Var.k;
                        edf edfVar = wo8Var.l;
                        vz6 vz6Var2 = wo8Var.m;
                        float f = wo8Var.n;
                        float f2 = wo8Var.o;
                        int i5 = wo8Var.p;
                        n10 n10Var = wo8Var.q;
                        k63 k63Var = wo8Var.r;
                        hi3 hi3Var = wo8Var.s;
                        int i6 = wo8Var.t;
                        boolean z3 = wo8Var.u;
                        boolean z4 = wo8Var.v;
                        int i7 = wo8Var.w;
                        boolean z5 = wo8Var.x;
                        boolean z6 = wo8Var.y;
                        int i8 = wo8Var.z;
                        int i9 = wo8Var.A;
                        long j = wo8Var.C;
                        long j2 = wo8Var.D;
                        long j3 = wo8Var.E;
                        ixe ixeVar = wo8Var.F;
                        fxe fxeVar = wo8Var.G;
                        if (!cneVar.p() && jiaVar.a.b >= cneVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        evh.q(z);
                        a.s = new wo8(n94Var, i, jiaVar, oo8Var, oo8Var2, i2, zn8Var, i3, z2, edfVar, cneVar, i4, vz6Var2, f, f2, n10Var, i5, k63Var, hi3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var, j, j2, j3, ixeVar, fxeVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.G();
                            return;
                        } catch (RemoteException e) {
                            cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void D(vz6 vz6Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    wo8 wo8Var = a.s;
                    n94 n94Var = wo8Var.a;
                    int i = wo8Var.b;
                    jia jiaVar = wo8Var.c;
                    oo8 oo8Var = wo8Var.d;
                    oo8 oo8Var2 = wo8Var.e;
                    int i2 = wo8Var.f;
                    zn8 zn8Var = wo8Var.g;
                    int i3 = wo8Var.h;
                    boolean z2 = wo8Var.i;
                    cne cneVar = wo8Var.j;
                    int i4 = wo8Var.k;
                    edf edfVar = wo8Var.l;
                    float f = wo8Var.n;
                    float f2 = wo8Var.o;
                    int i5 = wo8Var.p;
                    n10 n10Var = wo8Var.q;
                    k63 k63Var = wo8Var.r;
                    hi3 hi3Var = wo8Var.s;
                    int i6 = wo8Var.t;
                    boolean z3 = wo8Var.u;
                    boolean z4 = wo8Var.v;
                    int i7 = wo8Var.w;
                    boolean z5 = wo8Var.x;
                    boolean z6 = wo8Var.y;
                    int i8 = wo8Var.z;
                    int i9 = wo8Var.A;
                    vz6 vz6Var2 = wo8Var.B;
                    long j = wo8Var.C;
                    long j2 = wo8Var.D;
                    long j3 = wo8Var.E;
                    ixe ixeVar = wo8Var.F;
                    fxe fxeVar = wo8Var.G;
                    if (!cneVar.p() && jiaVar.a.b >= cneVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    evh.q(z);
                    a.s = new wo8(n94Var, i, jiaVar, oo8Var, oo8Var2, i2, zn8Var, i3, z2, edfVar, cneVar, i4, vz6Var, f, f2, n10Var, i5, k63Var, hi3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, ixeVar, fxeVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.B(vz6Var);
                        return;
                    } catch (RemoteException e) {
                        cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void E(cne cneVar, int i) {
        boolean z;
        byte b;
        oo8 oo8Var;
        ixe ixeVar;
        boolean z2;
        byte b2 = this.a;
        Object obj = this.c;
        switch (b2) {
            case 0:
                vy vyVar = (vy) this.b;
                ua0 ua0Var = (ua0) obj;
                try {
                    bne bneVar = new bne();
                    cneVar.n(0, bneVar);
                    if (!bneVar.j) {
                        if (ua0Var.a == 1) {
                            long j = bneVar.l;
                            ua0Var.b = j;
                            if (j > 0 && j != -9223372036854775807L) {
                                b = 2;
                            } else {
                                b = 3;
                            }
                            ua0Var.a = b;
                            vyVar.f(j);
                        } else {
                            long j2 = ua0Var.b;
                            if (j2 != -9223372036854775807L) {
                                if (Math.abs(j2 - bneVar.l) <= 20000) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                evh.r(z, "Unexpected duration change: old=%s, new=%s", ua0Var.b, bneVar.l);
                            }
                        }
                    }
                    return;
                } catch (RuntimeException e) {
                    vyVar.a(bb4.a(1000, e));
                    return;
                }
            case 1:
                return;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    ap8 ap8Var = (ap8) ((WeakReference) obj).get();
                    if (ap8Var != null) {
                        jia R0 = ap8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            wo8 wo8Var = a.s;
                            n94 n94Var = wo8Var.a;
                            int i2 = wo8Var.b;
                            jia jiaVar = wo8Var.c;
                            int i3 = wo8Var.f;
                            zn8 zn8Var = wo8Var.g;
                            int i4 = wo8Var.h;
                            boolean z3 = wo8Var.i;
                            cne cneVar2 = wo8Var.j;
                            int i5 = wo8Var.k;
                            edf edfVar = wo8Var.l;
                            vz6 vz6Var = wo8Var.m;
                            float f = wo8Var.n;
                            float f2 = wo8Var.o;
                            int i6 = wo8Var.p;
                            n10 n10Var = wo8Var.q;
                            k63 k63Var = wo8Var.r;
                            hi3 hi3Var = wo8Var.s;
                            int i7 = wo8Var.t;
                            boolean z4 = wo8Var.u;
                            boolean z5 = wo8Var.v;
                            int i8 = wo8Var.w;
                            boolean z6 = wo8Var.x;
                            boolean z7 = wo8Var.y;
                            int i9 = wo8Var.z;
                            int i10 = wo8Var.A;
                            vz6 vz6Var2 = wo8Var.B;
                            long j3 = wo8Var.C;
                            long j4 = wo8Var.D;
                            long j5 = wo8Var.E;
                            ixe ixeVar2 = wo8Var.F;
                            fxe fxeVar = wo8Var.G;
                            oo8 oo8Var2 = wo8Var.e;
                            oo8 oo8Var3 = R0.a;
                            if (!cneVar2.p()) {
                                oo8Var = oo8Var2;
                                ixeVar = ixeVar2;
                                if (jiaVar.a.b >= cneVar2.o()) {
                                    z2 = false;
                                    evh.q(z2);
                                    a.s = new wo8(n94Var, i2, jiaVar, oo8Var, oo8Var3, i3, zn8Var, i4, z3, edfVar, cneVar2, i5, vz6Var, f, f2, n10Var, i6, k63Var, hi3Var, i7, z4, z5, i8, i9, i10, z6, z7, vz6Var2, j3, j4, j5, ixeVar, fxeVar);
                                }
                            } else {
                                oo8Var = oo8Var2;
                                ixeVar = ixeVar2;
                            }
                            z2 = true;
                            evh.q(z2);
                            a.s = new wo8(n94Var, i2, jiaVar, oo8Var, oo8Var3, i3, zn8Var, i4, z3, edfVar, cneVar2, i5, vz6Var, f, f2, n10Var, i6, k63Var, hi3Var, i7, z4, z5, i8, i9, i10, z6, z7, vz6Var2, j3, j4, j5, ixeVar, fxeVar);
                        }
                        a.s = a.s.c(cneVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.E(cneVar);
                            return;
                        } catch (RemoteException e2) {
                            cdg.e("MediaSessionImpl", "Exception in using media1 API", e2);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void F(n94 n94Var) {
        byte b = this.a;
    }

    @Override
    public final void G(n94 n94Var) {
        String str;
        fxe fxeVar;
        boolean z;
        switch (this.a) {
            case 0:
                Throwable cause = n94Var.getCause();
                if ((cause instanceof pa4) && ((pa4) cause).a == 1) {
                    cdg.e("ExoPlayerAssetLoader", "Releasing the player timed out.", n94Var);
                    return;
                }
                nh9 nh9Var = bb4.b;
                int i = n94Var.a;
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
                Object obj = nh9Var.get(str);
                if (obj != null) {
                    num = obj;
                }
                ((vy) this.b).a(bb4.a(num.intValue(), n94Var));
                return;
            case 1:
                return;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ap8) ((WeakReference) this.c).get()) != null) {
                        wo8 wo8Var = a.s;
                        int i2 = wo8Var.b;
                        jia jiaVar = wo8Var.c;
                        oo8 oo8Var = wo8Var.d;
                        oo8 oo8Var2 = wo8Var.e;
                        int i3 = wo8Var.f;
                        zn8 zn8Var = wo8Var.g;
                        int i4 = wo8Var.h;
                        boolean z2 = wo8Var.i;
                        cne cneVar = wo8Var.j;
                        int i5 = wo8Var.k;
                        edf edfVar = wo8Var.l;
                        vz6 vz6Var = wo8Var.m;
                        float f = wo8Var.n;
                        float f2 = wo8Var.o;
                        int i6 = wo8Var.p;
                        n10 n10Var = wo8Var.q;
                        k63 k63Var = wo8Var.r;
                        hi3 hi3Var = wo8Var.s;
                        int i7 = wo8Var.t;
                        boolean z3 = wo8Var.u;
                        boolean z4 = wo8Var.v;
                        int i8 = wo8Var.w;
                        boolean z5 = wo8Var.x;
                        boolean z6 = wo8Var.y;
                        int i9 = wo8Var.z;
                        int i10 = wo8Var.A;
                        vz6 vz6Var2 = wo8Var.B;
                        long j = wo8Var.C;
                        long j2 = wo8Var.D;
                        long j3 = wo8Var.E;
                        ixe ixeVar = wo8Var.F;
                        fxe fxeVar2 = wo8Var.G;
                        try {
                            if (!cneVar.p()) {
                                fxeVar = fxeVar2;
                                if (jiaVar.a.b >= cneVar.o()) {
                                    z = false;
                                    evh.q(z);
                                    a.s = new wo8(n94Var, i2, jiaVar, oo8Var, oo8Var2, i3, zn8Var, i4, z2, edfVar, cneVar, i5, vz6Var, f, f2, n10Var, i6, k63Var, hi3Var, i7, z3, z4, i8, i9, i10, z5, z6, vz6Var2, j, j2, j3, ixeVar, fxeVar);
                                    a.c.a(true, true);
                                    v47 v47Var = (v47) a.h.l.e;
                                    d47 d47Var = v47Var.j;
                                    d47Var.t();
                                    v47Var.q0(d47Var.t);
                                    return;
                                }
                            } else {
                                fxeVar = fxeVar2;
                            }
                            v47 v47Var2 = (v47) a.h.l.e;
                            d47 d47Var2 = v47Var2.j;
                            d47Var2.t();
                            v47Var2.q0(d47Var2.t);
                            return;
                        } catch (RemoteException e) {
                            cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        evh.q(z);
                        a.s = new wo8(n94Var, i2, jiaVar, oo8Var, oo8Var2, i3, zn8Var, i4, z2, edfVar, cneVar, i5, vz6Var, f, f2, n10Var, i6, k63Var, hi3Var, i7, z3, z4, i8, i9, i10, z5, z6, vz6Var2, j, j2, j3, ixeVar, fxeVar);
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
    public final void H(oh9 oh9Var) {
        byte b = this.a;
    }

    @Override
    public final void I(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void K(zn8 zn8Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ap8) ((WeakReference) this.c).get()) != null) {
                        wo8 wo8Var = a.s;
                        n94 n94Var = wo8Var.a;
                        int i = wo8Var.b;
                        jia jiaVar = wo8Var.c;
                        oo8 oo8Var = wo8Var.d;
                        oo8 oo8Var2 = wo8Var.e;
                        int i2 = wo8Var.f;
                        int i3 = wo8Var.h;
                        boolean z2 = wo8Var.i;
                        cne cneVar = wo8Var.j;
                        int i4 = wo8Var.k;
                        edf edfVar = wo8Var.l;
                        vz6 vz6Var = wo8Var.m;
                        float f = wo8Var.n;
                        float f2 = wo8Var.o;
                        int i5 = wo8Var.p;
                        n10 n10Var = wo8Var.q;
                        k63 k63Var = wo8Var.r;
                        hi3 hi3Var = wo8Var.s;
                        int i6 = wo8Var.t;
                        boolean z3 = wo8Var.u;
                        boolean z4 = wo8Var.v;
                        int i7 = wo8Var.w;
                        boolean z5 = wo8Var.x;
                        boolean z6 = wo8Var.y;
                        int i8 = wo8Var.z;
                        int i9 = wo8Var.A;
                        vz6 vz6Var2 = wo8Var.B;
                        long j = wo8Var.C;
                        long j2 = wo8Var.D;
                        long j3 = wo8Var.E;
                        ixe ixeVar = wo8Var.F;
                        fxe fxeVar = wo8Var.G;
                        if (!cneVar.p() && jiaVar.a.b >= cneVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        evh.q(z);
                        a.s = new wo8(n94Var, i, jiaVar, oo8Var, oo8Var2, i2, zn8Var, i3, z2, edfVar, cneVar, i4, vz6Var, f, f2, n10Var, i5, k63Var, hi3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, ixeVar, fxeVar);
                        a.c.a(true, true);
                        try {
                            v47 v47Var = (v47) a.h.l.e;
                            d47 d47Var = v47Var.j;
                            d47Var.t();
                            v47Var.q0(d47Var.t);
                            return;
                        } catch (RemoteException e) {
                            cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(lo8 lo8Var) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ap8) ((WeakReference) this.c).get()) != null) {
                        a.f(lo8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void M(jm7 jm7Var) {
        byte b = this.a;
    }

    @Override
    public final void N(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ap8) ((WeakReference) this.c).get()) != null) {
                        a.d(new ln0(i, i2, (byte) 3));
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
                ea4 ea4Var = (ea4) this.b;
                su6 su6Var = (su6) obj;
                xy5 xy5Var = su6Var.e;
                if (z) {
                    su6Var.c = ea4Var.k();
                } else {
                    long k = ea4Var.k();
                    long j = su6Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        su6Var.d(j, k);
                    }
                    su6Var.c = -9223372036854775807L;
                }
                nm.r(xy5Var);
                if (!z) {
                    nm.i3(xy5Var, 60000L);
                    return;
                }
                return;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ap8) ((WeakReference) obj).get()) != null) {
                        wo8 wo8Var = a.s;
                        n94 n94Var = wo8Var.a;
                        int i = wo8Var.b;
                        jia jiaVar = wo8Var.c;
                        oo8 oo8Var = wo8Var.d;
                        oo8 oo8Var2 = wo8Var.e;
                        int i2 = wo8Var.f;
                        zn8 zn8Var = wo8Var.g;
                        int i3 = wo8Var.h;
                        boolean z3 = wo8Var.i;
                        cne cneVar = wo8Var.j;
                        int i4 = wo8Var.k;
                        edf edfVar = wo8Var.l;
                        vz6 vz6Var = wo8Var.m;
                        float f = wo8Var.n;
                        float f2 = wo8Var.o;
                        int i5 = wo8Var.p;
                        n10 n10Var = wo8Var.q;
                        k63 k63Var = wo8Var.r;
                        hi3 hi3Var = wo8Var.s;
                        int i6 = wo8Var.t;
                        boolean z4 = wo8Var.u;
                        boolean z5 = wo8Var.v;
                        int i7 = wo8Var.w;
                        boolean z6 = wo8Var.y;
                        int i8 = wo8Var.z;
                        int i9 = wo8Var.A;
                        vz6 vz6Var2 = wo8Var.B;
                        long j2 = wo8Var.C;
                        long j3 = wo8Var.D;
                        long j4 = wo8Var.E;
                        ixe ixeVar = wo8Var.F;
                        fxe fxeVar = wo8Var.G;
                        if (!cneVar.p() && jiaVar.a.b >= cneVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        evh.q(z2);
                        a.s = new wo8(n94Var, i, jiaVar, oo8Var, oo8Var2, i2, zn8Var, i3, z3, edfVar, cneVar, i4, vz6Var, f, f2, n10Var, i5, k63Var, hi3Var, i6, z4, z5, i7, i8, i9, z, z6, vz6Var2, j2, j3, j4, ixeVar, fxeVar);
                        a.c.a(true, true);
                        try {
                            v47 v47Var = (v47) a.h.l.e;
                            d47 d47Var = v47Var.j;
                            d47Var.t();
                            v47Var.q0(d47Var.t);
                        } catch (RemoteException e) {
                            cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final d47 a() {
        return (d47) ((WeakReference) this.b).get();
    }

    @Override
    public final void c(int i) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ap8) ((WeakReference) this.c).get()) != null) {
                        wo8 wo8Var = a.s;
                        n94 n94Var = wo8Var.a;
                        int i2 = wo8Var.b;
                        jia jiaVar = wo8Var.c;
                        oo8 oo8Var = wo8Var.d;
                        oo8 oo8Var2 = wo8Var.e;
                        int i3 = wo8Var.f;
                        zn8 zn8Var = wo8Var.g;
                        int i4 = wo8Var.h;
                        boolean z2 = wo8Var.i;
                        cne cneVar = wo8Var.j;
                        int i5 = wo8Var.k;
                        edf edfVar = wo8Var.l;
                        vz6 vz6Var = wo8Var.m;
                        float f = wo8Var.n;
                        float f2 = wo8Var.o;
                        n10 n10Var = wo8Var.q;
                        k63 k63Var = wo8Var.r;
                        hi3 hi3Var = wo8Var.s;
                        int i6 = wo8Var.t;
                        boolean z3 = wo8Var.u;
                        boolean z4 = wo8Var.v;
                        int i7 = wo8Var.w;
                        boolean z5 = wo8Var.x;
                        boolean z6 = wo8Var.y;
                        int i8 = wo8Var.z;
                        int i9 = wo8Var.A;
                        vz6 vz6Var2 = wo8Var.B;
                        long j = wo8Var.C;
                        long j2 = wo8Var.D;
                        long j3 = wo8Var.E;
                        ixe ixeVar = wo8Var.F;
                        fxe fxeVar = wo8Var.G;
                        if (!cneVar.p() && jiaVar.a.b >= cneVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        evh.q(z);
                        a.s = new wo8(n94Var, i2, jiaVar, oo8Var, oo8Var2, i3, zn8Var, i4, z2, edfVar, cneVar, i5, vz6Var, f, f2, n10Var, i, k63Var, hi3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, ixeVar, fxeVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void e(edf edfVar) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    wo8 wo8Var = a.s;
                    n94 n94Var = wo8Var.a;
                    int i = wo8Var.b;
                    jia jiaVar = wo8Var.c;
                    oo8 oo8Var = wo8Var.d;
                    oo8 oo8Var2 = wo8Var.e;
                    int i2 = wo8Var.f;
                    zn8 zn8Var = wo8Var.g;
                    int i3 = wo8Var.h;
                    boolean z2 = wo8Var.i;
                    cne cneVar = wo8Var.j;
                    int i4 = wo8Var.k;
                    vz6 vz6Var = wo8Var.m;
                    float f = wo8Var.n;
                    float f2 = wo8Var.o;
                    int i5 = wo8Var.p;
                    n10 n10Var = wo8Var.q;
                    k63 k63Var = wo8Var.r;
                    hi3 hi3Var = wo8Var.s;
                    int i6 = wo8Var.t;
                    boolean z3 = wo8Var.u;
                    boolean z4 = wo8Var.v;
                    int i7 = wo8Var.w;
                    boolean z5 = wo8Var.x;
                    boolean z6 = wo8Var.y;
                    int i8 = wo8Var.z;
                    int i9 = wo8Var.A;
                    vz6 vz6Var2 = wo8Var.B;
                    long j = wo8Var.C;
                    long j2 = wo8Var.D;
                    long j3 = wo8Var.E;
                    ixe ixeVar = wo8Var.F;
                    fxe fxeVar = wo8Var.G;
                    if (!cneVar.p() && jiaVar.a.b >= cneVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    evh.q(z);
                    a.s = new wo8(n94Var, i, jiaVar, oo8Var, oo8Var2, i2, zn8Var, i3, z2, edfVar, cneVar, i4, vz6Var, f, f2, n10Var, i5, k63Var, hi3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, ixeVar, fxeVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ap8) ((WeakReference) this.c).get()) != null) {
                        wo8 wo8Var = a.s;
                        a.s = wo8Var.b(wo8Var.w, i, wo8Var.v);
                        a.c.a(true, true);
                        try {
                            v47 v47Var = (v47) a.h.l.e;
                            d47 d47Var = v47Var.j;
                            d47Var.t();
                            v47Var.q0(d47Var.t);
                            return;
                        } catch (RemoteException e) {
                            cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ap8) ((WeakReference) this.c).get()) != null) {
                        wo8 wo8Var = a.s;
                        n94 n94Var = wo8Var.a;
                        int i2 = wo8Var.b;
                        jia jiaVar = wo8Var.c;
                        oo8 oo8Var = wo8Var.d;
                        oo8 oo8Var2 = wo8Var.e;
                        int i3 = wo8Var.f;
                        zn8 zn8Var = wo8Var.g;
                        boolean z2 = wo8Var.i;
                        cne cneVar = wo8Var.j;
                        int i4 = wo8Var.k;
                        edf edfVar = wo8Var.l;
                        vz6 vz6Var = wo8Var.m;
                        float f = wo8Var.n;
                        float f2 = wo8Var.o;
                        int i5 = wo8Var.p;
                        n10 n10Var = wo8Var.q;
                        k63 k63Var = wo8Var.r;
                        hi3 hi3Var = wo8Var.s;
                        int i6 = wo8Var.t;
                        boolean z3 = wo8Var.u;
                        boolean z4 = wo8Var.v;
                        int i7 = wo8Var.w;
                        boolean z5 = wo8Var.x;
                        boolean z6 = wo8Var.y;
                        int i8 = wo8Var.z;
                        int i9 = wo8Var.A;
                        vz6 vz6Var2 = wo8Var.B;
                        long j = wo8Var.C;
                        long j2 = wo8Var.D;
                        long j3 = wo8Var.E;
                        ixe ixeVar = wo8Var.F;
                        fxe fxeVar = wo8Var.G;
                        if (!cneVar.p() && jiaVar.a.b >= cneVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        evh.q(z);
                        a.s = new wo8(n94Var, i2, jiaVar, oo8Var, oo8Var2, i3, zn8Var, i, z2, edfVar, cneVar, i4, vz6Var, f, f2, n10Var, i5, k63Var, hi3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, ixeVar, fxeVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.C(i);
                            return;
                        } catch (RemoteException e) {
                            cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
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
    public final void i(mo8 mo8Var) {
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
    public final void l(n10 n10Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ap8) ((WeakReference) this.c).get()) != null) {
                        wo8 wo8Var = a.s;
                        n94 n94Var = wo8Var.a;
                        int i = wo8Var.b;
                        jia jiaVar = wo8Var.c;
                        oo8 oo8Var = wo8Var.d;
                        oo8 oo8Var2 = wo8Var.e;
                        int i2 = wo8Var.f;
                        zn8 zn8Var = wo8Var.g;
                        int i3 = wo8Var.h;
                        boolean z2 = wo8Var.i;
                        cne cneVar = wo8Var.j;
                        int i4 = wo8Var.k;
                        edf edfVar = wo8Var.l;
                        vz6 vz6Var = wo8Var.m;
                        float f = wo8Var.n;
                        float f2 = wo8Var.o;
                        int i5 = wo8Var.p;
                        k63 k63Var = wo8Var.r;
                        hi3 hi3Var = wo8Var.s;
                        int i6 = wo8Var.t;
                        boolean z3 = wo8Var.u;
                        boolean z4 = wo8Var.v;
                        int i7 = wo8Var.w;
                        boolean z5 = wo8Var.x;
                        boolean z6 = wo8Var.y;
                        int i8 = wo8Var.z;
                        int i9 = wo8Var.A;
                        vz6 vz6Var2 = wo8Var.B;
                        long j = wo8Var.C;
                        long j2 = wo8Var.D;
                        long j3 = wo8Var.E;
                        ixe ixeVar = wo8Var.F;
                        fxe fxeVar = wo8Var.G;
                        if (!cneVar.p() && jiaVar.a.b >= cneVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        evh.q(z);
                        a.s = new wo8(n94Var, i, jiaVar, oo8Var, oo8Var2, i2, zn8Var, i3, z2, edfVar, cneVar, i4, vz6Var, f, f2, n10Var, i5, k63Var, hi3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, ixeVar, fxeVar);
                        a.c.a(true, true);
                        try {
                            v47 v47Var = (v47) a.h.l.e;
                            d47 d47Var = v47Var.j;
                            d47Var.t();
                            d47Var.t.H().getClass();
                            ((l37) v47Var.p.b).a.setPlaybackToLocal(n10Var.b());
                            return;
                        } catch (RemoteException e) {
                            cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(fxe fxeVar) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ap8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(fxeVar);
                        a.c.a(true, true);
                        a.d(new ji6(fxeVar, (byte) 21));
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
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ap8) ((WeakReference) this.c).get()) != null) {
                        wo8 wo8Var = a.s;
                        n94 n94Var = wo8Var.a;
                        int i = wo8Var.b;
                        jia jiaVar = wo8Var.c;
                        oo8 oo8Var = wo8Var.d;
                        oo8 oo8Var2 = wo8Var.e;
                        int i2 = wo8Var.f;
                        zn8 zn8Var = wo8Var.g;
                        int i3 = wo8Var.h;
                        boolean z3 = wo8Var.i;
                        cne cneVar = wo8Var.j;
                        int i4 = wo8Var.k;
                        edf edfVar = wo8Var.l;
                        vz6 vz6Var = wo8Var.m;
                        float f = wo8Var.n;
                        float f2 = wo8Var.o;
                        int i5 = wo8Var.p;
                        n10 n10Var = wo8Var.q;
                        k63 k63Var = wo8Var.r;
                        hi3 hi3Var = wo8Var.s;
                        int i6 = wo8Var.t;
                        boolean z4 = wo8Var.u;
                        boolean z5 = wo8Var.v;
                        int i7 = wo8Var.w;
                        boolean z6 = wo8Var.x;
                        int i8 = wo8Var.z;
                        int i9 = wo8Var.A;
                        vz6 vz6Var2 = wo8Var.B;
                        long j = wo8Var.C;
                        long j2 = wo8Var.D;
                        long j3 = wo8Var.E;
                        ixe ixeVar = wo8Var.F;
                        fxe fxeVar = wo8Var.G;
                        if (!cneVar.p() && jiaVar.a.b >= cneVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        evh.q(z2);
                        a.s = new wo8(n94Var, i, jiaVar, oo8Var, oo8Var2, i2, zn8Var, i3, z3, edfVar, cneVar, i4, vz6Var, f, f2, n10Var, i5, k63Var, hi3Var, i6, z4, z5, i7, i8, i9, z6, z, vz6Var2, j, j2, j3, ixeVar, fxeVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                d47 a = a();
                if (a != null) {
                    a.t();
                    bl2 bl2Var = a.g.b;
                    dv5 t = bl2Var.t();
                    for (int i = 0; i < t.size(); i++) {
                        c37 c37Var = (c37) t.get(i);
                        bl2Var.K();
                        tu2 tu2Var = (tu2) ((bu) bl2Var.c).get(c37Var);
                        a.c(c37Var, new ji6((byte) 20));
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
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ap8) ((WeakReference) this.c).get()) != null) {
                        wo8 wo8Var = a.s;
                        a.s = wo8Var.b(i, wo8Var.z, z);
                        a.c.a(true, true);
                        try {
                            v47 v47Var = (v47) a.h.l.e;
                            d47 d47Var = v47Var.j;
                            d47Var.t();
                            v47Var.q0(d47Var.t);
                            return;
                        } catch (RemoteException e) {
                            cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                d47 a = a();
                if (a != null) {
                    a.t();
                    wo8 wo8Var = a.s;
                    n94 n94Var = wo8Var.a;
                    int i = wo8Var.b;
                    jia jiaVar = wo8Var.c;
                    oo8 oo8Var = wo8Var.d;
                    oo8 oo8Var2 = wo8Var.e;
                    int i2 = wo8Var.f;
                    zn8 zn8Var = wo8Var.g;
                    int i3 = wo8Var.h;
                    boolean z2 = wo8Var.i;
                    cne cneVar = wo8Var.j;
                    int i4 = wo8Var.k;
                    edf edfVar = wo8Var.l;
                    vz6 vz6Var = wo8Var.m;
                    float f2 = wo8Var.n;
                    int i5 = wo8Var.p;
                    n10 n10Var = wo8Var.q;
                    k63 k63Var = wo8Var.r;
                    hi3 hi3Var = wo8Var.s;
                    int i6 = wo8Var.t;
                    boolean z3 = wo8Var.u;
                    boolean z4 = wo8Var.v;
                    int i7 = wo8Var.w;
                    boolean z5 = wo8Var.x;
                    boolean z6 = wo8Var.y;
                    int i8 = wo8Var.z;
                    int i9 = wo8Var.A;
                    vz6 vz6Var2 = wo8Var.B;
                    long j = wo8Var.C;
                    long j2 = wo8Var.D;
                    long j3 = wo8Var.E;
                    ixe ixeVar = wo8Var.F;
                    fxe fxeVar = wo8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!cneVar.p() && jiaVar.a.b >= cneVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    evh.q(z);
                    a.s = new wo8(n94Var, i, jiaVar, oo8Var, oo8Var2, i2, zn8Var, i3, z2, edfVar, cneVar, i4, vz6Var, f, f2, n10Var, i5, k63Var, hi3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, ixeVar, fxeVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(int i, nz6 nz6Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ap8) ((WeakReference) this.c).get()) != null) {
                        wo8 wo8Var = a.s;
                        n94 n94Var = wo8Var.a;
                        jia jiaVar = wo8Var.c;
                        oo8 oo8Var = wo8Var.d;
                        oo8 oo8Var2 = wo8Var.e;
                        int i2 = wo8Var.f;
                        zn8 zn8Var = wo8Var.g;
                        int i3 = wo8Var.h;
                        boolean z2 = wo8Var.i;
                        cne cneVar = wo8Var.j;
                        int i4 = wo8Var.k;
                        edf edfVar = wo8Var.l;
                        vz6 vz6Var = wo8Var.m;
                        float f = wo8Var.n;
                        float f2 = wo8Var.o;
                        int i5 = wo8Var.p;
                        n10 n10Var = wo8Var.q;
                        k63 k63Var = wo8Var.r;
                        hi3 hi3Var = wo8Var.s;
                        int i6 = wo8Var.t;
                        boolean z3 = wo8Var.u;
                        boolean z4 = wo8Var.v;
                        int i7 = wo8Var.w;
                        boolean z5 = wo8Var.x;
                        boolean z6 = wo8Var.y;
                        int i8 = wo8Var.z;
                        int i9 = wo8Var.A;
                        vz6 vz6Var2 = wo8Var.B;
                        long j = wo8Var.C;
                        long j2 = wo8Var.D;
                        long j3 = wo8Var.E;
                        ixe ixeVar = wo8Var.F;
                        fxe fxeVar = wo8Var.G;
                        if (!cneVar.p() && jiaVar.a.b >= cneVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        evh.q(z);
                        a.s = new wo8(n94Var, i, jiaVar, oo8Var, oo8Var2, i2, zn8Var, i3, z2, edfVar, cneVar, i4, vz6Var, f, f2, n10Var, i5, k63Var, hi3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, ixeVar, fxeVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.y(nz6Var);
                            return;
                        } catch (RemoteException e) {
                            cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                d47 a = a();
                if (a != null) {
                    a.t();
                    ap8 ap8Var = (ap8) ((WeakReference) this.c).get();
                    if (ap8Var != null) {
                        wo8 wo8Var = a.s;
                        n94 U = ap8Var.U();
                        int i2 = wo8Var.b;
                        jia jiaVar = wo8Var.c;
                        oo8 oo8Var = wo8Var.d;
                        oo8 oo8Var2 = wo8Var.e;
                        int i3 = wo8Var.f;
                        zn8 zn8Var = wo8Var.g;
                        int i4 = wo8Var.h;
                        boolean z2 = wo8Var.i;
                        cne cneVar = wo8Var.j;
                        int i5 = wo8Var.k;
                        edf edfVar = wo8Var.l;
                        vz6 vz6Var = wo8Var.m;
                        float f = wo8Var.n;
                        float f2 = wo8Var.o;
                        int i6 = wo8Var.p;
                        n10 n10Var = wo8Var.q;
                        k63 k63Var = wo8Var.r;
                        hi3 hi3Var = wo8Var.s;
                        int i7 = wo8Var.t;
                        boolean z3 = wo8Var.u;
                        boolean z4 = wo8Var.v;
                        int i8 = wo8Var.w;
                        boolean z5 = wo8Var.y;
                        int i9 = wo8Var.z;
                        vz6 vz6Var2 = wo8Var.B;
                        long j = wo8Var.C;
                        long j2 = wo8Var.D;
                        long j3 = wo8Var.E;
                        ixe ixeVar = wo8Var.F;
                        fxe fxeVar = wo8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i9 == 0) {
                            z6 = true;
                        }
                        if (!cneVar.p() && jiaVar.a.b >= cneVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        evh.q(z);
                        a.s = new wo8(U, i2, jiaVar, oo8Var, oo8Var2, i3, zn8Var, i4, z2, edfVar, cneVar, i5, vz6Var, f, f2, n10Var, i6, k63Var, hi3Var, i7, z3, z4, i8, i9, i, z6, z5, vz6Var2, j, j2, j3, ixeVar, fxeVar);
                        a.c.a(true, true);
                        try {
                            c90 c90Var = a.h.l;
                            ap8Var.U();
                            v47 v47Var = (v47) c90Var.e;
                            d47 d47Var = v47Var.j;
                            d47Var.t();
                            v47Var.q0(d47Var.t);
                            return;
                        } catch (RemoteException e) {
                            cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ap8) ((WeakReference) this.c).get()) != null) {
                        wo8 wo8Var = a.s;
                        n94 n94Var = wo8Var.a;
                        int i = wo8Var.b;
                        jia jiaVar = wo8Var.c;
                        oo8 oo8Var = wo8Var.d;
                        oo8 oo8Var2 = wo8Var.e;
                        int i2 = wo8Var.f;
                        zn8 zn8Var = wo8Var.g;
                        int i3 = wo8Var.h;
                        cne cneVar = wo8Var.j;
                        int i4 = wo8Var.k;
                        edf edfVar = wo8Var.l;
                        vz6 vz6Var = wo8Var.m;
                        float f = wo8Var.n;
                        float f2 = wo8Var.o;
                        int i5 = wo8Var.p;
                        n10 n10Var = wo8Var.q;
                        k63 k63Var = wo8Var.r;
                        hi3 hi3Var = wo8Var.s;
                        int i6 = wo8Var.t;
                        boolean z3 = wo8Var.u;
                        boolean z4 = wo8Var.v;
                        int i7 = wo8Var.w;
                        boolean z5 = wo8Var.x;
                        boolean z6 = wo8Var.y;
                        int i8 = wo8Var.z;
                        int i9 = wo8Var.A;
                        vz6 vz6Var2 = wo8Var.B;
                        long j = wo8Var.C;
                        long j2 = wo8Var.D;
                        long j3 = wo8Var.E;
                        ixe ixeVar = wo8Var.F;
                        fxe fxeVar = wo8Var.G;
                        if (!cneVar.p() && jiaVar.a.b >= cneVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        evh.q(z2);
                        a.s = new wo8(n94Var, i, jiaVar, oo8Var, oo8Var2, i2, zn8Var, i3, z, edfVar, cneVar, i4, vz6Var, f, f2, n10Var, i5, k63Var, hi3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, ixeVar, fxeVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.D(z);
                            return;
                        } catch (RemoteException e) {
                            cdg.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(k63 k63Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ap8) ((WeakReference) this.c).get()) != null) {
                        wo8 wo8Var = a.s;
                        n94 n94Var = wo8Var.a;
                        int i = wo8Var.b;
                        jia jiaVar = wo8Var.c;
                        oo8 oo8Var = wo8Var.d;
                        oo8 oo8Var2 = wo8Var.e;
                        int i2 = wo8Var.f;
                        zn8 zn8Var = wo8Var.g;
                        int i3 = wo8Var.h;
                        boolean z2 = wo8Var.i;
                        cne cneVar = wo8Var.j;
                        int i4 = wo8Var.k;
                        edf edfVar = wo8Var.l;
                        vz6 vz6Var = wo8Var.m;
                        float f = wo8Var.n;
                        float f2 = wo8Var.o;
                        int i5 = wo8Var.p;
                        n10 n10Var = wo8Var.q;
                        hi3 hi3Var = wo8Var.s;
                        int i6 = wo8Var.t;
                        boolean z3 = wo8Var.u;
                        boolean z4 = wo8Var.v;
                        int i7 = wo8Var.w;
                        boolean z5 = wo8Var.x;
                        boolean z6 = wo8Var.y;
                        int i8 = wo8Var.z;
                        int i9 = wo8Var.A;
                        vz6 vz6Var2 = wo8Var.B;
                        long j = wo8Var.C;
                        long j2 = wo8Var.D;
                        long j3 = wo8Var.E;
                        ixe ixeVar = wo8Var.F;
                        fxe fxeVar = wo8Var.G;
                        if (!cneVar.p() && jiaVar.a.b >= cneVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        evh.q(z);
                        a.s = new wo8(n94Var, i, jiaVar, oo8Var, oo8Var2, i2, zn8Var, i3, z2, edfVar, cneVar, i4, vz6Var, f, f2, n10Var, i5, k63Var, hi3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j, j2, j3, ixeVar, fxeVar);
                        a.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public r94(Object obj, Object obj2, byte b) {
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

    private final void J(k63 k63Var) {
    }

    private final void J0(boolean z) {
    }

    private final void K0(boolean z) {
    }

    private final void O(oh9 oh9Var) {
    }

    private final void O0(fxe fxeVar) {
    }

    private final void P0(fxe fxeVar) {
    }

    private final void Q(oh9 oh9Var) {
    }

    private final void Q0(ixe ixeVar) {
    }

    private final void R(mo8 mo8Var) {
    }

    private final void R0(edf edfVar) {
    }

    private final void S(mo8 mo8Var) {
    }

    private final void S0(edf edfVar) {
    }

    private final void T(mo8 mo8Var) {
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

    private final void b(n10 n10Var) {
    }

    private final void c0(vz6 vz6Var) {
    }

    private final void d(n10 n10Var) {
    }

    private final void d0(vz6 vz6Var) {
    }

    private final void e0(jm7 jm7Var) {
    }

    private final void f0(jm7 jm7Var) {
    }

    private final void g0(jm7 jm7Var) {
    }

    private final void j0(zn8 zn8Var) {
    }

    private final void k0(zn8 zn8Var) {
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

    private final void p0(n94 n94Var) {
    }

    private final void q0(n94 n94Var) {
    }

    private final void r0(n94 n94Var) {
    }

    private final void s(int i) {
    }

    private final void s0(n94 n94Var) {
    }

    private final void u(lo8 lo8Var) {
    }

    private final void w(lo8 lo8Var) {
    }

    private final void w0(vz6 vz6Var) {
    }

    private final void x(k63 k63Var) {
    }

    private final void x0(vz6 vz6Var) {
    }

    private final void y0(int i) {
    }

    private final void z(oh9 oh9Var) {
    }

    private final void L0(int i, int i2) {
    }

    private final void M0(int i, int i2) {
    }

    private final void N0(cne cneVar, int i) {
    }

    private final void a0(int i, nz6 nz6Var) {
    }

    private final void b0(int i, nz6 nz6Var) {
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

    private final void z0(int i, oo8 oo8Var, oo8 oo8Var2) {
    }
}
