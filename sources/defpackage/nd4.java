package defpackage;

import android.content.Context;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
public final class nd4 implements cx8 {
    public final byte a;
    public final Object b;
    public final Object c;

    public nd4(ib7 ib7Var, px8 px8Var) {
        this.a = (byte) 2;
        this.b = new WeakReference(ib7Var);
        this.c = new WeakReference(px8Var);
    }

    @Override
    public final void A(cnc cncVar) {
        byte b = this.a;
        Object obj = this.c;
        boolean z = false;
        switch (b) {
            case 0:
                mb0 mb0Var = (mb0) obj;
                mz mzVar = (mz) this.b;
                try {
                    ?? a = cncVar.a(1);
                    int i = a;
                    if (cncVar.a(2)) {
                        i = a + 1;
                    }
                    for (int i2 = 0; i2 < cncVar.a.size(); i2++) {
                        int i3 = ((bnc) cncVar.a.get(i2)).b.c;
                        if (i3 != 1 && i3 != 2) {
                            j19.q(i3, "Unsupported track type: ", "ExoPlayerAssetLoader");
                        }
                    }
                    if (i > 0) {
                        mzVar.c(i);
                        ((ae4) mb0Var.f).V(true);
                        return;
                    }
                    String str = "The asset loader has no audio or video track to output.";
                    String a2 = kqf.a((Context) mb0Var.c, ((q14) mb0Var.d).a);
                    if (a2 != null && zt7.k(a2)) {
                        z = true;
                    }
                    if (z) {
                        str = "The asset loader has no audio or video track to output. Try setting an image duration on input image MediaItems.";
                    }
                    mzVar.a(xe4.a(1001, new IllegalStateException(str)));
                    return;
                } catch (RuntimeException e) {
                    mzVar.a(xe4.a(1000, e));
                    return;
                }
            case 1:
                return;
            default:
                ib7 a3 = a();
                if (a3 != null) {
                    a3.t();
                    if (((px8) ((WeakReference) obj).get()) != null) {
                        a3.s = a3.s.a(cncVar);
                        a3.c.a(true, false);
                        a3.d(new wo6(cncVar, (byte) 19));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void B(int i, dx8 dx8Var, dx8 dx8Var2) {
        anc ancVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return;
            case 1:
                x17 x17Var = (x17) obj;
                if (i == 1) {
                    long j = x17Var.c;
                    long j2 = -9223372036854775807L;
                    if (j != -9223372036854775807L) {
                        x17Var.c(j, dx8Var.f);
                    }
                    if (((ae4) this.b).g()) {
                        j2 = dx8Var2.f;
                    }
                    x17Var.c = j2;
                    cn.r(x17Var.e);
                    return;
                }
                return;
            default:
                ib7 a = a();
                if (a != null) {
                    a.t();
                    if (((px8) ((WeakReference) obj).get()) != null) {
                        lx8 lx8Var = a.s;
                        jd4 jd4Var = lx8Var.a;
                        int i2 = lx8Var.b;
                        zsa zsaVar = lx8Var.c;
                        ow8 ow8Var = lx8Var.g;
                        int i3 = lx8Var.h;
                        boolean z2 = lx8Var.i;
                        wcc wccVar = lx8Var.j;
                        int i4 = lx8Var.k;
                        l3d l3dVar = lx8Var.l;
                        a77 a77Var = lx8Var.m;
                        float f = lx8Var.n;
                        float f2 = lx8Var.o;
                        int i5 = lx8Var.p;
                        e20 e20Var = lx8Var.q;
                        p93 p93Var = lx8Var.r;
                        ll3 ll3Var = lx8Var.s;
                        int i6 = lx8Var.t;
                        boolean z3 = lx8Var.u;
                        boolean z4 = lx8Var.v;
                        int i7 = lx8Var.w;
                        boolean z5 = lx8Var.x;
                        boolean z6 = lx8Var.y;
                        int i8 = lx8Var.z;
                        int i9 = lx8Var.A;
                        a77 a77Var2 = lx8Var.B;
                        long j3 = lx8Var.C;
                        long j4 = lx8Var.D;
                        long j5 = lx8Var.E;
                        cnc cncVar = lx8Var.F;
                        anc ancVar2 = lx8Var.G;
                        try {
                            if (!wccVar.p()) {
                                ancVar = ancVar2;
                                if (zsaVar.a.b >= wccVar.o()) {
                                    z = false;
                                    alf.q(z);
                                    a.s = new lx8(jd4Var, i2, zsaVar, dx8Var, dx8Var2, i, ow8Var, i3, z2, l3dVar, wccVar, i4, a77Var, f, f2, e20Var, i5, p93Var, ll3Var, i6, z3, z4, i7, i8, i9, z5, z6, a77Var2, j3, j4, j5, cncVar, ancVar);
                                    a.c.a(true, true);
                                    ac7 ac7Var = (ac7) a.h.l.e;
                                    ib7 ib7Var = ac7Var.j;
                                    ib7Var.t();
                                    ac7Var.q0(ib7Var.t);
                                    return;
                                }
                            } else {
                                ancVar = ancVar2;
                            }
                            ac7 ac7Var2 = (ac7) a.h.l.e;
                            ib7 ib7Var2 = ac7Var2.j;
                            ib7Var2.t();
                            ac7Var2.q0(ib7Var2.t);
                            return;
                        } catch (RemoteException e) {
                            j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        alf.q(z);
                        a.s = new lx8(jd4Var, i2, zsaVar, dx8Var, dx8Var2, i, ow8Var, i3, z2, l3dVar, wccVar, i4, a77Var, f, f2, e20Var, i5, p93Var, ll3Var, i6, z3, z4, i7, i8, i9, z5, z6, a77Var2, j3, j4, j5, cncVar, ancVar);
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
    public final void C(a77 a77Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ib7 a = a();
                if (a != null) {
                    a.t();
                    if (((px8) ((WeakReference) this.c).get()) != null) {
                        lx8 lx8Var = a.s;
                        jd4 jd4Var = lx8Var.a;
                        int i = lx8Var.b;
                        zsa zsaVar = lx8Var.c;
                        dx8 dx8Var = lx8Var.d;
                        dx8 dx8Var2 = lx8Var.e;
                        int i2 = lx8Var.f;
                        ow8 ow8Var = lx8Var.g;
                        int i3 = lx8Var.h;
                        boolean z2 = lx8Var.i;
                        wcc wccVar = lx8Var.j;
                        int i4 = lx8Var.k;
                        l3d l3dVar = lx8Var.l;
                        a77 a77Var2 = lx8Var.m;
                        float f = lx8Var.n;
                        float f2 = lx8Var.o;
                        int i5 = lx8Var.p;
                        e20 e20Var = lx8Var.q;
                        p93 p93Var = lx8Var.r;
                        ll3 ll3Var = lx8Var.s;
                        int i6 = lx8Var.t;
                        boolean z3 = lx8Var.u;
                        boolean z4 = lx8Var.v;
                        int i7 = lx8Var.w;
                        boolean z5 = lx8Var.x;
                        boolean z6 = lx8Var.y;
                        int i8 = lx8Var.z;
                        int i9 = lx8Var.A;
                        long j = lx8Var.C;
                        long j2 = lx8Var.D;
                        long j3 = lx8Var.E;
                        cnc cncVar = lx8Var.F;
                        anc ancVar = lx8Var.G;
                        if (!wccVar.p() && zsaVar.a.b >= wccVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        alf.q(z);
                        a.s = new lx8(jd4Var, i, zsaVar, dx8Var, dx8Var2, i2, ow8Var, i3, z2, l3dVar, wccVar, i4, a77Var2, f, f2, e20Var, i5, p93Var, ll3Var, i6, z3, z4, i7, i8, i9, z5, z6, a77Var, j, j2, j3, cncVar, ancVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.v();
                            return;
                        } catch (RemoteException e) {
                            j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void D(a77 a77Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ib7 a = a();
                if (a != null) {
                    a.t();
                    lx8 lx8Var = a.s;
                    jd4 jd4Var = lx8Var.a;
                    int i = lx8Var.b;
                    zsa zsaVar = lx8Var.c;
                    dx8 dx8Var = lx8Var.d;
                    dx8 dx8Var2 = lx8Var.e;
                    int i2 = lx8Var.f;
                    ow8 ow8Var = lx8Var.g;
                    int i3 = lx8Var.h;
                    boolean z2 = lx8Var.i;
                    wcc wccVar = lx8Var.j;
                    int i4 = lx8Var.k;
                    l3d l3dVar = lx8Var.l;
                    float f = lx8Var.n;
                    float f2 = lx8Var.o;
                    int i5 = lx8Var.p;
                    e20 e20Var = lx8Var.q;
                    p93 p93Var = lx8Var.r;
                    ll3 ll3Var = lx8Var.s;
                    int i6 = lx8Var.t;
                    boolean z3 = lx8Var.u;
                    boolean z4 = lx8Var.v;
                    int i7 = lx8Var.w;
                    boolean z5 = lx8Var.x;
                    boolean z6 = lx8Var.y;
                    int i8 = lx8Var.z;
                    int i9 = lx8Var.A;
                    a77 a77Var2 = lx8Var.B;
                    long j = lx8Var.C;
                    long j2 = lx8Var.D;
                    long j3 = lx8Var.E;
                    cnc cncVar = lx8Var.F;
                    anc ancVar = lx8Var.G;
                    if (!wccVar.p() && zsaVar.a.b >= wccVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    alf.q(z);
                    a.s = new lx8(jd4Var, i, zsaVar, dx8Var, dx8Var2, i2, ow8Var, i3, z2, l3dVar, wccVar, i4, a77Var, f, f2, e20Var, i5, p93Var, ll3Var, i6, z3, z4, i7, i8, i9, z5, z6, a77Var2, j, j2, j3, cncVar, ancVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.q(a77Var);
                        return;
                    } catch (RemoteException e) {
                        j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void E(wcc wccVar, int i) {
        boolean z;
        byte b;
        dx8 dx8Var;
        cnc cncVar;
        boolean z2;
        byte b2 = this.a;
        Object obj = this.c;
        switch (b2) {
            case 0:
                mz mzVar = (mz) this.b;
                mb0 mb0Var = (mb0) obj;
                try {
                    vcc vccVar = new vcc();
                    wccVar.n(0, vccVar);
                    if (!vccVar.j) {
                        if (mb0Var.a == 1) {
                            long j = vccVar.l;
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
                                if (Math.abs(j2 - vccVar.l) <= 20000) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                alf.r(z, "Unexpected duration change: old=%s, new=%s", mb0Var.b, vccVar.l);
                            }
                        }
                    }
                    return;
                } catch (RuntimeException e) {
                    mzVar.a(xe4.a(1000, e));
                    return;
                }
            case 1:
                return;
            default:
                ib7 a = a();
                if (a != null) {
                    a.t();
                    px8 px8Var = (px8) ((WeakReference) obj).get();
                    if (px8Var != null) {
                        zsa R0 = px8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            lx8 lx8Var = a.s;
                            jd4 jd4Var = lx8Var.a;
                            int i2 = lx8Var.b;
                            zsa zsaVar = lx8Var.c;
                            int i3 = lx8Var.f;
                            ow8 ow8Var = lx8Var.g;
                            int i4 = lx8Var.h;
                            boolean z3 = lx8Var.i;
                            wcc wccVar2 = lx8Var.j;
                            int i5 = lx8Var.k;
                            l3d l3dVar = lx8Var.l;
                            a77 a77Var = lx8Var.m;
                            float f = lx8Var.n;
                            float f2 = lx8Var.o;
                            int i6 = lx8Var.p;
                            e20 e20Var = lx8Var.q;
                            p93 p93Var = lx8Var.r;
                            ll3 ll3Var = lx8Var.s;
                            int i7 = lx8Var.t;
                            boolean z4 = lx8Var.u;
                            boolean z5 = lx8Var.v;
                            int i8 = lx8Var.w;
                            boolean z6 = lx8Var.x;
                            boolean z7 = lx8Var.y;
                            int i9 = lx8Var.z;
                            int i10 = lx8Var.A;
                            a77 a77Var2 = lx8Var.B;
                            long j3 = lx8Var.C;
                            long j4 = lx8Var.D;
                            long j5 = lx8Var.E;
                            cnc cncVar2 = lx8Var.F;
                            anc ancVar = lx8Var.G;
                            dx8 dx8Var2 = lx8Var.e;
                            dx8 dx8Var3 = R0.a;
                            if (!wccVar2.p()) {
                                dx8Var = dx8Var2;
                                cncVar = cncVar2;
                                if (zsaVar.a.b >= wccVar2.o()) {
                                    z2 = false;
                                    alf.q(z2);
                                    a.s = new lx8(jd4Var, i2, zsaVar, dx8Var, dx8Var3, i3, ow8Var, i4, z3, l3dVar, wccVar2, i5, a77Var, f, f2, e20Var, i6, p93Var, ll3Var, i7, z4, z5, i8, i9, i10, z6, z7, a77Var2, j3, j4, j5, cncVar, ancVar);
                                }
                            } else {
                                dx8Var = dx8Var2;
                                cncVar = cncVar2;
                            }
                            z2 = true;
                            alf.q(z2);
                            a.s = new lx8(jd4Var, i2, zsaVar, dx8Var, dx8Var3, i3, ow8Var, i4, z3, l3dVar, wccVar2, i5, a77Var, f, f2, e20Var, i6, p93Var, ll3Var, i7, z4, z5, i8, i9, i10, z6, z7, a77Var2, j3, j4, j5, cncVar, ancVar);
                        }
                        a.s = a.s.c(wccVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.t(wccVar);
                            return;
                        } catch (RemoteException e2) {
                            j3e.e("MediaSessionImpl", "Exception in using media1 API", e2);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void F(jd4 jd4Var) {
        byte b = this.a;
    }

    @Override
    public final void G(jd4 jd4Var) {
        String str;
        anc ancVar;
        boolean z;
        switch (this.a) {
            case 0:
                Throwable cause = jd4Var.getCause();
                if ((cause instanceof le4) && ((le4) cause).a == 1) {
                    j3e.e("ExoPlayerAssetLoader", "Releasing the player timed out.", jd4Var);
                    return;
                }
                yq9 yq9Var = xe4.b;
                int i = jd4Var.a;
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
                Object obj = yq9Var.get(str);
                if (obj != null) {
                    num = obj;
                }
                ((mz) this.b).a(xe4.a(num.intValue(), jd4Var));
                return;
            case 1:
                return;
            default:
                ib7 a = a();
                if (a != null) {
                    a.t();
                    if (((px8) ((WeakReference) this.c).get()) != null) {
                        lx8 lx8Var = a.s;
                        int i2 = lx8Var.b;
                        zsa zsaVar = lx8Var.c;
                        dx8 dx8Var = lx8Var.d;
                        dx8 dx8Var2 = lx8Var.e;
                        int i3 = lx8Var.f;
                        ow8 ow8Var = lx8Var.g;
                        int i4 = lx8Var.h;
                        boolean z2 = lx8Var.i;
                        wcc wccVar = lx8Var.j;
                        int i5 = lx8Var.k;
                        l3d l3dVar = lx8Var.l;
                        a77 a77Var = lx8Var.m;
                        float f = lx8Var.n;
                        float f2 = lx8Var.o;
                        int i6 = lx8Var.p;
                        e20 e20Var = lx8Var.q;
                        p93 p93Var = lx8Var.r;
                        ll3 ll3Var = lx8Var.s;
                        int i7 = lx8Var.t;
                        boolean z3 = lx8Var.u;
                        boolean z4 = lx8Var.v;
                        int i8 = lx8Var.w;
                        boolean z5 = lx8Var.x;
                        boolean z6 = lx8Var.y;
                        int i9 = lx8Var.z;
                        int i10 = lx8Var.A;
                        a77 a77Var2 = lx8Var.B;
                        long j = lx8Var.C;
                        long j2 = lx8Var.D;
                        long j3 = lx8Var.E;
                        cnc cncVar = lx8Var.F;
                        anc ancVar2 = lx8Var.G;
                        try {
                            if (!wccVar.p()) {
                                ancVar = ancVar2;
                                if (zsaVar.a.b >= wccVar.o()) {
                                    z = false;
                                    alf.q(z);
                                    a.s = new lx8(jd4Var, i2, zsaVar, dx8Var, dx8Var2, i3, ow8Var, i4, z2, l3dVar, wccVar, i5, a77Var, f, f2, e20Var, i6, p93Var, ll3Var, i7, z3, z4, i8, i9, i10, z5, z6, a77Var2, j, j2, j3, cncVar, ancVar);
                                    a.c.a(true, true);
                                    ac7 ac7Var = (ac7) a.h.l.e;
                                    ib7 ib7Var = ac7Var.j;
                                    ib7Var.t();
                                    ac7Var.q0(ib7Var.t);
                                    return;
                                }
                            } else {
                                ancVar = ancVar2;
                            }
                            ac7 ac7Var2 = (ac7) a.h.l.e;
                            ib7 ib7Var2 = ac7Var2.j;
                            ib7Var2.t();
                            ac7Var2.q0(ib7Var2.t);
                            return;
                        } catch (RemoteException e) {
                            j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                        z = true;
                        alf.q(z);
                        a.s = new lx8(jd4Var, i2, zsaVar, dx8Var, dx8Var2, i3, ow8Var, i4, z2, l3dVar, wccVar, i5, a77Var, f, f2, e20Var, i6, p93Var, ll3Var, i7, z3, z4, i8, i9, i10, z5, z6, a77Var2, j, j2, j3, cncVar, ancVar);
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
    public final void H(zq9 zq9Var) {
        byte b = this.a;
    }

    @Override
    public final void I(int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void K(ow8 ow8Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ib7 a = a();
                if (a != null) {
                    a.t();
                    if (((px8) ((WeakReference) this.c).get()) != null) {
                        lx8 lx8Var = a.s;
                        jd4 jd4Var = lx8Var.a;
                        int i = lx8Var.b;
                        zsa zsaVar = lx8Var.c;
                        dx8 dx8Var = lx8Var.d;
                        dx8 dx8Var2 = lx8Var.e;
                        int i2 = lx8Var.f;
                        int i3 = lx8Var.h;
                        boolean z2 = lx8Var.i;
                        wcc wccVar = lx8Var.j;
                        int i4 = lx8Var.k;
                        l3d l3dVar = lx8Var.l;
                        a77 a77Var = lx8Var.m;
                        float f = lx8Var.n;
                        float f2 = lx8Var.o;
                        int i5 = lx8Var.p;
                        e20 e20Var = lx8Var.q;
                        p93 p93Var = lx8Var.r;
                        ll3 ll3Var = lx8Var.s;
                        int i6 = lx8Var.t;
                        boolean z3 = lx8Var.u;
                        boolean z4 = lx8Var.v;
                        int i7 = lx8Var.w;
                        boolean z5 = lx8Var.x;
                        boolean z6 = lx8Var.y;
                        int i8 = lx8Var.z;
                        int i9 = lx8Var.A;
                        a77 a77Var2 = lx8Var.B;
                        long j = lx8Var.C;
                        long j2 = lx8Var.D;
                        long j3 = lx8Var.E;
                        cnc cncVar = lx8Var.F;
                        anc ancVar = lx8Var.G;
                        if (!wccVar.p() && zsaVar.a.b >= wccVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        alf.q(z);
                        a.s = new lx8(jd4Var, i, zsaVar, dx8Var, dx8Var2, i2, ow8Var, i3, z2, l3dVar, wccVar, i4, a77Var, f, f2, e20Var, i5, p93Var, ll3Var, i6, z3, z4, i7, i8, i9, z5, z6, a77Var2, j, j2, j3, cncVar, ancVar);
                        a.c.a(true, true);
                        try {
                            ac7 ac7Var = (ac7) a.h.l.e;
                            ib7 ib7Var = ac7Var.j;
                            ib7Var.t();
                            ac7Var.q0(ib7Var.t);
                            return;
                        } catch (RemoteException e) {
                            j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void L(ax8 ax8Var) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ib7 a = a();
                if (a != null) {
                    a.t();
                    if (((px8) ((WeakReference) this.c).get()) != null) {
                        a.f(ax8Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void M(qt7 qt7Var) {
        byte b = this.a;
    }

    @Override
    public final void N(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ib7 a = a();
                if (a != null) {
                    a.t();
                    if (((px8) ((WeakReference) this.c).get()) != null) {
                        a.d(new lo0(i, i2, (byte) 3));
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
                ae4 ae4Var = (ae4) this.b;
                x17 x17Var = (x17) obj;
                u46 u46Var = x17Var.e;
                if (z) {
                    x17Var.c = ae4Var.k();
                } else {
                    long k = ae4Var.k();
                    long j = x17Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        x17Var.c(j, k);
                    }
                    x17Var.c = -9223372036854775807L;
                }
                cn.r(u46Var);
                if (!z) {
                    cn.h3(u46Var, 60000L);
                    return;
                }
                return;
            default:
                ib7 a = a();
                if (a != null) {
                    a.t();
                    if (((px8) ((WeakReference) obj).get()) != null) {
                        lx8 lx8Var = a.s;
                        jd4 jd4Var = lx8Var.a;
                        int i = lx8Var.b;
                        zsa zsaVar = lx8Var.c;
                        dx8 dx8Var = lx8Var.d;
                        dx8 dx8Var2 = lx8Var.e;
                        int i2 = lx8Var.f;
                        ow8 ow8Var = lx8Var.g;
                        int i3 = lx8Var.h;
                        boolean z3 = lx8Var.i;
                        wcc wccVar = lx8Var.j;
                        int i4 = lx8Var.k;
                        l3d l3dVar = lx8Var.l;
                        a77 a77Var = lx8Var.m;
                        float f = lx8Var.n;
                        float f2 = lx8Var.o;
                        int i5 = lx8Var.p;
                        e20 e20Var = lx8Var.q;
                        p93 p93Var = lx8Var.r;
                        ll3 ll3Var = lx8Var.s;
                        int i6 = lx8Var.t;
                        boolean z4 = lx8Var.u;
                        boolean z5 = lx8Var.v;
                        int i7 = lx8Var.w;
                        boolean z6 = lx8Var.y;
                        int i8 = lx8Var.z;
                        int i9 = lx8Var.A;
                        a77 a77Var2 = lx8Var.B;
                        long j2 = lx8Var.C;
                        long j3 = lx8Var.D;
                        long j4 = lx8Var.E;
                        cnc cncVar = lx8Var.F;
                        anc ancVar = lx8Var.G;
                        if (!wccVar.p() && zsaVar.a.b >= wccVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        alf.q(z2);
                        a.s = new lx8(jd4Var, i, zsaVar, dx8Var, dx8Var2, i2, ow8Var, i3, z3, l3dVar, wccVar, i4, a77Var, f, f2, e20Var, i5, p93Var, ll3Var, i6, z4, z5, i7, i8, i9, z, z6, a77Var2, j2, j3, j4, cncVar, ancVar);
                        a.c.a(true, true);
                        try {
                            ac7 ac7Var = (ac7) a.h.l.e;
                            ib7 ib7Var = ac7Var.j;
                            ib7Var.t();
                            ac7Var.q0(ib7Var.t);
                        } catch (RemoteException e) {
                            j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final ib7 a() {
        return (ib7) ((WeakReference) this.b).get();
    }

    @Override
    public final void b(l3d l3dVar) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ib7 a = a();
                if (a != null) {
                    a.t();
                    lx8 lx8Var = a.s;
                    jd4 jd4Var = lx8Var.a;
                    int i = lx8Var.b;
                    zsa zsaVar = lx8Var.c;
                    dx8 dx8Var = lx8Var.d;
                    dx8 dx8Var2 = lx8Var.e;
                    int i2 = lx8Var.f;
                    ow8 ow8Var = lx8Var.g;
                    int i3 = lx8Var.h;
                    boolean z2 = lx8Var.i;
                    wcc wccVar = lx8Var.j;
                    int i4 = lx8Var.k;
                    a77 a77Var = lx8Var.m;
                    float f = lx8Var.n;
                    float f2 = lx8Var.o;
                    int i5 = lx8Var.p;
                    e20 e20Var = lx8Var.q;
                    p93 p93Var = lx8Var.r;
                    ll3 ll3Var = lx8Var.s;
                    int i6 = lx8Var.t;
                    boolean z3 = lx8Var.u;
                    boolean z4 = lx8Var.v;
                    int i7 = lx8Var.w;
                    boolean z5 = lx8Var.x;
                    boolean z6 = lx8Var.y;
                    int i8 = lx8Var.z;
                    int i9 = lx8Var.A;
                    a77 a77Var2 = lx8Var.B;
                    long j = lx8Var.C;
                    long j2 = lx8Var.D;
                    long j3 = lx8Var.E;
                    cnc cncVar = lx8Var.F;
                    anc ancVar = lx8Var.G;
                    if (!wccVar.p() && zsaVar.a.b >= wccVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    alf.q(z);
                    a.s = new lx8(jd4Var, i, zsaVar, dx8Var, dx8Var2, i2, ow8Var, i3, z2, l3dVar, wccVar, i4, a77Var, f, f2, e20Var, i5, p93Var, ll3Var, i6, z3, z4, i7, i8, i9, z5, z6, a77Var2, j, j2, j3, cncVar, ancVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                ib7 a = a();
                if (a != null) {
                    a.t();
                    if (((px8) ((WeakReference) this.c).get()) != null) {
                        lx8 lx8Var = a.s;
                        a.s = lx8Var.b(lx8Var.w, i, lx8Var.v);
                        a.c.a(true, true);
                        try {
                            ac7 ac7Var = (ac7) a.h.l.e;
                            ib7 ib7Var = ac7Var.j;
                            ib7Var.t();
                            ac7Var.q0(ib7Var.t);
                            return;
                        } catch (RemoteException e) {
                            j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void d(bx8 bx8Var) {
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
                ib7 a = a();
                if (a != null) {
                    a.t();
                    if (((px8) ((WeakReference) this.c).get()) != null) {
                        lx8 lx8Var = a.s;
                        jd4 jd4Var = lx8Var.a;
                        int i2 = lx8Var.b;
                        zsa zsaVar = lx8Var.c;
                        dx8 dx8Var = lx8Var.d;
                        dx8 dx8Var2 = lx8Var.e;
                        int i3 = lx8Var.f;
                        ow8 ow8Var = lx8Var.g;
                        boolean z2 = lx8Var.i;
                        wcc wccVar = lx8Var.j;
                        int i4 = lx8Var.k;
                        l3d l3dVar = lx8Var.l;
                        a77 a77Var = lx8Var.m;
                        float f = lx8Var.n;
                        float f2 = lx8Var.o;
                        int i5 = lx8Var.p;
                        e20 e20Var = lx8Var.q;
                        p93 p93Var = lx8Var.r;
                        ll3 ll3Var = lx8Var.s;
                        int i6 = lx8Var.t;
                        boolean z3 = lx8Var.u;
                        boolean z4 = lx8Var.v;
                        int i7 = lx8Var.w;
                        boolean z5 = lx8Var.x;
                        boolean z6 = lx8Var.y;
                        int i8 = lx8Var.z;
                        int i9 = lx8Var.A;
                        a77 a77Var2 = lx8Var.B;
                        long j = lx8Var.C;
                        long j2 = lx8Var.D;
                        long j3 = lx8Var.E;
                        cnc cncVar = lx8Var.F;
                        anc ancVar = lx8Var.G;
                        if (!wccVar.p() && zsaVar.a.b >= wccVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        alf.q(z);
                        a.s = new lx8(jd4Var, i2, zsaVar, dx8Var, dx8Var2, i3, ow8Var, i, z2, l3dVar, wccVar, i4, a77Var, f, f2, e20Var, i5, p93Var, ll3Var, i6, z3, z4, i7, i8, i9, z5, z6, a77Var2, j, j2, j3, cncVar, ancVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.r(i);
                            return;
                        } catch (RemoteException e) {
                            j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                ib7 a = a();
                if (a != null) {
                    a.t();
                    if (((px8) ((WeakReference) this.c).get()) != null) {
                        lx8 lx8Var = a.s;
                        jd4 jd4Var = lx8Var.a;
                        int i2 = lx8Var.b;
                        zsa zsaVar = lx8Var.c;
                        dx8 dx8Var = lx8Var.d;
                        dx8 dx8Var2 = lx8Var.e;
                        int i3 = lx8Var.f;
                        ow8 ow8Var = lx8Var.g;
                        int i4 = lx8Var.h;
                        boolean z2 = lx8Var.i;
                        wcc wccVar = lx8Var.j;
                        int i5 = lx8Var.k;
                        l3d l3dVar = lx8Var.l;
                        a77 a77Var = lx8Var.m;
                        float f = lx8Var.n;
                        float f2 = lx8Var.o;
                        e20 e20Var = lx8Var.q;
                        p93 p93Var = lx8Var.r;
                        ll3 ll3Var = lx8Var.s;
                        int i6 = lx8Var.t;
                        boolean z3 = lx8Var.u;
                        boolean z4 = lx8Var.v;
                        int i7 = lx8Var.w;
                        boolean z5 = lx8Var.x;
                        boolean z6 = lx8Var.y;
                        int i8 = lx8Var.z;
                        int i9 = lx8Var.A;
                        a77 a77Var2 = lx8Var.B;
                        long j = lx8Var.C;
                        long j2 = lx8Var.D;
                        long j3 = lx8Var.E;
                        cnc cncVar = lx8Var.F;
                        anc ancVar = lx8Var.G;
                        if (!wccVar.p() && zsaVar.a.b >= wccVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        alf.q(z);
                        a.s = new lx8(jd4Var, i2, zsaVar, dx8Var, dx8Var2, i3, ow8Var, i4, z2, l3dVar, wccVar, i5, a77Var, f, f2, e20Var, i, p93Var, ll3Var, i6, z3, z4, i7, i8, i9, z5, z6, a77Var2, j, j2, j3, cncVar, ancVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            return;
                        } catch (RemoteException e) {
                            j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                ib7 a = a();
                if (a != null) {
                    a.t();
                    if (((px8) ((WeakReference) this.c).get()) != null) {
                        lx8 lx8Var = a.s;
                        jd4 jd4Var = lx8Var.a;
                        int i = lx8Var.b;
                        zsa zsaVar = lx8Var.c;
                        dx8 dx8Var = lx8Var.d;
                        dx8 dx8Var2 = lx8Var.e;
                        int i2 = lx8Var.f;
                        ow8 ow8Var = lx8Var.g;
                        int i3 = lx8Var.h;
                        boolean z2 = lx8Var.i;
                        wcc wccVar = lx8Var.j;
                        int i4 = lx8Var.k;
                        l3d l3dVar = lx8Var.l;
                        a77 a77Var = lx8Var.m;
                        float f = lx8Var.n;
                        float f2 = lx8Var.o;
                        int i5 = lx8Var.p;
                        p93 p93Var = lx8Var.r;
                        ll3 ll3Var = lx8Var.s;
                        int i6 = lx8Var.t;
                        boolean z3 = lx8Var.u;
                        boolean z4 = lx8Var.v;
                        int i7 = lx8Var.w;
                        boolean z5 = lx8Var.x;
                        boolean z6 = lx8Var.y;
                        int i8 = lx8Var.z;
                        int i9 = lx8Var.A;
                        a77 a77Var2 = lx8Var.B;
                        long j = lx8Var.C;
                        long j2 = lx8Var.D;
                        long j3 = lx8Var.E;
                        cnc cncVar = lx8Var.F;
                        anc ancVar = lx8Var.G;
                        if (!wccVar.p() && zsaVar.a.b >= wccVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        alf.q(z);
                        a.s = new lx8(jd4Var, i, zsaVar, dx8Var, dx8Var2, i2, ow8Var, i3, z2, l3dVar, wccVar, i4, a77Var, f, f2, e20Var, i5, p93Var, ll3Var, i6, z3, z4, i7, i8, i9, z5, z6, a77Var2, j, j2, j3, cncVar, ancVar);
                        a.c.a(true, true);
                        try {
                            ac7 ac7Var = (ac7) a.h.l.e;
                            ib7 ib7Var = ac7Var.j;
                            ib7Var.t();
                            ib7Var.t.H().getClass();
                            ((qa7) ac7Var.p.b).a.setPlaybackToLocal(e20Var.b());
                            return;
                        } catch (RemoteException e) {
                            j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void n(anc ancVar) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ib7 a = a();
                if (a != null) {
                    a.t();
                    if (((px8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(ancVar);
                        a.c.a(true, true);
                        a.d(new wo6(ancVar, (byte) 21));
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
                ib7 a = a();
                if (a != null) {
                    a.t();
                    bb7 bb7Var = a.g.b;
                    b16 P = bb7Var.P();
                    for (int i = 0; i < P.size(); i++) {
                        ha7 ha7Var = (ha7) P.get(i);
                        bb7Var.I0();
                        tx2 tx2Var = (tx2) ((ru) bb7Var.c).get(ha7Var);
                        a.c(ha7Var, new wo6((byte) 20));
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
                ib7 a = a();
                if (a != null) {
                    a.t();
                    if (((px8) ((WeakReference) this.c).get()) != null) {
                        lx8 lx8Var = a.s;
                        jd4 jd4Var = lx8Var.a;
                        int i = lx8Var.b;
                        zsa zsaVar = lx8Var.c;
                        dx8 dx8Var = lx8Var.d;
                        dx8 dx8Var2 = lx8Var.e;
                        int i2 = lx8Var.f;
                        ow8 ow8Var = lx8Var.g;
                        int i3 = lx8Var.h;
                        boolean z3 = lx8Var.i;
                        wcc wccVar = lx8Var.j;
                        int i4 = lx8Var.k;
                        l3d l3dVar = lx8Var.l;
                        a77 a77Var = lx8Var.m;
                        float f = lx8Var.n;
                        float f2 = lx8Var.o;
                        int i5 = lx8Var.p;
                        e20 e20Var = lx8Var.q;
                        p93 p93Var = lx8Var.r;
                        ll3 ll3Var = lx8Var.s;
                        int i6 = lx8Var.t;
                        boolean z4 = lx8Var.u;
                        boolean z5 = lx8Var.v;
                        int i7 = lx8Var.w;
                        boolean z6 = lx8Var.x;
                        int i8 = lx8Var.z;
                        int i9 = lx8Var.A;
                        a77 a77Var2 = lx8Var.B;
                        long j = lx8Var.C;
                        long j2 = lx8Var.D;
                        long j3 = lx8Var.E;
                        cnc cncVar = lx8Var.F;
                        anc ancVar = lx8Var.G;
                        if (!wccVar.p() && zsaVar.a.b >= wccVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        alf.q(z2);
                        a.s = new lx8(jd4Var, i, zsaVar, dx8Var, dx8Var2, i2, ow8Var, i3, z3, l3dVar, wccVar, i4, a77Var, f, f2, e20Var, i5, p93Var, ll3Var, i6, z4, z5, i7, i8, i9, z6, z, a77Var2, j, j2, j3, cncVar, ancVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                ib7 a = a();
                if (a != null) {
                    a.t();
                    if (((px8) ((WeakReference) this.c).get()) != null) {
                        lx8 lx8Var = a.s;
                        a.s = lx8Var.b(i, lx8Var.z, z);
                        a.c.a(true, true);
                        try {
                            ac7 ac7Var = (ac7) a.h.l.e;
                            ib7 ib7Var = ac7Var.j;
                            ib7Var.t();
                            ac7Var.q0(ib7Var.t);
                            return;
                        } catch (RemoteException e) {
                            j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                ib7 a = a();
                if (a != null) {
                    a.t();
                    lx8 lx8Var = a.s;
                    jd4 jd4Var = lx8Var.a;
                    int i = lx8Var.b;
                    zsa zsaVar = lx8Var.c;
                    dx8 dx8Var = lx8Var.d;
                    dx8 dx8Var2 = lx8Var.e;
                    int i2 = lx8Var.f;
                    ow8 ow8Var = lx8Var.g;
                    int i3 = lx8Var.h;
                    boolean z2 = lx8Var.i;
                    wcc wccVar = lx8Var.j;
                    int i4 = lx8Var.k;
                    l3d l3dVar = lx8Var.l;
                    a77 a77Var = lx8Var.m;
                    float f2 = lx8Var.n;
                    int i5 = lx8Var.p;
                    e20 e20Var = lx8Var.q;
                    p93 p93Var = lx8Var.r;
                    ll3 ll3Var = lx8Var.s;
                    int i6 = lx8Var.t;
                    boolean z3 = lx8Var.u;
                    boolean z4 = lx8Var.v;
                    int i7 = lx8Var.w;
                    boolean z5 = lx8Var.x;
                    boolean z6 = lx8Var.y;
                    int i8 = lx8Var.z;
                    int i9 = lx8Var.A;
                    a77 a77Var2 = lx8Var.B;
                    long j = lx8Var.C;
                    long j2 = lx8Var.D;
                    long j3 = lx8Var.E;
                    cnc cncVar = lx8Var.F;
                    anc ancVar = lx8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    if (!wccVar.p() && zsaVar.a.b >= wccVar.o()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    alf.q(z);
                    a.s = new lx8(jd4Var, i, zsaVar, dx8Var, dx8Var2, i2, ow8Var, i3, z2, l3dVar, wccVar, i4, a77Var, f, f2, e20Var, i5, p93Var, ll3Var, i6, z3, z4, i7, i8, i9, z5, z6, a77Var2, j, j2, j3, cncVar, ancVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        return;
                    } catch (RemoteException e) {
                        j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void s(int i, s67 s67Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ib7 a = a();
                if (a != null) {
                    a.t();
                    if (((px8) ((WeakReference) this.c).get()) != null) {
                        lx8 lx8Var = a.s;
                        jd4 jd4Var = lx8Var.a;
                        zsa zsaVar = lx8Var.c;
                        dx8 dx8Var = lx8Var.d;
                        dx8 dx8Var2 = lx8Var.e;
                        int i2 = lx8Var.f;
                        ow8 ow8Var = lx8Var.g;
                        int i3 = lx8Var.h;
                        boolean z2 = lx8Var.i;
                        wcc wccVar = lx8Var.j;
                        int i4 = lx8Var.k;
                        l3d l3dVar = lx8Var.l;
                        a77 a77Var = lx8Var.m;
                        float f = lx8Var.n;
                        float f2 = lx8Var.o;
                        int i5 = lx8Var.p;
                        e20 e20Var = lx8Var.q;
                        p93 p93Var = lx8Var.r;
                        ll3 ll3Var = lx8Var.s;
                        int i6 = lx8Var.t;
                        boolean z3 = lx8Var.u;
                        boolean z4 = lx8Var.v;
                        int i7 = lx8Var.w;
                        boolean z5 = lx8Var.x;
                        boolean z6 = lx8Var.y;
                        int i8 = lx8Var.z;
                        int i9 = lx8Var.A;
                        a77 a77Var2 = lx8Var.B;
                        long j = lx8Var.C;
                        long j2 = lx8Var.D;
                        long j3 = lx8Var.E;
                        cnc cncVar = lx8Var.F;
                        anc ancVar = lx8Var.G;
                        if (!wccVar.p() && zsaVar.a.b >= wccVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        alf.q(z);
                        a.s = new lx8(jd4Var, i, zsaVar, dx8Var, dx8Var2, i2, ow8Var, i3, z2, l3dVar, wccVar, i4, a77Var, f, f2, e20Var, i5, p93Var, ll3Var, i6, z3, z4, i7, i8, i9, z5, z6, a77Var2, j, j2, j3, cncVar, ancVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.o(s67Var);
                            return;
                        } catch (RemoteException e) {
                            j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                ib7 a = a();
                if (a != null) {
                    a.t();
                    px8 px8Var = (px8) ((WeakReference) this.c).get();
                    if (px8Var != null) {
                        lx8 lx8Var = a.s;
                        jd4 U = px8Var.U();
                        int i2 = lx8Var.b;
                        zsa zsaVar = lx8Var.c;
                        dx8 dx8Var = lx8Var.d;
                        dx8 dx8Var2 = lx8Var.e;
                        int i3 = lx8Var.f;
                        ow8 ow8Var = lx8Var.g;
                        int i4 = lx8Var.h;
                        boolean z2 = lx8Var.i;
                        wcc wccVar = lx8Var.j;
                        int i5 = lx8Var.k;
                        l3d l3dVar = lx8Var.l;
                        a77 a77Var = lx8Var.m;
                        float f = lx8Var.n;
                        float f2 = lx8Var.o;
                        int i6 = lx8Var.p;
                        e20 e20Var = lx8Var.q;
                        p93 p93Var = lx8Var.r;
                        ll3 ll3Var = lx8Var.s;
                        int i7 = lx8Var.t;
                        boolean z3 = lx8Var.u;
                        boolean z4 = lx8Var.v;
                        int i8 = lx8Var.w;
                        boolean z5 = lx8Var.y;
                        int i9 = lx8Var.z;
                        a77 a77Var2 = lx8Var.B;
                        long j = lx8Var.C;
                        long j2 = lx8Var.D;
                        long j3 = lx8Var.E;
                        cnc cncVar = lx8Var.F;
                        anc ancVar = lx8Var.G;
                        boolean z6 = false;
                        if (i == 3 && z4 && i9 == 0) {
                            z6 = true;
                        }
                        if (!wccVar.p() && zsaVar.a.b >= wccVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        alf.q(z);
                        a.s = new lx8(U, i2, zsaVar, dx8Var, dx8Var2, i3, ow8Var, i4, z2, l3dVar, wccVar, i5, a77Var, f, f2, e20Var, i6, p93Var, ll3Var, i7, z3, z4, i8, i9, i, z6, z5, a77Var2, j, j2, j3, cncVar, ancVar);
                        a.c.a(true, true);
                        try {
                            u90 u90Var = a.h.l;
                            px8Var.U();
                            ac7 ac7Var = (ac7) u90Var.e;
                            ib7 ib7Var = ac7Var.j;
                            ib7Var.t();
                            ac7Var.q0(ib7Var.t);
                            return;
                        } catch (RemoteException e) {
                            j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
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
                ib7 a = a();
                if (a != null) {
                    a.t();
                    if (((px8) ((WeakReference) this.c).get()) != null) {
                        lx8 lx8Var = a.s;
                        jd4 jd4Var = lx8Var.a;
                        int i = lx8Var.b;
                        zsa zsaVar = lx8Var.c;
                        dx8 dx8Var = lx8Var.d;
                        dx8 dx8Var2 = lx8Var.e;
                        int i2 = lx8Var.f;
                        ow8 ow8Var = lx8Var.g;
                        int i3 = lx8Var.h;
                        wcc wccVar = lx8Var.j;
                        int i4 = lx8Var.k;
                        l3d l3dVar = lx8Var.l;
                        a77 a77Var = lx8Var.m;
                        float f = lx8Var.n;
                        float f2 = lx8Var.o;
                        int i5 = lx8Var.p;
                        e20 e20Var = lx8Var.q;
                        p93 p93Var = lx8Var.r;
                        ll3 ll3Var = lx8Var.s;
                        int i6 = lx8Var.t;
                        boolean z3 = lx8Var.u;
                        boolean z4 = lx8Var.v;
                        int i7 = lx8Var.w;
                        boolean z5 = lx8Var.x;
                        boolean z6 = lx8Var.y;
                        int i8 = lx8Var.z;
                        int i9 = lx8Var.A;
                        a77 a77Var2 = lx8Var.B;
                        long j = lx8Var.C;
                        long j2 = lx8Var.D;
                        long j3 = lx8Var.E;
                        cnc cncVar = lx8Var.F;
                        anc ancVar = lx8Var.G;
                        if (!wccVar.p() && zsaVar.a.b >= wccVar.o()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        alf.q(z2);
                        a.s = new lx8(jd4Var, i, zsaVar, dx8Var, dx8Var2, i2, ow8Var, i3, z, l3dVar, wccVar, i4, a77Var, f, f2, e20Var, i5, p93Var, ll3Var, i6, z3, z4, i7, i8, i9, z5, z6, a77Var2, j, j2, j3, cncVar, ancVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.s(z);
                            return;
                        } catch (RemoteException e) {
                            j3e.e("MediaSessionImpl", "Exception in using media1 API", e);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(p93 p93Var) {
        boolean z;
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                ib7 a = a();
                if (a != null) {
                    a.t();
                    if (((px8) ((WeakReference) this.c).get()) != null) {
                        lx8 lx8Var = a.s;
                        jd4 jd4Var = lx8Var.a;
                        int i = lx8Var.b;
                        zsa zsaVar = lx8Var.c;
                        dx8 dx8Var = lx8Var.d;
                        dx8 dx8Var2 = lx8Var.e;
                        int i2 = lx8Var.f;
                        ow8 ow8Var = lx8Var.g;
                        int i3 = lx8Var.h;
                        boolean z2 = lx8Var.i;
                        wcc wccVar = lx8Var.j;
                        int i4 = lx8Var.k;
                        l3d l3dVar = lx8Var.l;
                        a77 a77Var = lx8Var.m;
                        float f = lx8Var.n;
                        float f2 = lx8Var.o;
                        int i5 = lx8Var.p;
                        e20 e20Var = lx8Var.q;
                        ll3 ll3Var = lx8Var.s;
                        int i6 = lx8Var.t;
                        boolean z3 = lx8Var.u;
                        boolean z4 = lx8Var.v;
                        int i7 = lx8Var.w;
                        boolean z5 = lx8Var.x;
                        boolean z6 = lx8Var.y;
                        int i8 = lx8Var.z;
                        int i9 = lx8Var.A;
                        a77 a77Var2 = lx8Var.B;
                        long j = lx8Var.C;
                        long j2 = lx8Var.D;
                        long j3 = lx8Var.E;
                        cnc cncVar = lx8Var.F;
                        anc ancVar = lx8Var.G;
                        if (!wccVar.p() && zsaVar.a.b >= wccVar.o()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        alf.q(z);
                        a.s = new lx8(jd4Var, i, zsaVar, dx8Var, dx8Var2, i2, ow8Var, i3, z2, l3dVar, wccVar, i4, a77Var, f, f2, e20Var, i5, p93Var, ll3Var, i6, z3, z4, i7, i8, i9, z5, z6, a77Var2, j, j2, j3, cncVar, ancVar);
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

    public nd4(Object obj, Object obj2, byte b) {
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

    private final void J(p93 p93Var) {
    }

    private final void J0(boolean z) {
    }

    private final void K0(boolean z) {
    }

    private final void O(zq9 zq9Var) {
    }

    private final void O0(anc ancVar) {
    }

    private final void P0(anc ancVar) {
    }

    private final void Q(zq9 zq9Var) {
    }

    private final void Q0(cnc cncVar) {
    }

    private final void R(bx8 bx8Var) {
    }

    private final void R0(l3d l3dVar) {
    }

    private final void S(bx8 bx8Var) {
    }

    private final void S0(l3d l3dVar) {
    }

    private final void T(bx8 bx8Var) {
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

    private final void c0(a77 a77Var) {
    }

    private final void d0(a77 a77Var) {
    }

    private final void e0(qt7 qt7Var) {
    }

    private final void f0(qt7 qt7Var) {
    }

    private final void g0(qt7 qt7Var) {
    }

    private final void i(e20 e20Var) {
    }

    private final void j0(ow8 ow8Var) {
    }

    private final void k(e20 e20Var) {
    }

    private final void k0(ow8 ow8Var) {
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

    private final void p0(jd4 jd4Var) {
    }

    private final void q0(jd4 jd4Var) {
    }

    private final void r0(jd4 jd4Var) {
    }

    private final void s0(jd4 jd4Var) {
    }

    private final void t(ax8 ax8Var) {
    }

    private final void v(ax8 ax8Var) {
    }

    private final void w0(a77 a77Var) {
    }

    private final void x(p93 p93Var) {
    }

    private final void x0(a77 a77Var) {
    }

    private final void y0(int i) {
    }

    private final void z(zq9 zq9Var) {
    }

    private final void L0(int i, int i2) {
    }

    private final void M0(int i, int i2) {
    }

    private final void N0(wcc wccVar, int i) {
    }

    private final void a0(int i, s67 s67Var) {
    }

    private final void b0(int i, s67 s67Var) {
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

    private final void z0(int i, dx8 dx8Var, dx8 dx8Var2) {
    }
}
