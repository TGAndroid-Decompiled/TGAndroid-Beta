package defpackage;

import android.content.Context;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class hc4 implements pv8 {
    public final byte a;
    public final Object b;
    public final Object c;

    public hc4(w97 w97Var, cw8 cw8Var) {
        this.a = (byte) 2;
        this.b = new WeakReference(w97Var);
        this.c = new WeakReference(cw8Var);
    }

    @Override
    public final void A(ykc ykcVar) {
        byte b = this.a;
        Object obj = this.c;
        boolean z = false;
        switch (b) {
            case 0:
                ma0 ma0Var = (ma0) obj;
                my myVar = (my) this.b;
                try {
                    ?? a = ykcVar.a(1);
                    int i = a;
                    if (ykcVar.a(2)) {
                        i = a + 1;
                    }
                    for (int i2 = 0; i2 < ykcVar.a.size(); i2++) {
                        int i3 = ((xkc) ykcVar.a.get(i2)).b.c;
                        if (i3 != 1 && i3 != 2) {
                            wz8.q(i3, "Unsupported track type: ", "ExoPlayerAssetLoader");
                        }
                    }
                    if (i > 0) {
                        myVar.c(i);
                        ((vc4) ma0Var.f).V(true);
                        return;
                    }
                    String str = "The asset loader has no audio or video track to output.";
                    String a2 = xnf.a((Context) ma0Var.c, ((j04) ma0Var.d).a);
                    if (a2 != null && ns7.k(a2)) {
                        z = true;
                    }
                    if (z) {
                        str = "The asset loader has no audio or video track to output. Try setting an image duration on input image MediaItems.";
                    }
                    myVar.a(td4.a(1001, new IllegalStateException(str)));
                    return;
                } catch (RuntimeException e) {
                    myVar.a(td4.a(1000, e));
                    return;
                }
            case 1:
                return;
            default:
                w97 a3 = a();
                if (a3 != null) {
                    a3.t();
                    if (((cw8) ((WeakReference) obj).get()) != null) {
                        a3.s = a3.s.a(ykcVar);
                        a3.c.a(true, false);
                        a3.d(new nn6(ykcVar, (byte) 19));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void B(int i, qv8 qv8Var, qv8 qv8Var2) {
        wkc wkcVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                m07 m07Var = (m07) obj;
                if (i == 1) {
                    long j = m07Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        m07Var.c(j, qv8Var.f);
                    }
                    if (((vc4) this.b).g()) {
                        j2 = qv8Var2.f;
                    }
                    m07Var.c = j2;
                    cm.r(m07Var.e);
                    return;
                }
                return;
            default:
                w97 a = a();
                if (a != null) {
                    a.t();
                    if (((cw8) ((WeakReference) obj).get()) != null) {
                        yv8 yv8Var = a.s;
                        dc4 dc4Var = yv8Var.a;
                        int i2 = yv8Var.b;
                        ira iraVar = yv8Var.c;
                        bv8 bv8Var = yv8Var.g;
                        int i3 = yv8Var.h;
                        boolean z2 = yv8Var.i;
                        uac uacVar = yv8Var.j;
                        int i4 = yv8Var.k;
                        b1d b1dVar = yv8Var.l;
                        o57 o57Var = yv8Var.m;
                        float f = yv8Var.n;
                        float f2 = yv8Var.o;
                        int i5 = yv8Var.p;
                        e10 e10Var = yv8Var.q;
                        l83 l83Var = yv8Var.r;
                        gk3 gk3Var = yv8Var.s;
                        int i6 = yv8Var.t;
                        boolean z3 = yv8Var.u;
                        boolean z4 = yv8Var.v;
                        int i7 = yv8Var.w;
                        boolean z5 = yv8Var.x;
                        boolean z6 = yv8Var.y;
                        int i8 = yv8Var.z;
                        int i9 = yv8Var.A;
                        o57 o57Var2 = yv8Var.B;
                        long j3 = yv8Var.C;
                        long j4 = yv8Var.D;
                        long j5 = yv8Var.E;
                        ykc ykcVar = yv8Var.F;
                        wkc wkcVar2 = yv8Var.G;
                        try {
                            if (!uacVar.p()) {
                                wkcVar = wkcVar2;
                                if (iraVar.a.b >= uacVar.o()) {
                                    z = false;
                                    nif.q(z);
                                    a.s = new yv8(dc4Var, i2, iraVar, qv8Var, qv8Var2, i, bv8Var, i3, z2, b1dVar, uacVar, i4, o57Var, f, f2, e10Var, i5, l83Var, gk3Var, i6, z3, z4, i7, i8, i9, z5, z6, o57Var2, j3, j4, j5, ykcVar, wkcVar);
                                    a.c.a(true, true);
                                    na7 na7Var = (na7) a.h.l.e;
                                    w97 w97Var = na7Var.j;
                                    w97Var.t();
                                    na7Var.q0(w97Var.t);
                                    return;
                                }
                            } else {
                                wkcVar = wkcVar2;
                            }
                            na7 na7Var2 = (na7) a.h.l.e;
                            w97 w97Var2 = na7Var2.j;
                            w97Var2.t();
                            na7Var2.q0(w97Var2.t);
                            return;
                        } catch (RemoteException e) {
                            v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        nif.q(z);
                        a.s = new yv8(dc4Var, i2, iraVar, qv8Var, qv8Var2, i, bv8Var, i3, z2, b1dVar, uacVar, i4, o57Var, f, f2, e10Var, i5, l83Var, gk3Var, i6, z3, z4, i7, i8, i9, z5, z6, o57Var2, j3, j4, j5, ykcVar, wkcVar);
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
    public final void C(o57 o57Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                w97 a = a();
                if (a != null) {
                    a.t();
                    if (((cw8) ((WeakReference) this.c).get()) != null) {
                        yv8 yv8Var = a.s;
                        dc4 dc4Var = yv8Var.a;
                        int i = yv8Var.b;
                        ira iraVar = yv8Var.c;
                        qv8 qv8Var = yv8Var.d;
                        qv8 qv8Var2 = yv8Var.e;
                        int i2 = yv8Var.f;
                        bv8 bv8Var = yv8Var.g;
                        int i3 = yv8Var.h;
                        boolean z2 = yv8Var.i;
                        uac uacVar = yv8Var.j;
                        int i4 = yv8Var.k;
                        b1d b1dVar = yv8Var.l;
                        o57 o57Var2 = yv8Var.m;
                        float f = yv8Var.n;
                        float f2 = yv8Var.o;
                        int i5 = yv8Var.p;
                        e10 e10Var = yv8Var.q;
                        l83 l83Var = yv8Var.r;
                        gk3 gk3Var = yv8Var.s;
                        int i6 = yv8Var.t;
                        boolean z3 = yv8Var.u;
                        boolean z4 = yv8Var.v;
                        int i7 = yv8Var.w;
                        boolean z5 = yv8Var.x;
                        boolean z6 = yv8Var.y;
                        int i8 = yv8Var.z;
                        int i9 = yv8Var.A;
                        long j = yv8Var.C;
                        long j2 = yv8Var.D;
                        long j3 = yv8Var.E;
                        ykc ykcVar = yv8Var.F;
                        wkc wkcVar = yv8Var.G;
                        if (!uacVar.p() && iraVar.a.b >= uacVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        nif.q(z);
                        a.s = new yv8(dc4Var, i, iraVar, qv8Var, qv8Var2, i2, bv8Var, i3, z2, b1dVar, uacVar, i4, o57Var2, f, f2, e10Var, i5, l83Var, gk3Var, i6, z3, z4, i7, i8, i9, z5, z6, o57Var, j, j2, j3, ykcVar, wkcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.v();
                            return;
                        } catch (RemoteException e) {
                            v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void D(o57 o57Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                w97 a = a();
                if (a != null) {
                    a.t();
                    yv8 yv8Var = a.s;
                    dc4 dc4Var = yv8Var.a;
                    int i = yv8Var.b;
                    ira iraVar = yv8Var.c;
                    qv8 qv8Var = yv8Var.d;
                    qv8 qv8Var2 = yv8Var.e;
                    int i2 = yv8Var.f;
                    bv8 bv8Var = yv8Var.g;
                    int i3 = yv8Var.h;
                    boolean z2 = yv8Var.i;
                    uac uacVar = yv8Var.j;
                    int i4 = yv8Var.k;
                    b1d b1dVar = yv8Var.l;
                    float f = yv8Var.n;
                    float f2 = yv8Var.o;
                    int i5 = yv8Var.p;
                    e10 e10Var = yv8Var.q;
                    l83 l83Var = yv8Var.r;
                    gk3 gk3Var = yv8Var.s;
                    int i6 = yv8Var.t;
                    boolean z3 = yv8Var.u;
                    boolean z4 = yv8Var.v;
                    int i7 = yv8Var.w;
                    boolean z5 = yv8Var.x;
                    boolean z6 = yv8Var.y;
                    int i8 = yv8Var.z;
                    int i9 = yv8Var.A;
                    o57 o57Var2 = yv8Var.B;
                    long j = yv8Var.C;
                    long j2 = yv8Var.D;
                    long j3 = yv8Var.E;
                    ykc ykcVar = yv8Var.F;
                    wkc wkcVar = yv8Var.G;
                    if (!uacVar.p() && iraVar.a.b >= uacVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    nif.q(z);
                    a.s = new yv8(dc4Var, i, iraVar, qv8Var, qv8Var2, i2, bv8Var, i3, z2, b1dVar, uacVar, i4, o57Var, f, f2, e10Var, i5, l83Var, gk3Var, i6, z3, z4, i7, i8, i9, z5, z6, o57Var2, j, j2, j3, ykcVar, wkcVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.q(o57Var);
                        return;
                    } catch (RemoteException e) {
                        v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void E(uac uacVar, int i) {
        boolean z;
        byte b;
        qv8 qv8Var;
        ykc ykcVar;
        boolean z2;
        byte b2 = this.a;
        Object obj = this.c;
        switch (b2) {
            case 0:
                my myVar = (my) this.b;
                ma0 ma0Var = (ma0) obj;
                try {
                    tac tacVar = new tac();
                    uacVar.n(0, tacVar);
                    if (!tacVar.j) {
                        if (ma0Var.a == 1) {
                            long j = tacVar.l;
                            ma0Var.b = j;
                            if (j > 0 && j != -9223372036854775807L) {
                                b = 2;
                            } else {
                                b = 3;
                            }
                            ma0Var.a = b;
                            myVar.f(j);
                        } else {
                            long j2 = ma0Var.b;
                            if (j2 != -9223372036854775807L) {
                                if (Math.abs(j2 - tacVar.l) <= 20000) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                nif.r(z, "Unexpected duration change: old=%s, new=%s", ma0Var.b, tacVar.l);
                            }
                        }
                    }
                    return;
                } catch (RuntimeException e) {
                    myVar.a(td4.a(1000, e));
                    return;
                }
            case 1:
                return;
            default:
                w97 a = a();
                if (a != null) {
                    a.t();
                    cw8 cw8Var = (cw8) ((WeakReference) obj).get();
                    if (cw8Var != null) {
                        ira R0 = cw8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            yv8 yv8Var = a.s;
                            dc4 dc4Var = yv8Var.a;
                            int i2 = yv8Var.b;
                            ira iraVar = yv8Var.c;
                            int i3 = yv8Var.f;
                            bv8 bv8Var = yv8Var.g;
                            int i4 = yv8Var.h;
                            boolean z3 = yv8Var.i;
                            uac uacVar2 = yv8Var.j;
                            int i5 = yv8Var.k;
                            b1d b1dVar = yv8Var.l;
                            o57 o57Var = yv8Var.m;
                            float f = yv8Var.n;
                            float f2 = yv8Var.o;
                            int i6 = yv8Var.p;
                            e10 e10Var = yv8Var.q;
                            l83 l83Var = yv8Var.r;
                            gk3 gk3Var = yv8Var.s;
                            int i7 = yv8Var.t;
                            boolean z4 = yv8Var.u;
                            boolean z5 = yv8Var.v;
                            int i8 = yv8Var.w;
                            boolean z6 = yv8Var.x;
                            boolean z7 = yv8Var.y;
                            int i9 = yv8Var.z;
                            int i10 = yv8Var.A;
                            o57 o57Var2 = yv8Var.B;
                            long j3 = yv8Var.C;
                            long j4 = yv8Var.D;
                            long j5 = yv8Var.E;
                            ykc ykcVar2 = yv8Var.F;
                            wkc wkcVar = yv8Var.G;
                            qv8 qv8Var2 = yv8Var.e;
                            qv8 qv8Var3 = R0.a;
                            if (!uacVar2.p()) {
                                qv8Var = qv8Var2;
                                ykcVar = ykcVar2;
                                if (iraVar.a.b >= uacVar2.o()) {
                                    z2 = false;
                                    nif.q(z2);
                                    a.s = new yv8(dc4Var, i2, iraVar, qv8Var, qv8Var3, i3, bv8Var, i4, z3, b1dVar, uacVar2, i5, o57Var, f, f2, e10Var, i6, l83Var, gk3Var, i7, z4, z5, i8, i9, i10, z6, z7, o57Var2, j3, j4, j5, ykcVar, wkcVar);
                                }
                            } else {
                                qv8Var = qv8Var2;
                                ykcVar = ykcVar2;
                            }
                            z2 = true;
                            nif.q(z2);
                            a.s = new yv8(dc4Var, i2, iraVar, qv8Var, qv8Var3, i3, bv8Var, i4, z3, b1dVar, uacVar2, i5, o57Var, f, f2, e10Var, i6, l83Var, gk3Var, i7, z4, z5, i8, i9, i10, z6, z7, o57Var2, j3, j4, j5, ykcVar, wkcVar);
                        }
                        a.s = a.s.c(uacVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.t(uacVar);
                            return;
                        } catch (RemoteException e2) {
                            v0e.e("MediaSessionImpl", "Exception in using media1 API", e2);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void F(dc4 dc4Var) {
        byte b = this.a;
    }

    @Override
    public final void G(dc4 dc4Var) {
        String str;
        wkc wkcVar;
        boolean z;
        switch (this.a) {
            case 0:
                Throwable cause = dc4Var.getCause();
                if ((cause instanceof gd4) && ((gd4) cause).a == 1) {
                    v0e.e("ExoPlayerAssetLoader", "Releasing the player timed out.", dc4Var);
                    return;
                }
                gp9 gp9Var = td4.b;
                int i = dc4Var.a;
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
                Object obj = gp9Var.get(str);
                if (obj != null) {
                    num = obj;
                }
                ((my) this.b).a(td4.a(num.intValue(), dc4Var));
                return;
            case 1:
                return;
            default:
                w97 a = a();
                if (a != null) {
                    a.t();
                    if (((cw8) ((WeakReference) this.c).get()) != null) {
                        yv8 yv8Var = a.s;
                        int i2 = yv8Var.b;
                        ira iraVar = yv8Var.c;
                        qv8 qv8Var = yv8Var.d;
                        qv8 qv8Var2 = yv8Var.e;
                        int i3 = yv8Var.f;
                        bv8 bv8Var = yv8Var.g;
                        int i4 = yv8Var.h;
                        boolean z2 = yv8Var.i;
                        uac uacVar = yv8Var.j;
                        int i5 = yv8Var.k;
                        b1d b1dVar = yv8Var.l;
                        o57 o57Var = yv8Var.m;
                        float f = yv8Var.n;
                        float f2 = yv8Var.o;
                        int i6 = yv8Var.p;
                        e10 e10Var = yv8Var.q;
                        l83 l83Var = yv8Var.r;
                        gk3 gk3Var = yv8Var.s;
                        int i7 = yv8Var.t;
                        boolean z3 = yv8Var.u;
                        boolean z4 = yv8Var.v;
                        int i8 = yv8Var.w;
                        boolean z5 = yv8Var.x;
                        boolean z6 = yv8Var.y;
                        int i9 = yv8Var.z;
                        int i10 = yv8Var.A;
                        o57 o57Var2 = yv8Var.B;
                        long j = yv8Var.C;
                        long j2 = yv8Var.D;
                        long j3 = yv8Var.E;
                        ykc ykcVar = yv8Var.F;
                        wkc wkcVar2 = yv8Var.G;
                        try {
                            if (!uacVar.p()) {
                                wkcVar = wkcVar2;
                                if (iraVar.a.b >= uacVar.o()) {
                                    z = false;
                                    nif.q(z);
                                    a.s = new yv8(dc4Var, i2, iraVar, qv8Var, qv8Var2, i3, bv8Var, i4, z2, b1dVar, uacVar, i5, o57Var, f, f2, e10Var, i6, l83Var, gk3Var, i7, z3, z4, i8, i9, i10, z5, z6, o57Var2, j, j2, j3, ykcVar, wkcVar);
                                    a.c.a(true, true);
                                    na7 na7Var = (na7) a.h.l.e;
                                    w97 w97Var = na7Var.j;
                                    w97Var.t();
                                    na7Var.q0(w97Var.t);
                                    return;
                                }
                            } else {
                                wkcVar = wkcVar2;
                            }
                            na7 na7Var2 = (na7) a.h.l.e;
                            w97 w97Var2 = na7Var2.j;
                            w97Var2.t();
                            na7Var2.q0(w97Var2.t);
                            return;
                        } catch (RemoteException e) {
                            v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        nif.q(z);
                        a.s = new yv8(dc4Var, i2, iraVar, qv8Var, qv8Var2, i3, bv8Var, i4, z2, b1dVar, uacVar, i5, o57Var, f, f2, e10Var, i6, l83Var, gk3Var, i7, z3, z4, i8, i9, i10, z5, z6, o57Var2, j, j2, j3, ykcVar, wkcVar);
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
    public final void H(hp9 hp9Var) {
        byte b = this.a;
    }

    @Override
    public final void I(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void K(bv8 bv8Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                w97 a = a();
                if (a != null) {
                    a.t();
                    if (((cw8) ((WeakReference) this.c).get()) != null) {
                        yv8 yv8Var = a.s;
                        dc4 dc4Var = yv8Var.a;
                        int i = yv8Var.b;
                        ira iraVar = yv8Var.c;
                        qv8 qv8Var = yv8Var.d;
                        qv8 qv8Var2 = yv8Var.e;
                        int i2 = yv8Var.f;
                        int i3 = yv8Var.h;
                        boolean z2 = yv8Var.i;
                        uac uacVar = yv8Var.j;
                        int i4 = yv8Var.k;
                        b1d b1dVar = yv8Var.l;
                        o57 o57Var = yv8Var.m;
                        float f = yv8Var.n;
                        float f2 = yv8Var.o;
                        int i5 = yv8Var.p;
                        e10 e10Var = yv8Var.q;
                        l83 l83Var = yv8Var.r;
                        gk3 gk3Var = yv8Var.s;
                        int i6 = yv8Var.t;
                        boolean z3 = yv8Var.u;
                        boolean z4 = yv8Var.v;
                        int i7 = yv8Var.w;
                        boolean z5 = yv8Var.x;
                        boolean z6 = yv8Var.y;
                        int i8 = yv8Var.z;
                        int i9 = yv8Var.A;
                        o57 o57Var2 = yv8Var.B;
                        long j = yv8Var.C;
                        long j2 = yv8Var.D;
                        long j3 = yv8Var.E;
                        ykc ykcVar = yv8Var.F;
                        wkc wkcVar = yv8Var.G;
                        if (!uacVar.p() && iraVar.a.b >= uacVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        nif.q(z);
                        a.s = new yv8(dc4Var, i, iraVar, qv8Var, qv8Var2, i2, bv8Var, i3, z2, b1dVar, uacVar, i4, o57Var, f, f2, e10Var, i5, l83Var, gk3Var, i6, z3, z4, i7, i8, i9, z5, z6, o57Var2, j, j2, j3, ykcVar, wkcVar);
                        a.c.a(true, true);
                        try {
                            na7 na7Var = (na7) a.h.l.e;
                            w97 w97Var = na7Var.j;
                            w97Var.t();
                            na7Var.q0(w97Var.t);
                            return;
                        } catch (RemoteException e) {
                            v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(nv8 nv8Var) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                w97 a = a();
                if (a != null) {
                    a.t();
                    if (((cw8) ((WeakReference) this.c).get()) != null) {
                        a.f(nv8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void M(es7 es7Var) {
        byte b = this.a;
    }

    @Override
    public final void N(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                w97 a = a();
                if (a != null) {
                    a.t();
                    if (((cw8) ((WeakReference) this.c).get()) != null) {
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
                vc4 vc4Var = (vc4) this.b;
                m07 m07Var = (m07) obj;
                nd6 nd6Var = m07Var.e;
                if (z) {
                    m07Var.c = vc4Var.k();
                } else {
                    long k = vc4Var.k();
                    long j = m07Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        m07Var.c(j, k);
                    }
                    m07Var.c = -9223372036854775807L;
                }
                cm.r(nd6Var);
                if (!z) {
                    cm.g3(nd6Var, 60000L);
                    return;
                }
                return;
            default:
                w97 a = a();
                if (a != null) {
                    a.t();
                    if (((cw8) ((WeakReference) obj).get()) != null) {
                        yv8 yv8Var = a.s;
                        dc4 dc4Var = yv8Var.a;
                        int i = yv8Var.b;
                        ira iraVar = yv8Var.c;
                        qv8 qv8Var = yv8Var.d;
                        qv8 qv8Var2 = yv8Var.e;
                        int i2 = yv8Var.f;
                        bv8 bv8Var = yv8Var.g;
                        int i3 = yv8Var.h;
                        boolean z3 = yv8Var.i;
                        uac uacVar = yv8Var.j;
                        int i4 = yv8Var.k;
                        b1d b1dVar = yv8Var.l;
                        o57 o57Var = yv8Var.m;
                        float f = yv8Var.n;
                        float f2 = yv8Var.o;
                        int i5 = yv8Var.p;
                        e10 e10Var = yv8Var.q;
                        l83 l83Var = yv8Var.r;
                        gk3 gk3Var = yv8Var.s;
                        int i6 = yv8Var.t;
                        boolean z4 = yv8Var.u;
                        boolean z5 = yv8Var.v;
                        int i7 = yv8Var.w;
                        boolean z6 = yv8Var.y;
                        int i8 = yv8Var.z;
                        int i9 = yv8Var.A;
                        o57 o57Var2 = yv8Var.B;
                        long j2 = yv8Var.C;
                        long j3 = yv8Var.D;
                        long j4 = yv8Var.E;
                        ykc ykcVar = yv8Var.F;
                        wkc wkcVar = yv8Var.G;
                        if (!uacVar.p() && iraVar.a.b >= uacVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        nif.q(z2);
                        a.s = new yv8(dc4Var, i, iraVar, qv8Var, qv8Var2, i2, bv8Var, i3, z3, b1dVar, uacVar, i4, o57Var, f, f2, e10Var, i5, l83Var, gk3Var, i6, z4, z5, i7, i8, i9, z, z6, o57Var2, j2, j3, j4, ykcVar, wkcVar);
                        a.c.a(true, true);
                        try {
                            na7 na7Var = (na7) a.h.l.e;
                            w97 w97Var = na7Var.j;
                            w97Var.t();
                            na7Var.q0(w97Var.t);
                        } catch (RemoteException e) {
                            v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final w97 a() {
        return (w97) ((WeakReference) this.b).get();
    }

    @Override
    public final void b(b1d b1dVar) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                w97 a = a();
                if (a != null) {
                    a.t();
                    yv8 yv8Var = a.s;
                    dc4 dc4Var = yv8Var.a;
                    int i = yv8Var.b;
                    ira iraVar = yv8Var.c;
                    qv8 qv8Var = yv8Var.d;
                    qv8 qv8Var2 = yv8Var.e;
                    int i2 = yv8Var.f;
                    bv8 bv8Var = yv8Var.g;
                    int i3 = yv8Var.h;
                    boolean z2 = yv8Var.i;
                    uac uacVar = yv8Var.j;
                    int i4 = yv8Var.k;
                    o57 o57Var = yv8Var.m;
                    float f = yv8Var.n;
                    float f2 = yv8Var.o;
                    int i5 = yv8Var.p;
                    e10 e10Var = yv8Var.q;
                    l83 l83Var = yv8Var.r;
                    gk3 gk3Var = yv8Var.s;
                    int i6 = yv8Var.t;
                    boolean z3 = yv8Var.u;
                    boolean z4 = yv8Var.v;
                    int i7 = yv8Var.w;
                    boolean z5 = yv8Var.x;
                    boolean z6 = yv8Var.y;
                    int i8 = yv8Var.z;
                    int i9 = yv8Var.A;
                    o57 o57Var2 = yv8Var.B;
                    long j = yv8Var.C;
                    long j2 = yv8Var.D;
                    long j3 = yv8Var.E;
                    ykc ykcVar = yv8Var.F;
                    wkc wkcVar = yv8Var.G;
                    if (!uacVar.p() && iraVar.a.b >= uacVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    nif.q(z);
                    a.s = new yv8(dc4Var, i, iraVar, qv8Var, qv8Var2, i2, bv8Var, i3, z2, b1dVar, uacVar, i4, o57Var, f, f2, e10Var, i5, l83Var, gk3Var, i6, z3, z4, i7, i8, i9, z5, z6, o57Var2, j, j2, j3, ykcVar, wkcVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                w97 a = a();
                if (a != null) {
                    a.t();
                    if (((cw8) ((WeakReference) this.c).get()) != null) {
                        yv8 yv8Var = a.s;
                        a.s = yv8Var.b(yv8Var.w, i, yv8Var.v);
                        a.c.a(true, true);
                        try {
                            na7 na7Var = (na7) a.h.l.e;
                            w97 w97Var = na7Var.j;
                            w97Var.t();
                            na7Var.q0(w97Var.t);
                            return;
                        } catch (RemoteException e) {
                            v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void d(ov8 ov8Var) {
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
                w97 a = a();
                if (a != null) {
                    a.t();
                    if (((cw8) ((WeakReference) this.c).get()) != null) {
                        yv8 yv8Var = a.s;
                        dc4 dc4Var = yv8Var.a;
                        int i2 = yv8Var.b;
                        ira iraVar = yv8Var.c;
                        qv8 qv8Var = yv8Var.d;
                        qv8 qv8Var2 = yv8Var.e;
                        int i3 = yv8Var.f;
                        bv8 bv8Var = yv8Var.g;
                        boolean z2 = yv8Var.i;
                        uac uacVar = yv8Var.j;
                        int i4 = yv8Var.k;
                        b1d b1dVar = yv8Var.l;
                        o57 o57Var = yv8Var.m;
                        float f = yv8Var.n;
                        float f2 = yv8Var.o;
                        int i5 = yv8Var.p;
                        e10 e10Var = yv8Var.q;
                        l83 l83Var = yv8Var.r;
                        gk3 gk3Var = yv8Var.s;
                        int i6 = yv8Var.t;
                        boolean z3 = yv8Var.u;
                        boolean z4 = yv8Var.v;
                        int i7 = yv8Var.w;
                        boolean z5 = yv8Var.x;
                        boolean z6 = yv8Var.y;
                        int i8 = yv8Var.z;
                        int i9 = yv8Var.A;
                        o57 o57Var2 = yv8Var.B;
                        long j = yv8Var.C;
                        long j2 = yv8Var.D;
                        long j3 = yv8Var.E;
                        ykc ykcVar = yv8Var.F;
                        wkc wkcVar = yv8Var.G;
                        if (!uacVar.p() && iraVar.a.b >= uacVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        nif.q(z);
                        a.s = new yv8(dc4Var, i2, iraVar, qv8Var, qv8Var2, i3, bv8Var, i, z2, b1dVar, uacVar, i4, o57Var, f, f2, e10Var, i5, l83Var, gk3Var, i6, z3, z4, i7, i8, i9, z5, z6, o57Var2, j, j2, j3, ykcVar, wkcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.r(i);
                            return;
                        } catch (RemoteException e) {
                            v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                w97 a = a();
                if (a != null) {
                    a.t();
                    if (((cw8) ((WeakReference) this.c).get()) != null) {
                        yv8 yv8Var = a.s;
                        dc4 dc4Var = yv8Var.a;
                        int i2 = yv8Var.b;
                        ira iraVar = yv8Var.c;
                        qv8 qv8Var = yv8Var.d;
                        qv8 qv8Var2 = yv8Var.e;
                        int i3 = yv8Var.f;
                        bv8 bv8Var = yv8Var.g;
                        int i4 = yv8Var.h;
                        boolean z2 = yv8Var.i;
                        uac uacVar = yv8Var.j;
                        int i5 = yv8Var.k;
                        b1d b1dVar = yv8Var.l;
                        o57 o57Var = yv8Var.m;
                        float f = yv8Var.n;
                        float f2 = yv8Var.o;
                        e10 e10Var = yv8Var.q;
                        l83 l83Var = yv8Var.r;
                        gk3 gk3Var = yv8Var.s;
                        int i6 = yv8Var.t;
                        boolean z3 = yv8Var.u;
                        boolean z4 = yv8Var.v;
                        int i7 = yv8Var.w;
                        boolean z5 = yv8Var.x;
                        boolean z6 = yv8Var.y;
                        int i8 = yv8Var.z;
                        int i9 = yv8Var.A;
                        o57 o57Var2 = yv8Var.B;
                        long j = yv8Var.C;
                        long j2 = yv8Var.D;
                        long j3 = yv8Var.E;
                        ykc ykcVar = yv8Var.F;
                        wkc wkcVar = yv8Var.G;
                        if (!uacVar.p() && iraVar.a.b >= uacVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        nif.q(z);
                        a.s = new yv8(dc4Var, i2, iraVar, qv8Var, qv8Var2, i3, bv8Var, i4, z2, b1dVar, uacVar, i5, o57Var, f, f2, e10Var, i, l83Var, gk3Var, i6, z3, z4, i7, i8, i9, z5, z6, o57Var2, j, j2, j3, ykcVar, wkcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
    public final void l(e10 e10Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                w97 a = a();
                if (a != null) {
                    a.t();
                    if (((cw8) ((WeakReference) this.c).get()) != null) {
                        yv8 yv8Var = a.s;
                        dc4 dc4Var = yv8Var.a;
                        int i = yv8Var.b;
                        ira iraVar = yv8Var.c;
                        qv8 qv8Var = yv8Var.d;
                        qv8 qv8Var2 = yv8Var.e;
                        int i2 = yv8Var.f;
                        bv8 bv8Var = yv8Var.g;
                        int i3 = yv8Var.h;
                        boolean z2 = yv8Var.i;
                        uac uacVar = yv8Var.j;
                        int i4 = yv8Var.k;
                        b1d b1dVar = yv8Var.l;
                        o57 o57Var = yv8Var.m;
                        float f = yv8Var.n;
                        float f2 = yv8Var.o;
                        int i5 = yv8Var.p;
                        l83 l83Var = yv8Var.r;
                        gk3 gk3Var = yv8Var.s;
                        int i6 = yv8Var.t;
                        boolean z3 = yv8Var.u;
                        boolean z4 = yv8Var.v;
                        int i7 = yv8Var.w;
                        boolean z5 = yv8Var.x;
                        boolean z6 = yv8Var.y;
                        int i8 = yv8Var.z;
                        int i9 = yv8Var.A;
                        o57 o57Var2 = yv8Var.B;
                        long j = yv8Var.C;
                        long j2 = yv8Var.D;
                        long j3 = yv8Var.E;
                        ykc ykcVar = yv8Var.F;
                        wkc wkcVar = yv8Var.G;
                        if (!uacVar.p() && iraVar.a.b >= uacVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        nif.q(z);
                        a.s = new yv8(dc4Var, i, iraVar, qv8Var, qv8Var2, i2, bv8Var, i3, z2, b1dVar, uacVar, i4, o57Var, f, f2, e10Var, i5, l83Var, gk3Var, i6, z3, z4, i7, i8, i9, z5, z6, o57Var2, j, j2, j3, ykcVar, wkcVar);
                        a.c.a(true, true);
                        try {
                            na7 na7Var = (na7) a.h.l.e;
                            w97 w97Var = na7Var.j;
                            w97Var.t();
                            w97Var.t.H().getClass();
                            ((e97) na7Var.p.a).a.setPlaybackToLocal(e10Var.b());
                            return;
                        } catch (RemoteException e) {
                            v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void n(wkc wkcVar) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                w97 a = a();
                if (a != null) {
                    a.t();
                    if (((cw8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(wkcVar);
                        a.c.a(true, true);
                        a.d(new nn6(wkcVar, (byte) 21));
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
                w97 a = a();
                if (a != null) {
                    a.t();
                    p97 p97Var = a.g.b;
                    uz5 P = p97Var.P();
                    for (int i = 0; i < P.size(); i++) {
                        v87 v87Var = (v87) P.get(i);
                        p97Var.H0();
                        qw2 qw2Var = (qw2) ((rt) p97Var.c).get(v87Var);
                        a.c(v87Var, new nn6((byte) 20));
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
                w97 a = a();
                if (a != null) {
                    a.t();
                    if (((cw8) ((WeakReference) this.c).get()) != null) {
                        yv8 yv8Var = a.s;
                        dc4 dc4Var = yv8Var.a;
                        int i = yv8Var.b;
                        ira iraVar = yv8Var.c;
                        qv8 qv8Var = yv8Var.d;
                        qv8 qv8Var2 = yv8Var.e;
                        int i2 = yv8Var.f;
                        bv8 bv8Var = yv8Var.g;
                        int i3 = yv8Var.h;
                        boolean z3 = yv8Var.i;
                        uac uacVar = yv8Var.j;
                        int i4 = yv8Var.k;
                        b1d b1dVar = yv8Var.l;
                        o57 o57Var = yv8Var.m;
                        float f = yv8Var.n;
                        float f2 = yv8Var.o;
                        int i5 = yv8Var.p;
                        e10 e10Var = yv8Var.q;
                        l83 l83Var = yv8Var.r;
                        gk3 gk3Var = yv8Var.s;
                        int i6 = yv8Var.t;
                        boolean z4 = yv8Var.u;
                        boolean z5 = yv8Var.v;
                        int i7 = yv8Var.w;
                        boolean z6 = yv8Var.x;
                        int i8 = yv8Var.z;
                        int i9 = yv8Var.A;
                        o57 o57Var2 = yv8Var.B;
                        long j = yv8Var.C;
                        long j2 = yv8Var.D;
                        long j3 = yv8Var.E;
                        ykc ykcVar = yv8Var.F;
                        wkc wkcVar = yv8Var.G;
                        if (!uacVar.p() && iraVar.a.b >= uacVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        nif.q(z2);
                        a.s = new yv8(dc4Var, i, iraVar, qv8Var, qv8Var2, i2, bv8Var, i3, z3, b1dVar, uacVar, i4, o57Var, f, f2, e10Var, i5, l83Var, gk3Var, i6, z4, z5, i7, i8, i9, z6, z, o57Var2, j, j2, j3, ykcVar, wkcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                w97 a = a();
                if (a != null) {
                    a.t();
                    if (((cw8) ((WeakReference) this.c).get()) != null) {
                        yv8 yv8Var = a.s;
                        a.s = yv8Var.b(i, yv8Var.z, z);
                        a.c.a(true, true);
                        try {
                            na7 na7Var = (na7) a.h.l.e;
                            w97 w97Var = na7Var.j;
                            w97Var.t();
                            na7Var.q0(w97Var.t);
                            return;
                        } catch (RemoteException e) {
                            v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                w97 a = a();
                if (a != null) {
                    a.t();
                    yv8 yv8Var = a.s;
                    dc4 dc4Var = yv8Var.a;
                    int i = yv8Var.b;
                    ira iraVar = yv8Var.c;
                    qv8 qv8Var = yv8Var.d;
                    qv8 qv8Var2 = yv8Var.e;
                    int i2 = yv8Var.f;
                    bv8 bv8Var = yv8Var.g;
                    int i3 = yv8Var.h;
                    boolean z2 = yv8Var.i;
                    uac uacVar = yv8Var.j;
                    int i4 = yv8Var.k;
                    b1d b1dVar = yv8Var.l;
                    o57 o57Var = yv8Var.m;
                    float f2 = yv8Var.n;
                    int i5 = yv8Var.p;
                    e10 e10Var = yv8Var.q;
                    l83 l83Var = yv8Var.r;
                    gk3 gk3Var = yv8Var.s;
                    int i6 = yv8Var.t;
                    boolean z3 = yv8Var.u;
                    boolean z4 = yv8Var.v;
                    int i7 = yv8Var.w;
                    boolean z5 = yv8Var.x;
                    boolean z6 = yv8Var.y;
                    int i8 = yv8Var.z;
                    int i9 = yv8Var.A;
                    o57 o57Var2 = yv8Var.B;
                    long j = yv8Var.C;
                    long j2 = yv8Var.D;
                    long j3 = yv8Var.E;
                    ykc ykcVar = yv8Var.F;
                    wkc wkcVar = yv8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!uacVar.p() && iraVar.a.b >= uacVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    nif.q(z);
                    a.s = new yv8(dc4Var, i, iraVar, qv8Var, qv8Var2, i2, bv8Var, i3, z2, b1dVar, uacVar, i4, o57Var, f, f2, e10Var, i5, l83Var, gk3Var, i6, z3, z4, i7, i8, i9, z5, z6, o57Var2, j, j2, j3, ykcVar, wkcVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void s(int i, g57 g57Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                w97 a = a();
                if (a != null) {
                    a.t();
                    if (((cw8) ((WeakReference) this.c).get()) != null) {
                        yv8 yv8Var = a.s;
                        dc4 dc4Var = yv8Var.a;
                        ira iraVar = yv8Var.c;
                        qv8 qv8Var = yv8Var.d;
                        qv8 qv8Var2 = yv8Var.e;
                        int i2 = yv8Var.f;
                        bv8 bv8Var = yv8Var.g;
                        int i3 = yv8Var.h;
                        boolean z2 = yv8Var.i;
                        uac uacVar = yv8Var.j;
                        int i4 = yv8Var.k;
                        b1d b1dVar = yv8Var.l;
                        o57 o57Var = yv8Var.m;
                        float f = yv8Var.n;
                        float f2 = yv8Var.o;
                        int i5 = yv8Var.p;
                        e10 e10Var = yv8Var.q;
                        l83 l83Var = yv8Var.r;
                        gk3 gk3Var = yv8Var.s;
                        int i6 = yv8Var.t;
                        boolean z3 = yv8Var.u;
                        boolean z4 = yv8Var.v;
                        int i7 = yv8Var.w;
                        boolean z5 = yv8Var.x;
                        boolean z6 = yv8Var.y;
                        int i8 = yv8Var.z;
                        int i9 = yv8Var.A;
                        o57 o57Var2 = yv8Var.B;
                        long j = yv8Var.C;
                        long j2 = yv8Var.D;
                        long j3 = yv8Var.E;
                        ykc ykcVar = yv8Var.F;
                        wkc wkcVar = yv8Var.G;
                        if (!uacVar.p() && iraVar.a.b >= uacVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        nif.q(z);
                        a.s = new yv8(dc4Var, i, iraVar, qv8Var, qv8Var2, i2, bv8Var, i3, z2, b1dVar, uacVar, i4, o57Var, f, f2, e10Var, i5, l83Var, gk3Var, i6, z3, z4, i7, i8, i9, z5, z6, o57Var2, j, j2, j3, ykcVar, wkcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.o(g57Var);
                            return;
                        } catch (RemoteException e) {
                            v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                w97 a = a();
                if (a != null) {
                    a.t();
                    cw8 cw8Var = (cw8) ((WeakReference) this.c).get();
                    if (cw8Var != null) {
                        yv8 yv8Var = a.s;
                        dc4 U = cw8Var.U();
                        int i2 = yv8Var.b;
                        ira iraVar = yv8Var.c;
                        qv8 qv8Var = yv8Var.d;
                        qv8 qv8Var2 = yv8Var.e;
                        int i3 = yv8Var.f;
                        bv8 bv8Var = yv8Var.g;
                        int i4 = yv8Var.h;
                        boolean z2 = yv8Var.i;
                        uac uacVar = yv8Var.j;
                        int i5 = yv8Var.k;
                        b1d b1dVar = yv8Var.l;
                        o57 o57Var = yv8Var.m;
                        float f = yv8Var.n;
                        float f2 = yv8Var.o;
                        int i6 = yv8Var.p;
                        e10 e10Var = yv8Var.q;
                        l83 l83Var = yv8Var.r;
                        gk3 gk3Var = yv8Var.s;
                        int i7 = yv8Var.t;
                        boolean z3 = yv8Var.u;
                        boolean z4 = yv8Var.v;
                        int i8 = yv8Var.w;
                        boolean z5 = yv8Var.y;
                        int i9 = yv8Var.z;
                        o57 o57Var2 = yv8Var.B;
                        long j = yv8Var.C;
                        long j2 = yv8Var.D;
                        long j3 = yv8Var.E;
                        ykc ykcVar = yv8Var.F;
                        wkc wkcVar = yv8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i9 == 0) {
                            z6 = true;
                        }
                        if (!uacVar.p() && iraVar.a.b >= uacVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        nif.q(z);
                        a.s = new yv8(U, i2, iraVar, qv8Var, qv8Var2, i3, bv8Var, i4, z2, b1dVar, uacVar, i5, o57Var, f, f2, e10Var, i6, l83Var, gk3Var, i7, z3, z4, i8, i9, i, z6, z5, o57Var2, j, j2, j3, ykcVar, wkcVar);
                        a.c.a(true, true);
                        try {
                            u80 u80Var = a.h.l;
                            cw8Var.U();
                            na7 na7Var = (na7) u80Var.e;
                            w97 w97Var = na7Var.j;
                            w97Var.t();
                            na7Var.q0(w97Var.t);
                            return;
                        } catch (RemoteException e) {
                            v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                w97 a = a();
                if (a != null) {
                    a.t();
                    if (((cw8) ((WeakReference) this.c).get()) != null) {
                        yv8 yv8Var = a.s;
                        dc4 dc4Var = yv8Var.a;
                        int i = yv8Var.b;
                        ira iraVar = yv8Var.c;
                        qv8 qv8Var = yv8Var.d;
                        qv8 qv8Var2 = yv8Var.e;
                        int i2 = yv8Var.f;
                        bv8 bv8Var = yv8Var.g;
                        int i3 = yv8Var.h;
                        uac uacVar = yv8Var.j;
                        int i4 = yv8Var.k;
                        b1d b1dVar = yv8Var.l;
                        o57 o57Var = yv8Var.m;
                        float f = yv8Var.n;
                        float f2 = yv8Var.o;
                        int i5 = yv8Var.p;
                        e10 e10Var = yv8Var.q;
                        l83 l83Var = yv8Var.r;
                        gk3 gk3Var = yv8Var.s;
                        int i6 = yv8Var.t;
                        boolean z3 = yv8Var.u;
                        boolean z4 = yv8Var.v;
                        int i7 = yv8Var.w;
                        boolean z5 = yv8Var.x;
                        boolean z6 = yv8Var.y;
                        int i8 = yv8Var.z;
                        int i9 = yv8Var.A;
                        o57 o57Var2 = yv8Var.B;
                        long j = yv8Var.C;
                        long j2 = yv8Var.D;
                        long j3 = yv8Var.E;
                        ykc ykcVar = yv8Var.F;
                        wkc wkcVar = yv8Var.G;
                        if (!uacVar.p() && iraVar.a.b >= uacVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        nif.q(z2);
                        a.s = new yv8(dc4Var, i, iraVar, qv8Var, qv8Var2, i2, bv8Var, i3, z, b1dVar, uacVar, i4, o57Var, f, f2, e10Var, i5, l83Var, gk3Var, i6, z3, z4, i7, i8, i9, z5, z6, o57Var2, j, j2, j3, ykcVar, wkcVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.s(z);
                            return;
                        } catch (RemoteException e) {
                            v0e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(l83 l83Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                w97 a = a();
                if (a != null) {
                    a.t();
                    if (((cw8) ((WeakReference) this.c).get()) != null) {
                        yv8 yv8Var = a.s;
                        dc4 dc4Var = yv8Var.a;
                        int i = yv8Var.b;
                        ira iraVar = yv8Var.c;
                        qv8 qv8Var = yv8Var.d;
                        qv8 qv8Var2 = yv8Var.e;
                        int i2 = yv8Var.f;
                        bv8 bv8Var = yv8Var.g;
                        int i3 = yv8Var.h;
                        boolean z2 = yv8Var.i;
                        uac uacVar = yv8Var.j;
                        int i4 = yv8Var.k;
                        b1d b1dVar = yv8Var.l;
                        o57 o57Var = yv8Var.m;
                        float f = yv8Var.n;
                        float f2 = yv8Var.o;
                        int i5 = yv8Var.p;
                        e10 e10Var = yv8Var.q;
                        gk3 gk3Var = yv8Var.s;
                        int i6 = yv8Var.t;
                        boolean z3 = yv8Var.u;
                        boolean z4 = yv8Var.v;
                        int i7 = yv8Var.w;
                        boolean z5 = yv8Var.x;
                        boolean z6 = yv8Var.y;
                        int i8 = yv8Var.z;
                        int i9 = yv8Var.A;
                        o57 o57Var2 = yv8Var.B;
                        long j = yv8Var.C;
                        long j2 = yv8Var.D;
                        long j3 = yv8Var.E;
                        ykc ykcVar = yv8Var.F;
                        wkc wkcVar = yv8Var.G;
                        if (!uacVar.p() && iraVar.a.b >= uacVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        nif.q(z);
                        a.s = new yv8(dc4Var, i, iraVar, qv8Var, qv8Var2, i2, bv8Var, i3, z2, b1dVar, uacVar, i4, o57Var, f, f2, e10Var, i5, l83Var, gk3Var, i6, z3, z4, i7, i8, i9, z5, z6, o57Var2, j, j2, j3, ykcVar, wkcVar);
                        a.c.a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public hc4(Object obj, Object obj2, byte b) {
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

    private final void J(l83 l83Var) {
    }

    private final void J0(boolean z) {
    }

    private final void K0(boolean z) {
    }

    private final void O(hp9 hp9Var) {
    }

    private final void O0(wkc wkcVar) {
    }

    private final void P0(wkc wkcVar) {
    }

    private final void Q(hp9 hp9Var) {
    }

    private final void Q0(ykc ykcVar) {
    }

    private final void R(ov8 ov8Var) {
    }

    private final void R0(b1d b1dVar) {
    }

    private final void S(ov8 ov8Var) {
    }

    private final void S0(b1d b1dVar) {
    }

    private final void T(ov8 ov8Var) {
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

    private final void c0(o57 o57Var) {
    }

    private final void d0(o57 o57Var) {
    }

    private final void e0(es7 es7Var) {
    }

    private final void f0(es7 es7Var) {
    }

    private final void g0(es7 es7Var) {
    }

    private final void i(e10 e10Var) {
    }

    private final void j0(bv8 bv8Var) {
    }

    private final void k(e10 e10Var) {
    }

    private final void k0(bv8 bv8Var) {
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

    private final void p0(dc4 dc4Var) {
    }

    private final void q0(dc4 dc4Var) {
    }

    private final void r0(dc4 dc4Var) {
    }

    private final void s0(dc4 dc4Var) {
    }

    private final void t(nv8 nv8Var) {
    }

    private final void v(nv8 nv8Var) {
    }

    private final void w0(o57 o57Var) {
    }

    private final void x(l83 l83Var) {
    }

    private final void x0(o57 o57Var) {
    }

    private final void y0(int i) {
    }

    private final void z(hp9 hp9Var) {
    }

    private final void L0(int i, int i2) {
    }

    private final void M0(int i, int i2) {
    }

    private final void N0(uac uacVar, int i) {
    }

    private final void a0(int i, g57 g57Var) {
    }

    private final void b0(int i, g57 g57Var) {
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

    private final void z0(int i, qv8 qv8Var, qv8 qv8Var2) {
    }
}
