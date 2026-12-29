package defpackage;

import android.content.Context;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class s94 implements fq8 {
    public final byte a;
    public final Object b;
    public final Object c;

    public s94(l57 l57Var, sq8 sq8Var) {
        this.a = (byte) 2;
        this.b = new WeakReference(l57Var);
        this.c = new WeakReference(sq8Var);
    }

    @Override
    public final void A(l0f l0fVar) {
        byte b = this.a;
        Object obj = this.c;
        boolean z = false;
        switch (b) {
            case 0:
                ua0 ua0Var = (ua0) obj;
                vy vyVar = (vy) this.b;
                try {
                    ?? a = l0fVar.a(1);
                    int i = a;
                    if (l0fVar.a(2)) {
                        i = a + 1;
                    }
                    for (int i2 = 0; i2 < l0fVar.a.size(); i2++) {
                        int i3 = ((k0f) l0fVar.a.get(i2)).b.c;
                        if (i3 != 1 && i3 != 2) {
                            nu8.q(i3, "Unsupported track type: ", "ExoPlayerAssetLoader");
                        }
                    }
                    if (i > 0) {
                        vyVar.c(i);
                        ((fa4) ua0Var.f).V(true);
                        return;
                    }
                    String str = "The asset loader has no audio or video track to output.";
                    String a2 = l4i.a((Context) ua0Var.c, ((ky3) ua0Var.d).a);
                    if (a2 != null && xn7.k(a2)) {
                        z = true;
                    }
                    if (z) {
                        str = "The asset loader has no audio or video track to output. Try setting an image duration on input image MediaItems.";
                    }
                    vyVar.a(cb4.a(1001, new IllegalStateException(str)));
                    return;
                } catch (RuntimeException e) {
                    vyVar.a(cb4.a(1000, e));
                    return;
                }
            case 1:
                return;
            default:
                l57 a3 = a();
                if (a3 != null) {
                    a3.t();
                    if (((sq8) ((WeakReference) obj).get()) != null) {
                        a3.s = a3.s.a(l0fVar);
                        a3.c.a(true, false);
                        a3.d(new ej6(l0fVar, (byte) 19));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void B(int i, gq8 gq8Var, gq8 gq8Var2) {
        j0f j0fVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                zv6 zv6Var = (zv6) obj;
                if (i == 1) {
                    long j = zv6Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        zv6Var.d(j, gq8Var.f);
                    }
                    if (((fa4) this.b).g()) {
                        j2 = gq8Var2.f;
                    }
                    zv6Var.c = j2;
                    nm.r(zv6Var.e);
                    return;
                }
                return;
            default:
                l57 a = a();
                if (a != null) {
                    a.t();
                    if (((sq8) ((WeakReference) obj).get()) != null) {
                        oq8 oq8Var = a.s;
                        o94 o94Var = oq8Var.a;
                        int i2 = oq8Var.b;
                        dka dkaVar = oq8Var.c;
                        rp8 rp8Var = oq8Var.g;
                        int i3 = oq8Var.h;
                        boolean z2 = oq8Var.i;
                        dqe dqeVar = oq8Var.j;
                        int i4 = oq8Var.k;
                        ahf ahfVar = oq8Var.l;
                        c17 c17Var = oq8Var.m;
                        float f = oq8Var.n;
                        float f2 = oq8Var.o;
                        int i5 = oq8Var.p;
                        n10 n10Var = oq8Var.q;
                        l63 l63Var = oq8Var.r;
                        ii3 ii3Var = oq8Var.s;
                        int i6 = oq8Var.t;
                        boolean z3 = oq8Var.u;
                        boolean z4 = oq8Var.v;
                        int i7 = oq8Var.w;
                        boolean z5 = oq8Var.x;
                        boolean z6 = oq8Var.y;
                        int i8 = oq8Var.z;
                        int i9 = oq8Var.A;
                        c17 c17Var2 = oq8Var.B;
                        long j3 = oq8Var.C;
                        long j4 = oq8Var.D;
                        long j5 = oq8Var.E;
                        l0f l0fVar = oq8Var.F;
                        j0f j0fVar2 = oq8Var.G;
                        try {
                            if (!dqeVar.p()) {
                                j0fVar = j0fVar2;
                                if (dkaVar.a.b >= dqeVar.o()) {
                                    z = false;
                                    wyh.q(z);
                                    a.s = new oq8(o94Var, i2, dkaVar, gq8Var, gq8Var2, i, rp8Var, i3, z2, ahfVar, dqeVar, i4, c17Var, f, f2, n10Var, i5, l63Var, ii3Var, i6, z3, z4, i7, i8, i9, z5, z6, c17Var2, j3, j4, j5, l0fVar, j0fVar);
                                    a.c.a(true, true);
                                    d67 d67Var = (d67) a.h.l.e;
                                    l57 l57Var = d67Var.j;
                                    l57Var.t();
                                    d67Var.q0(l57Var.t);
                                    return;
                                }
                            } else {
                                j0fVar = j0fVar2;
                            }
                            d67 d67Var2 = (d67) a.h.l.e;
                            l57 l57Var2 = d67Var2.j;
                            l57Var2.t();
                            d67Var2.q0(l57Var2.t);
                            return;
                        } catch (RemoteException e) {
                            tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        wyh.q(z);
                        a.s = new oq8(o94Var, i2, dkaVar, gq8Var, gq8Var2, i, rp8Var, i3, z2, ahfVar, dqeVar, i4, c17Var, f, f2, n10Var, i5, l63Var, ii3Var, i6, z3, z4, i7, i8, i9, z5, z6, c17Var2, j3, j4, j5, l0fVar, j0fVar);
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
    public final void C(c17 c17Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                l57 a = a();
                if (a != null) {
                    a.t();
                    if (((sq8) ((WeakReference) this.c).get()) != null) {
                        oq8 oq8Var = a.s;
                        o94 o94Var = oq8Var.a;
                        int i = oq8Var.b;
                        dka dkaVar = oq8Var.c;
                        gq8 gq8Var = oq8Var.d;
                        gq8 gq8Var2 = oq8Var.e;
                        int i2 = oq8Var.f;
                        rp8 rp8Var = oq8Var.g;
                        int i3 = oq8Var.h;
                        boolean z2 = oq8Var.i;
                        dqe dqeVar = oq8Var.j;
                        int i4 = oq8Var.k;
                        ahf ahfVar = oq8Var.l;
                        c17 c17Var2 = oq8Var.m;
                        float f = oq8Var.n;
                        float f2 = oq8Var.o;
                        int i5 = oq8Var.p;
                        n10 n10Var = oq8Var.q;
                        l63 l63Var = oq8Var.r;
                        ii3 ii3Var = oq8Var.s;
                        int i6 = oq8Var.t;
                        boolean z3 = oq8Var.u;
                        boolean z4 = oq8Var.v;
                        int i7 = oq8Var.w;
                        boolean z5 = oq8Var.x;
                        boolean z6 = oq8Var.y;
                        int i8 = oq8Var.z;
                        int i9 = oq8Var.A;
                        long j = oq8Var.C;
                        long j2 = oq8Var.D;
                        long j3 = oq8Var.E;
                        l0f l0fVar = oq8Var.F;
                        j0f j0fVar = oq8Var.G;
                        if (!dqeVar.p() && dkaVar.a.b >= dqeVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        wyh.q(z);
                        a.s = new oq8(o94Var, i, dkaVar, gq8Var, gq8Var2, i2, rp8Var, i3, z2, ahfVar, dqeVar, i4, c17Var2, f, f2, n10Var, i5, l63Var, ii3Var, i6, z3, z4, i7, i8, i9, z5, z6, c17Var, j, j2, j3, l0fVar, j0fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.G();
                            return;
                        } catch (RemoteException e) {
                            tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void D(c17 c17Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                l57 a = a();
                if (a != null) {
                    a.t();
                    oq8 oq8Var = a.s;
                    o94 o94Var = oq8Var.a;
                    int i = oq8Var.b;
                    dka dkaVar = oq8Var.c;
                    gq8 gq8Var = oq8Var.d;
                    gq8 gq8Var2 = oq8Var.e;
                    int i2 = oq8Var.f;
                    rp8 rp8Var = oq8Var.g;
                    int i3 = oq8Var.h;
                    boolean z2 = oq8Var.i;
                    dqe dqeVar = oq8Var.j;
                    int i4 = oq8Var.k;
                    ahf ahfVar = oq8Var.l;
                    float f = oq8Var.n;
                    float f2 = oq8Var.o;
                    int i5 = oq8Var.p;
                    n10 n10Var = oq8Var.q;
                    l63 l63Var = oq8Var.r;
                    ii3 ii3Var = oq8Var.s;
                    int i6 = oq8Var.t;
                    boolean z3 = oq8Var.u;
                    boolean z4 = oq8Var.v;
                    int i7 = oq8Var.w;
                    boolean z5 = oq8Var.x;
                    boolean z6 = oq8Var.y;
                    int i8 = oq8Var.z;
                    int i9 = oq8Var.A;
                    c17 c17Var2 = oq8Var.B;
                    long j = oq8Var.C;
                    long j2 = oq8Var.D;
                    long j3 = oq8Var.E;
                    l0f l0fVar = oq8Var.F;
                    j0f j0fVar = oq8Var.G;
                    if (!dqeVar.p() && dkaVar.a.b >= dqeVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    wyh.q(z);
                    a.s = new oq8(o94Var, i, dkaVar, gq8Var, gq8Var2, i2, rp8Var, i3, z2, ahfVar, dqeVar, i4, c17Var, f, f2, n10Var, i5, l63Var, ii3Var, i6, z3, z4, i7, i8, i9, z5, z6, c17Var2, j, j2, j3, l0fVar, j0fVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.B(c17Var);
                        return;
                    } catch (RemoteException e) {
                        tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void E(dqe dqeVar, int i) {
        boolean z;
        byte b;
        gq8 gq8Var;
        l0f l0fVar;
        boolean z2;
        byte b2 = this.a;
        Object obj = this.c;
        switch (b2) {
            case 0:
                vy vyVar = (vy) this.b;
                ua0 ua0Var = (ua0) obj;
                try {
                    cqe cqeVar = new cqe();
                    dqeVar.n(0, cqeVar);
                    if (!cqeVar.j) {
                        if (ua0Var.a == 1) {
                            long j = cqeVar.l;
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
                                if (Math.abs(j2 - cqeVar.l) <= 20000) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                wyh.r(z, "Unexpected duration change: old=%s, new=%s", ua0Var.b, cqeVar.l);
                            }
                        }
                    }
                    return;
                } catch (RuntimeException e) {
                    vyVar.a(cb4.a(1000, e));
                    return;
                }
            case 1:
                return;
            default:
                l57 a = a();
                if (a != null) {
                    a.t();
                    sq8 sq8Var = (sq8) ((WeakReference) obj).get();
                    if (sq8Var != null) {
                        dka R0 = sq8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            oq8 oq8Var = a.s;
                            o94 o94Var = oq8Var.a;
                            int i2 = oq8Var.b;
                            dka dkaVar = oq8Var.c;
                            int i3 = oq8Var.f;
                            rp8 rp8Var = oq8Var.g;
                            int i4 = oq8Var.h;
                            boolean z3 = oq8Var.i;
                            dqe dqeVar2 = oq8Var.j;
                            int i5 = oq8Var.k;
                            ahf ahfVar = oq8Var.l;
                            c17 c17Var = oq8Var.m;
                            float f = oq8Var.n;
                            float f2 = oq8Var.o;
                            int i6 = oq8Var.p;
                            n10 n10Var = oq8Var.q;
                            l63 l63Var = oq8Var.r;
                            ii3 ii3Var = oq8Var.s;
                            int i7 = oq8Var.t;
                            boolean z4 = oq8Var.u;
                            boolean z5 = oq8Var.v;
                            int i8 = oq8Var.w;
                            boolean z6 = oq8Var.x;
                            boolean z7 = oq8Var.y;
                            int i9 = oq8Var.z;
                            int i10 = oq8Var.A;
                            c17 c17Var2 = oq8Var.B;
                            long j3 = oq8Var.C;
                            long j4 = oq8Var.D;
                            long j5 = oq8Var.E;
                            l0f l0fVar2 = oq8Var.F;
                            j0f j0fVar = oq8Var.G;
                            gq8 gq8Var2 = oq8Var.e;
                            gq8 gq8Var3 = R0.a;
                            if (!dqeVar2.p()) {
                                gq8Var = gq8Var2;
                                l0fVar = l0fVar2;
                                if (dkaVar.a.b >= dqeVar2.o()) {
                                    z2 = false;
                                    wyh.q(z2);
                                    a.s = new oq8(o94Var, i2, dkaVar, gq8Var, gq8Var3, i3, rp8Var, i4, z3, ahfVar, dqeVar2, i5, c17Var, f, f2, n10Var, i6, l63Var, ii3Var, i7, z4, z5, i8, i9, i10, z6, z7, c17Var2, j3, j4, j5, l0fVar, j0fVar);
                                }
                            } else {
                                gq8Var = gq8Var2;
                                l0fVar = l0fVar2;
                            }
                            z2 = true;
                            wyh.q(z2);
                            a.s = new oq8(o94Var, i2, dkaVar, gq8Var, gq8Var3, i3, rp8Var, i4, z3, ahfVar, dqeVar2, i5, c17Var, f, f2, n10Var, i6, l63Var, ii3Var, i7, z4, z5, i8, i9, i10, z6, z7, c17Var2, j3, j4, j5, l0fVar, j0fVar);
                        }
                        a.s = a.s.c(dqeVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.E(dqeVar);
                            return;
                        } catch (RemoteException e2) {
                            tgg.e("MediaSessionImpl", "Exception in using media1 API", e2);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void F(o94 o94Var) {
        byte b = this.a;
    }

    @Override
    public final void G(o94 o94Var) {
        String str;
        j0f j0fVar;
        boolean z;
        switch (this.a) {
            case 0:
                Throwable cause = o94Var.getCause();
                if ((cause instanceof qa4) && ((qa4) cause).a == 1) {
                    tgg.e("ExoPlayerAssetLoader", "Releasing the player timed out.", o94Var);
                    return;
                }
                fj9 fj9Var = cb4.b;
                int i = o94Var.a;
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
                Object obj = fj9Var.get(str);
                if (obj != null) {
                    num = obj;
                }
                ((vy) this.b).a(cb4.a(num.intValue(), o94Var));
                return;
            case 1:
                return;
            default:
                l57 a = a();
                if (a != null) {
                    a.t();
                    if (((sq8) ((WeakReference) this.c).get()) != null) {
                        oq8 oq8Var = a.s;
                        int i2 = oq8Var.b;
                        dka dkaVar = oq8Var.c;
                        gq8 gq8Var = oq8Var.d;
                        gq8 gq8Var2 = oq8Var.e;
                        int i3 = oq8Var.f;
                        rp8 rp8Var = oq8Var.g;
                        int i4 = oq8Var.h;
                        boolean z2 = oq8Var.i;
                        dqe dqeVar = oq8Var.j;
                        int i5 = oq8Var.k;
                        ahf ahfVar = oq8Var.l;
                        c17 c17Var = oq8Var.m;
                        float f = oq8Var.n;
                        float f2 = oq8Var.o;
                        int i6 = oq8Var.p;
                        n10 n10Var = oq8Var.q;
                        l63 l63Var = oq8Var.r;
                        ii3 ii3Var = oq8Var.s;
                        int i7 = oq8Var.t;
                        boolean z3 = oq8Var.u;
                        boolean z4 = oq8Var.v;
                        int i8 = oq8Var.w;
                        boolean z5 = oq8Var.x;
                        boolean z6 = oq8Var.y;
                        int i9 = oq8Var.z;
                        int i10 = oq8Var.A;
                        c17 c17Var2 = oq8Var.B;
                        long j = oq8Var.C;
                        long j2 = oq8Var.D;
                        long j3 = oq8Var.E;
                        l0f l0fVar = oq8Var.F;
                        j0f j0fVar2 = oq8Var.G;
                        try {
                            if (!dqeVar.p()) {
                                j0fVar = j0fVar2;
                                if (dkaVar.a.b >= dqeVar.o()) {
                                    z = false;
                                    wyh.q(z);
                                    a.s = new oq8(o94Var, i2, dkaVar, gq8Var, gq8Var2, i3, rp8Var, i4, z2, ahfVar, dqeVar, i5, c17Var, f, f2, n10Var, i6, l63Var, ii3Var, i7, z3, z4, i8, i9, i10, z5, z6, c17Var2, j, j2, j3, l0fVar, j0fVar);
                                    a.c.a(true, true);
                                    d67 d67Var = (d67) a.h.l.e;
                                    l57 l57Var = d67Var.j;
                                    l57Var.t();
                                    d67Var.q0(l57Var.t);
                                    return;
                                }
                            } else {
                                j0fVar = j0fVar2;
                            }
                            d67 d67Var2 = (d67) a.h.l.e;
                            l57 l57Var2 = d67Var2.j;
                            l57Var2.t();
                            d67Var2.q0(l57Var2.t);
                            return;
                        } catch (RemoteException e) {
                            tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        wyh.q(z);
                        a.s = new oq8(o94Var, i2, dkaVar, gq8Var, gq8Var2, i3, rp8Var, i4, z2, ahfVar, dqeVar, i5, c17Var, f, f2, n10Var, i6, l63Var, ii3Var, i7, z3, z4, i8, i9, i10, z5, z6, c17Var2, j, j2, j3, l0fVar, j0fVar);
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
    public final void H(gj9 gj9Var) {
        byte b = this.a;
    }

    @Override
    public final void I(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void K(rp8 rp8Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                l57 a = a();
                if (a != null) {
                    a.t();
                    if (((sq8) ((WeakReference) this.c).get()) != null) {
                        oq8 oq8Var = a.s;
                        o94 o94Var = oq8Var.a;
                        int i = oq8Var.b;
                        dka dkaVar = oq8Var.c;
                        gq8 gq8Var = oq8Var.d;
                        gq8 gq8Var2 = oq8Var.e;
                        int i2 = oq8Var.f;
                        int i3 = oq8Var.h;
                        boolean z2 = oq8Var.i;
                        dqe dqeVar = oq8Var.j;
                        int i4 = oq8Var.k;
                        ahf ahfVar = oq8Var.l;
                        c17 c17Var = oq8Var.m;
                        float f = oq8Var.n;
                        float f2 = oq8Var.o;
                        int i5 = oq8Var.p;
                        n10 n10Var = oq8Var.q;
                        l63 l63Var = oq8Var.r;
                        ii3 ii3Var = oq8Var.s;
                        int i6 = oq8Var.t;
                        boolean z3 = oq8Var.u;
                        boolean z4 = oq8Var.v;
                        int i7 = oq8Var.w;
                        boolean z5 = oq8Var.x;
                        boolean z6 = oq8Var.y;
                        int i8 = oq8Var.z;
                        int i9 = oq8Var.A;
                        c17 c17Var2 = oq8Var.B;
                        long j = oq8Var.C;
                        long j2 = oq8Var.D;
                        long j3 = oq8Var.E;
                        l0f l0fVar = oq8Var.F;
                        j0f j0fVar = oq8Var.G;
                        if (!dqeVar.p() && dkaVar.a.b >= dqeVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        wyh.q(z);
                        a.s = new oq8(o94Var, i, dkaVar, gq8Var, gq8Var2, i2, rp8Var, i3, z2, ahfVar, dqeVar, i4, c17Var, f, f2, n10Var, i5, l63Var, ii3Var, i6, z3, z4, i7, i8, i9, z5, z6, c17Var2, j, j2, j3, l0fVar, j0fVar);
                        a.c.a(true, true);
                        try {
                            d67 d67Var = (d67) a.h.l.e;
                            l57 l57Var = d67Var.j;
                            l57Var.t();
                            d67Var.q0(l57Var.t);
                            return;
                        } catch (RemoteException e) {
                            tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(dq8 dq8Var) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                l57 a = a();
                if (a != null) {
                    a.t();
                    if (((sq8) ((WeakReference) this.c).get()) != null) {
                        a.f(dq8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void M(on7 on7Var) {
        byte b = this.a;
    }

    @Override
    public final void N(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                l57 a = a();
                if (a != null) {
                    a.t();
                    if (((sq8) ((WeakReference) this.c).get()) != null) {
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
                fa4 fa4Var = (fa4) this.b;
                zv6 zv6Var = (zv6) obj;
                yv6 yv6Var = zv6Var.e;
                if (z) {
                    zv6Var.c = fa4Var.k();
                } else {
                    long k = fa4Var.k();
                    long j = zv6Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        zv6Var.d(j, k);
                    }
                    zv6Var.c = -9223372036854775807L;
                }
                nm.r(yv6Var);
                if (!z) {
                    nm.i3(yv6Var, 60000L);
                    return;
                }
                return;
            default:
                l57 a = a();
                if (a != null) {
                    a.t();
                    if (((sq8) ((WeakReference) obj).get()) != null) {
                        oq8 oq8Var = a.s;
                        o94 o94Var = oq8Var.a;
                        int i = oq8Var.b;
                        dka dkaVar = oq8Var.c;
                        gq8 gq8Var = oq8Var.d;
                        gq8 gq8Var2 = oq8Var.e;
                        int i2 = oq8Var.f;
                        rp8 rp8Var = oq8Var.g;
                        int i3 = oq8Var.h;
                        boolean z3 = oq8Var.i;
                        dqe dqeVar = oq8Var.j;
                        int i4 = oq8Var.k;
                        ahf ahfVar = oq8Var.l;
                        c17 c17Var = oq8Var.m;
                        float f = oq8Var.n;
                        float f2 = oq8Var.o;
                        int i5 = oq8Var.p;
                        n10 n10Var = oq8Var.q;
                        l63 l63Var = oq8Var.r;
                        ii3 ii3Var = oq8Var.s;
                        int i6 = oq8Var.t;
                        boolean z4 = oq8Var.u;
                        boolean z5 = oq8Var.v;
                        int i7 = oq8Var.w;
                        boolean z6 = oq8Var.y;
                        int i8 = oq8Var.z;
                        int i9 = oq8Var.A;
                        c17 c17Var2 = oq8Var.B;
                        long j2 = oq8Var.C;
                        long j3 = oq8Var.D;
                        long j4 = oq8Var.E;
                        l0f l0fVar = oq8Var.F;
                        j0f j0fVar = oq8Var.G;
                        if (!dqeVar.p() && dkaVar.a.b >= dqeVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        wyh.q(z2);
                        a.s = new oq8(o94Var, i, dkaVar, gq8Var, gq8Var2, i2, rp8Var, i3, z3, ahfVar, dqeVar, i4, c17Var, f, f2, n10Var, i5, l63Var, ii3Var, i6, z4, z5, i7, i8, i9, z, z6, c17Var2, j2, j3, j4, l0fVar, j0fVar);
                        a.c.a(true, true);
                        try {
                            d67 d67Var = (d67) a.h.l.e;
                            l57 l57Var = d67Var.j;
                            l57Var.t();
                            d67Var.q0(l57Var.t);
                        } catch (RemoteException e) {
                            tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final l57 a() {
        return (l57) ((WeakReference) this.b).get();
    }

    @Override
    public final void c(int i) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                l57 a = a();
                if (a != null) {
                    a.t();
                    if (((sq8) ((WeakReference) this.c).get()) != null) {
                        oq8 oq8Var = a.s;
                        o94 o94Var = oq8Var.a;
                        int i2 = oq8Var.b;
                        dka dkaVar = oq8Var.c;
                        gq8 gq8Var = oq8Var.d;
                        gq8 gq8Var2 = oq8Var.e;
                        int i3 = oq8Var.f;
                        rp8 rp8Var = oq8Var.g;
                        int i4 = oq8Var.h;
                        boolean z2 = oq8Var.i;
                        dqe dqeVar = oq8Var.j;
                        int i5 = oq8Var.k;
                        ahf ahfVar = oq8Var.l;
                        c17 c17Var = oq8Var.m;
                        float f = oq8Var.n;
                        float f2 = oq8Var.o;
                        n10 n10Var = oq8Var.q;
                        l63 l63Var = oq8Var.r;
                        ii3 ii3Var = oq8Var.s;
                        int i6 = oq8Var.t;
                        boolean z3 = oq8Var.u;
                        boolean z4 = oq8Var.v;
                        int i7 = oq8Var.w;
                        boolean z5 = oq8Var.x;
                        boolean z6 = oq8Var.y;
                        int i8 = oq8Var.z;
                        int i9 = oq8Var.A;
                        c17 c17Var2 = oq8Var.B;
                        long j = oq8Var.C;
                        long j2 = oq8Var.D;
                        long j3 = oq8Var.E;
                        l0f l0fVar = oq8Var.F;
                        j0f j0fVar = oq8Var.G;
                        if (!dqeVar.p() && dkaVar.a.b >= dqeVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        wyh.q(z);
                        a.s = new oq8(o94Var, i2, dkaVar, gq8Var, gq8Var2, i3, rp8Var, i4, z2, ahfVar, dqeVar, i5, c17Var, f, f2, n10Var, i, l63Var, ii3Var, i6, z3, z4, i7, i8, i9, z5, z6, c17Var2, j, j2, j3, l0fVar, j0fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void e(ahf ahfVar) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                l57 a = a();
                if (a != null) {
                    a.t();
                    oq8 oq8Var = a.s;
                    o94 o94Var = oq8Var.a;
                    int i = oq8Var.b;
                    dka dkaVar = oq8Var.c;
                    gq8 gq8Var = oq8Var.d;
                    gq8 gq8Var2 = oq8Var.e;
                    int i2 = oq8Var.f;
                    rp8 rp8Var = oq8Var.g;
                    int i3 = oq8Var.h;
                    boolean z2 = oq8Var.i;
                    dqe dqeVar = oq8Var.j;
                    int i4 = oq8Var.k;
                    c17 c17Var = oq8Var.m;
                    float f = oq8Var.n;
                    float f2 = oq8Var.o;
                    int i5 = oq8Var.p;
                    n10 n10Var = oq8Var.q;
                    l63 l63Var = oq8Var.r;
                    ii3 ii3Var = oq8Var.s;
                    int i6 = oq8Var.t;
                    boolean z3 = oq8Var.u;
                    boolean z4 = oq8Var.v;
                    int i7 = oq8Var.w;
                    boolean z5 = oq8Var.x;
                    boolean z6 = oq8Var.y;
                    int i8 = oq8Var.z;
                    int i9 = oq8Var.A;
                    c17 c17Var2 = oq8Var.B;
                    long j = oq8Var.C;
                    long j2 = oq8Var.D;
                    long j3 = oq8Var.E;
                    l0f l0fVar = oq8Var.F;
                    j0f j0fVar = oq8Var.G;
                    if (!dqeVar.p() && dkaVar.a.b >= dqeVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    wyh.q(z);
                    a.s = new oq8(o94Var, i, dkaVar, gq8Var, gq8Var2, i2, rp8Var, i3, z2, ahfVar, dqeVar, i4, c17Var, f, f2, n10Var, i5, l63Var, ii3Var, i6, z3, z4, i7, i8, i9, z5, z6, c17Var2, j, j2, j3, l0fVar, j0fVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                l57 a = a();
                if (a != null) {
                    a.t();
                    if (((sq8) ((WeakReference) this.c).get()) != null) {
                        oq8 oq8Var = a.s;
                        a.s = oq8Var.b(oq8Var.w, i, oq8Var.v);
                        a.c.a(true, true);
                        try {
                            d67 d67Var = (d67) a.h.l.e;
                            l57 l57Var = d67Var.j;
                            l57Var.t();
                            d67Var.q0(l57Var.t);
                            return;
                        } catch (RemoteException e) {
                            tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                l57 a = a();
                if (a != null) {
                    a.t();
                    if (((sq8) ((WeakReference) this.c).get()) != null) {
                        oq8 oq8Var = a.s;
                        o94 o94Var = oq8Var.a;
                        int i2 = oq8Var.b;
                        dka dkaVar = oq8Var.c;
                        gq8 gq8Var = oq8Var.d;
                        gq8 gq8Var2 = oq8Var.e;
                        int i3 = oq8Var.f;
                        rp8 rp8Var = oq8Var.g;
                        boolean z2 = oq8Var.i;
                        dqe dqeVar = oq8Var.j;
                        int i4 = oq8Var.k;
                        ahf ahfVar = oq8Var.l;
                        c17 c17Var = oq8Var.m;
                        float f = oq8Var.n;
                        float f2 = oq8Var.o;
                        int i5 = oq8Var.p;
                        n10 n10Var = oq8Var.q;
                        l63 l63Var = oq8Var.r;
                        ii3 ii3Var = oq8Var.s;
                        int i6 = oq8Var.t;
                        boolean z3 = oq8Var.u;
                        boolean z4 = oq8Var.v;
                        int i7 = oq8Var.w;
                        boolean z5 = oq8Var.x;
                        boolean z6 = oq8Var.y;
                        int i8 = oq8Var.z;
                        int i9 = oq8Var.A;
                        c17 c17Var2 = oq8Var.B;
                        long j = oq8Var.C;
                        long j2 = oq8Var.D;
                        long j3 = oq8Var.E;
                        l0f l0fVar = oq8Var.F;
                        j0f j0fVar = oq8Var.G;
                        if (!dqeVar.p() && dkaVar.a.b >= dqeVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        wyh.q(z);
                        a.s = new oq8(o94Var, i2, dkaVar, gq8Var, gq8Var2, i3, rp8Var, i, z2, ahfVar, dqeVar, i4, c17Var, f, f2, n10Var, i5, l63Var, ii3Var, i6, z3, z4, i7, i8, i9, z5, z6, c17Var2, j, j2, j3, l0fVar, j0fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.C(i);
                            return;
                        } catch (RemoteException e) {
                            tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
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
    public final void i(eq8 eq8Var) {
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
                l57 a = a();
                if (a != null) {
                    a.t();
                    if (((sq8) ((WeakReference) this.c).get()) != null) {
                        oq8 oq8Var = a.s;
                        o94 o94Var = oq8Var.a;
                        int i = oq8Var.b;
                        dka dkaVar = oq8Var.c;
                        gq8 gq8Var = oq8Var.d;
                        gq8 gq8Var2 = oq8Var.e;
                        int i2 = oq8Var.f;
                        rp8 rp8Var = oq8Var.g;
                        int i3 = oq8Var.h;
                        boolean z2 = oq8Var.i;
                        dqe dqeVar = oq8Var.j;
                        int i4 = oq8Var.k;
                        ahf ahfVar = oq8Var.l;
                        c17 c17Var = oq8Var.m;
                        float f = oq8Var.n;
                        float f2 = oq8Var.o;
                        int i5 = oq8Var.p;
                        l63 l63Var = oq8Var.r;
                        ii3 ii3Var = oq8Var.s;
                        int i6 = oq8Var.t;
                        boolean z3 = oq8Var.u;
                        boolean z4 = oq8Var.v;
                        int i7 = oq8Var.w;
                        boolean z5 = oq8Var.x;
                        boolean z6 = oq8Var.y;
                        int i8 = oq8Var.z;
                        int i9 = oq8Var.A;
                        c17 c17Var2 = oq8Var.B;
                        long j = oq8Var.C;
                        long j2 = oq8Var.D;
                        long j3 = oq8Var.E;
                        l0f l0fVar = oq8Var.F;
                        j0f j0fVar = oq8Var.G;
                        if (!dqeVar.p() && dkaVar.a.b >= dqeVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        wyh.q(z);
                        a.s = new oq8(o94Var, i, dkaVar, gq8Var, gq8Var2, i2, rp8Var, i3, z2, ahfVar, dqeVar, i4, c17Var, f, f2, n10Var, i5, l63Var, ii3Var, i6, z3, z4, i7, i8, i9, z5, z6, c17Var2, j, j2, j3, l0fVar, j0fVar);
                        a.c.a(true, true);
                        try {
                            d67 d67Var = (d67) a.h.l.e;
                            l57 l57Var = d67Var.j;
                            l57Var.t();
                            l57Var.t.H().getClass();
                            ((s47) d67Var.p.b).a.setPlaybackToLocal(n10Var.b());
                            return;
                        } catch (RemoteException e) {
                            tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void m(j0f j0fVar) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                l57 a = a();
                if (a != null) {
                    a.t();
                    if (((sq8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(j0fVar);
                        a.c.a(true, true);
                        a.d(new ej6(j0fVar, (byte) 21));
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
                l57 a = a();
                if (a != null) {
                    a.t();
                    if (((sq8) ((WeakReference) this.c).get()) != null) {
                        oq8 oq8Var = a.s;
                        o94 o94Var = oq8Var.a;
                        int i = oq8Var.b;
                        dka dkaVar = oq8Var.c;
                        gq8 gq8Var = oq8Var.d;
                        gq8 gq8Var2 = oq8Var.e;
                        int i2 = oq8Var.f;
                        rp8 rp8Var = oq8Var.g;
                        int i3 = oq8Var.h;
                        boolean z3 = oq8Var.i;
                        dqe dqeVar = oq8Var.j;
                        int i4 = oq8Var.k;
                        ahf ahfVar = oq8Var.l;
                        c17 c17Var = oq8Var.m;
                        float f = oq8Var.n;
                        float f2 = oq8Var.o;
                        int i5 = oq8Var.p;
                        n10 n10Var = oq8Var.q;
                        l63 l63Var = oq8Var.r;
                        ii3 ii3Var = oq8Var.s;
                        int i6 = oq8Var.t;
                        boolean z4 = oq8Var.u;
                        boolean z5 = oq8Var.v;
                        int i7 = oq8Var.w;
                        boolean z6 = oq8Var.x;
                        int i8 = oq8Var.z;
                        int i9 = oq8Var.A;
                        c17 c17Var2 = oq8Var.B;
                        long j = oq8Var.C;
                        long j2 = oq8Var.D;
                        long j3 = oq8Var.E;
                        l0f l0fVar = oq8Var.F;
                        j0f j0fVar = oq8Var.G;
                        if (!dqeVar.p() && dkaVar.a.b >= dqeVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        wyh.q(z2);
                        a.s = new oq8(o94Var, i, dkaVar, gq8Var, gq8Var2, i2, rp8Var, i3, z3, ahfVar, dqeVar, i4, c17Var, f, f2, n10Var, i5, l63Var, ii3Var, i6, z4, z5, i7, i8, i9, z6, z, c17Var2, j, j2, j3, l0fVar, j0fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                l57 a = a();
                if (a != null) {
                    a.t();
                    cl2 cl2Var = a.g.b;
                    fv5 t = cl2Var.t();
                    for (int i = 0; i < t.size(); i++) {
                        j47 j47Var = (j47) t.get(i);
                        cl2Var.K();
                        uu2 uu2Var = (uu2) ((bu) cl2Var.c).get(j47Var);
                        a.c(j47Var, new ej6((byte) 20));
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
                l57 a = a();
                if (a != null) {
                    a.t();
                    if (((sq8) ((WeakReference) this.c).get()) != null) {
                        oq8 oq8Var = a.s;
                        a.s = oq8Var.b(i, oq8Var.z, z);
                        a.c.a(true, true);
                        try {
                            d67 d67Var = (d67) a.h.l.e;
                            l57 l57Var = d67Var.j;
                            l57Var.t();
                            d67Var.q0(l57Var.t);
                            return;
                        } catch (RemoteException e) {
                            tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                l57 a = a();
                if (a != null) {
                    a.t();
                    oq8 oq8Var = a.s;
                    o94 o94Var = oq8Var.a;
                    int i = oq8Var.b;
                    dka dkaVar = oq8Var.c;
                    gq8 gq8Var = oq8Var.d;
                    gq8 gq8Var2 = oq8Var.e;
                    int i2 = oq8Var.f;
                    rp8 rp8Var = oq8Var.g;
                    int i3 = oq8Var.h;
                    boolean z2 = oq8Var.i;
                    dqe dqeVar = oq8Var.j;
                    int i4 = oq8Var.k;
                    ahf ahfVar = oq8Var.l;
                    c17 c17Var = oq8Var.m;
                    float f2 = oq8Var.n;
                    int i5 = oq8Var.p;
                    n10 n10Var = oq8Var.q;
                    l63 l63Var = oq8Var.r;
                    ii3 ii3Var = oq8Var.s;
                    int i6 = oq8Var.t;
                    boolean z3 = oq8Var.u;
                    boolean z4 = oq8Var.v;
                    int i7 = oq8Var.w;
                    boolean z5 = oq8Var.x;
                    boolean z6 = oq8Var.y;
                    int i8 = oq8Var.z;
                    int i9 = oq8Var.A;
                    c17 c17Var2 = oq8Var.B;
                    long j = oq8Var.C;
                    long j2 = oq8Var.D;
                    long j3 = oq8Var.E;
                    l0f l0fVar = oq8Var.F;
                    j0f j0fVar = oq8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!dqeVar.p() && dkaVar.a.b >= dqeVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    wyh.q(z);
                    a.s = new oq8(o94Var, i, dkaVar, gq8Var, gq8Var2, i2, rp8Var, i3, z2, ahfVar, dqeVar, i4, c17Var, f, f2, n10Var, i5, l63Var, ii3Var, i6, z3, z4, i7, i8, i9, z5, z6, c17Var2, j, j2, j3, l0fVar, j0fVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void r(int i, u07 u07Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                l57 a = a();
                if (a != null) {
                    a.t();
                    if (((sq8) ((WeakReference) this.c).get()) != null) {
                        oq8 oq8Var = a.s;
                        o94 o94Var = oq8Var.a;
                        dka dkaVar = oq8Var.c;
                        gq8 gq8Var = oq8Var.d;
                        gq8 gq8Var2 = oq8Var.e;
                        int i2 = oq8Var.f;
                        rp8 rp8Var = oq8Var.g;
                        int i3 = oq8Var.h;
                        boolean z2 = oq8Var.i;
                        dqe dqeVar = oq8Var.j;
                        int i4 = oq8Var.k;
                        ahf ahfVar = oq8Var.l;
                        c17 c17Var = oq8Var.m;
                        float f = oq8Var.n;
                        float f2 = oq8Var.o;
                        int i5 = oq8Var.p;
                        n10 n10Var = oq8Var.q;
                        l63 l63Var = oq8Var.r;
                        ii3 ii3Var = oq8Var.s;
                        int i6 = oq8Var.t;
                        boolean z3 = oq8Var.u;
                        boolean z4 = oq8Var.v;
                        int i7 = oq8Var.w;
                        boolean z5 = oq8Var.x;
                        boolean z6 = oq8Var.y;
                        int i8 = oq8Var.z;
                        int i9 = oq8Var.A;
                        c17 c17Var2 = oq8Var.B;
                        long j = oq8Var.C;
                        long j2 = oq8Var.D;
                        long j3 = oq8Var.E;
                        l0f l0fVar = oq8Var.F;
                        j0f j0fVar = oq8Var.G;
                        if (!dqeVar.p() && dkaVar.a.b >= dqeVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        wyh.q(z);
                        a.s = new oq8(o94Var, i, dkaVar, gq8Var, gq8Var2, i2, rp8Var, i3, z2, ahfVar, dqeVar, i4, c17Var, f, f2, n10Var, i5, l63Var, ii3Var, i6, z3, z4, i7, i8, i9, z5, z6, c17Var2, j, j2, j3, l0fVar, j0fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.y(u07Var);
                            return;
                        } catch (RemoteException e) {
                            tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                l57 a = a();
                if (a != null) {
                    a.t();
                    sq8 sq8Var = (sq8) ((WeakReference) this.c).get();
                    if (sq8Var != null) {
                        oq8 oq8Var = a.s;
                        o94 U = sq8Var.U();
                        int i2 = oq8Var.b;
                        dka dkaVar = oq8Var.c;
                        gq8 gq8Var = oq8Var.d;
                        gq8 gq8Var2 = oq8Var.e;
                        int i3 = oq8Var.f;
                        rp8 rp8Var = oq8Var.g;
                        int i4 = oq8Var.h;
                        boolean z2 = oq8Var.i;
                        dqe dqeVar = oq8Var.j;
                        int i5 = oq8Var.k;
                        ahf ahfVar = oq8Var.l;
                        c17 c17Var = oq8Var.m;
                        float f = oq8Var.n;
                        float f2 = oq8Var.o;
                        int i6 = oq8Var.p;
                        n10 n10Var = oq8Var.q;
                        l63 l63Var = oq8Var.r;
                        ii3 ii3Var = oq8Var.s;
                        int i7 = oq8Var.t;
                        boolean z3 = oq8Var.u;
                        boolean z4 = oq8Var.v;
                        int i8 = oq8Var.w;
                        boolean z5 = oq8Var.y;
                        int i9 = oq8Var.z;
                        c17 c17Var2 = oq8Var.B;
                        long j = oq8Var.C;
                        long j2 = oq8Var.D;
                        long j3 = oq8Var.E;
                        l0f l0fVar = oq8Var.F;
                        j0f j0fVar = oq8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i9 == 0) {
                            z6 = true;
                        }
                        if (!dqeVar.p() && dkaVar.a.b >= dqeVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        wyh.q(z);
                        a.s = new oq8(U, i2, dkaVar, gq8Var, gq8Var2, i3, rp8Var, i4, z2, ahfVar, dqeVar, i5, c17Var, f, f2, n10Var, i6, l63Var, ii3Var, i7, z3, z4, i8, i9, i, z6, z5, c17Var2, j, j2, j3, l0fVar, j0fVar);
                        a.c.a(true, true);
                        try {
                            c90 c90Var = a.h.l;
                            sq8Var.U();
                            d67 d67Var = (d67) c90Var.e;
                            l57 l57Var = d67Var.j;
                            l57Var.t();
                            d67Var.q0(l57Var.t);
                            return;
                        } catch (RemoteException e) {
                            tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                l57 a = a();
                if (a != null) {
                    a.t();
                    if (((sq8) ((WeakReference) this.c).get()) != null) {
                        oq8 oq8Var = a.s;
                        o94 o94Var = oq8Var.a;
                        int i = oq8Var.b;
                        dka dkaVar = oq8Var.c;
                        gq8 gq8Var = oq8Var.d;
                        gq8 gq8Var2 = oq8Var.e;
                        int i2 = oq8Var.f;
                        rp8 rp8Var = oq8Var.g;
                        int i3 = oq8Var.h;
                        dqe dqeVar = oq8Var.j;
                        int i4 = oq8Var.k;
                        ahf ahfVar = oq8Var.l;
                        c17 c17Var = oq8Var.m;
                        float f = oq8Var.n;
                        float f2 = oq8Var.o;
                        int i5 = oq8Var.p;
                        n10 n10Var = oq8Var.q;
                        l63 l63Var = oq8Var.r;
                        ii3 ii3Var = oq8Var.s;
                        int i6 = oq8Var.t;
                        boolean z3 = oq8Var.u;
                        boolean z4 = oq8Var.v;
                        int i7 = oq8Var.w;
                        boolean z5 = oq8Var.x;
                        boolean z6 = oq8Var.y;
                        int i8 = oq8Var.z;
                        int i9 = oq8Var.A;
                        c17 c17Var2 = oq8Var.B;
                        long j = oq8Var.C;
                        long j2 = oq8Var.D;
                        long j3 = oq8Var.E;
                        l0f l0fVar = oq8Var.F;
                        j0f j0fVar = oq8Var.G;
                        if (!dqeVar.p() && dkaVar.a.b >= dqeVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        wyh.q(z2);
                        a.s = new oq8(o94Var, i, dkaVar, gq8Var, gq8Var2, i2, rp8Var, i3, z, ahfVar, dqeVar, i4, c17Var, f, f2, n10Var, i5, l63Var, ii3Var, i6, z3, z4, i7, i8, i9, z5, z6, c17Var2, j, j2, j3, l0fVar, j0fVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.D(z);
                            return;
                        } catch (RemoteException e) {
                            tgg.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(l63 l63Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                l57 a = a();
                if (a != null) {
                    a.t();
                    if (((sq8) ((WeakReference) this.c).get()) != null) {
                        oq8 oq8Var = a.s;
                        o94 o94Var = oq8Var.a;
                        int i = oq8Var.b;
                        dka dkaVar = oq8Var.c;
                        gq8 gq8Var = oq8Var.d;
                        gq8 gq8Var2 = oq8Var.e;
                        int i2 = oq8Var.f;
                        rp8 rp8Var = oq8Var.g;
                        int i3 = oq8Var.h;
                        boolean z2 = oq8Var.i;
                        dqe dqeVar = oq8Var.j;
                        int i4 = oq8Var.k;
                        ahf ahfVar = oq8Var.l;
                        c17 c17Var = oq8Var.m;
                        float f = oq8Var.n;
                        float f2 = oq8Var.o;
                        int i5 = oq8Var.p;
                        n10 n10Var = oq8Var.q;
                        ii3 ii3Var = oq8Var.s;
                        int i6 = oq8Var.t;
                        boolean z3 = oq8Var.u;
                        boolean z4 = oq8Var.v;
                        int i7 = oq8Var.w;
                        boolean z5 = oq8Var.x;
                        boolean z6 = oq8Var.y;
                        int i8 = oq8Var.z;
                        int i9 = oq8Var.A;
                        c17 c17Var2 = oq8Var.B;
                        long j = oq8Var.C;
                        long j2 = oq8Var.D;
                        long j3 = oq8Var.E;
                        l0f l0fVar = oq8Var.F;
                        j0f j0fVar = oq8Var.G;
                        if (!dqeVar.p() && dkaVar.a.b >= dqeVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        wyh.q(z);
                        a.s = new oq8(o94Var, i, dkaVar, gq8Var, gq8Var2, i2, rp8Var, i3, z2, ahfVar, dqeVar, i4, c17Var, f, f2, n10Var, i5, l63Var, ii3Var, i6, z3, z4, i7, i8, i9, z5, z6, c17Var2, j, j2, j3, l0fVar, j0fVar);
                        a.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public s94(Object obj, Object obj2, byte b) {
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

    private final void J(l63 l63Var) {
    }

    private final void J0(boolean z) {
    }

    private final void K0(boolean z) {
    }

    private final void O(gj9 gj9Var) {
    }

    private final void O0(j0f j0fVar) {
    }

    private final void P0(j0f j0fVar) {
    }

    private final void Q(gj9 gj9Var) {
    }

    private final void Q0(l0f l0fVar) {
    }

    private final void R(eq8 eq8Var) {
    }

    private final void R0(ahf ahfVar) {
    }

    private final void S(eq8 eq8Var) {
    }

    private final void S0(ahf ahfVar) {
    }

    private final void T(eq8 eq8Var) {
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

    private final void c0(c17 c17Var) {
    }

    private final void d(n10 n10Var) {
    }

    private final void d0(c17 c17Var) {
    }

    private final void e0(on7 on7Var) {
    }

    private final void f0(on7 on7Var) {
    }

    private final void g0(on7 on7Var) {
    }

    private final void j0(rp8 rp8Var) {
    }

    private final void k0(rp8 rp8Var) {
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

    private final void p0(o94 o94Var) {
    }

    private final void q0(o94 o94Var) {
    }

    private final void r0(o94 o94Var) {
    }

    private final void s(int i) {
    }

    private final void s0(o94 o94Var) {
    }

    private final void u(dq8 dq8Var) {
    }

    private final void w(dq8 dq8Var) {
    }

    private final void w0(c17 c17Var) {
    }

    private final void x(l63 l63Var) {
    }

    private final void x0(c17 c17Var) {
    }

    private final void y0(int i) {
    }

    private final void z(gj9 gj9Var) {
    }

    private final void L0(int i, int i2) {
    }

    private final void M0(int i, int i2) {
    }

    private final void N0(dqe dqeVar, int i) {
    }

    private final void a0(int i, u07 u07Var) {
    }

    private final void b0(int i, u07 u07Var) {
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

    private final void z0(int i, gq8 gq8Var, gq8 gq8Var2) {
    }
}
