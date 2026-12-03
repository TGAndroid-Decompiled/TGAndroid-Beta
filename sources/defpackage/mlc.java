package defpackage;

import android.content.SharedPreferences;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.exoplayer.dash.DashMediaSource$Factory;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.secretmedia.ExtendedDefaultDataSourceFactory;
import org.telegram.tgnet.TLRPC;
public class mlc implements hl8, elc, dk, as7 {
    public static int l0;
    public static final HashSet m0 = new HashSet();
    public static HashMap n0;
    public boolean E;
    public boolean F;
    public Uri G;
    public boolean H;
    public boolean I;
    public boolean J;
    public klc K;
    public glc L;
    public int M;
    public boolean N;
    public ArrayList O;
    public jlc P;
    public llc Q;
    public ArrayList R;
    public Uri S;
    public Uri T;
    public String U;
    public String V;
    public boolean W;
    public boolean X;
    public final boolean Y;
    public DashMediaSource$Factory Z;
    public final int a;
    public HlsMediaSource$Factory a0;
    public wq3 b;
    public n19 b0;
    public boolean c;
    public final Handler c0;
    public u84 d;
    public final boolean d0;
    public u84 e;
    public boolean e0;
    public final mf3 f;
    public int f0;
    public boolean g0;
    public final ExtendedDefaultDataSourceFactory h;
    public long h0;
    public long i0;
    public ze8 j0;
    public final ArrayList k0;
    public TextureView n;
    public SurfaceView r;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public mlc(boolean z, boolean z2) {
        int i = l0;
        l0 = i + 1;
        this.a = i;
        this.c0 = new Handler(Looper.getMainLooper());
        this.e0 = false;
        this.f0 = -1;
        this.h0 = -9223372036854775807L;
        this.i0 = -9223372036854775807L;
        this.k0 = new ArrayList();
        this.d0 = z2;
        this.h = new ExtendedDefaultDataSourceFactory(a.b, "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
        mf3 mf3Var = new mf3(a.b, new wgf((byte) 13));
        this.f = mf3Var;
        if (z2) {
            hf3 hf3Var = mf3Var.f;
            hf3Var.getClass();
            gf3 gf3Var = new gf3(hf3Var);
            gf3Var.I.add(1);
            mf3Var.m(new hf3(gf3Var));
        }
        this.M = 1;
        this.Y = z;
        if (z) {
            es7.e().a(this, es7.K4);
        }
    }

    public static boolean C0(String str) {
        String concat;
        if (str == null) {
            concat = null;
        } else {
            char c = 65535;
            switch (str.hashCode()) {
                case 96924:
                    if (str.equals("av1")) {
                        c = 0;
                        break;
                    }
                    break;
                case 96974:
                    if (str.equals("avc")) {
                        c = 1;
                        break;
                    }
                    break;
                case 116926:
                    if (str.equals("vp8")) {
                        c = 2;
                        break;
                    }
                    break;
                case 116927:
                    if (str.equals("vp9")) {
                        c = 3;
                        break;
                    }
                    break;
                case 3004662:
                    if (str.equals("av01")) {
                        c = 4;
                        break;
                    }
                    break;
                case 3148040:
                    if (str.equals("h264")) {
                        c = 5;
                        break;
                    }
                    break;
                case 3148041:
                    if (str.equals("h265")) {
                        c = 6;
                        break;
                    }
                    break;
                case 3199082:
                    if (str.equals("hevc")) {
                        c = 7;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 4:
                    concat = "video/av01";
                    break;
                case 1:
                case 5:
                    concat = "video/avc";
                    break;
                case 2:
                    concat = "video/x-vnd.on2.vp8";
                    break;
                case 3:
                    concat = "video/x-vnd.on2.vp9";
                    break;
                case 6:
                case 7:
                    concat = "video/hevc";
                    break;
                default:
                    try {
                        concat = "video/".concat(str);
                        break;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return false;
                    }
            }
        }
        if (concat != null) {
            HashMap hashMap = n0;
            if (hashMap == null) {
                hashMap = new HashMap();
                n0 = hashMap;
            }
            Boolean bool = (Boolean) hashMap.get(concat);
            if (bool != null) {
                return bool.booleanValue();
            }
            if (!ah7.e1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && wq6.i(codecInfoAt, concat)) {
                        for (String str2 : codecInfoAt.getSupportedTypes()) {
                            if (str2.equalsIgnoreCase(concat)) {
                                n0.put(concat, Boolean.TRUE);
                                return true;
                            }
                        }
                        continue;
                    }
                }
                n0.put(concat, Boolean.FALSE);
                return false;
            }
        }
        return false;
    }

    public static llc O(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ArrayList arrayList2 = ((jlc) obj).d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    llc llcVar = (llc) obj2;
                    if (llcVar.b()) {
                        return llcVar;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        jlc jlcVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!ah7.s1(i).n4.c3.f && arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        LongSparseArray longSparseArray = new LongSparseArray();
        int i3 = 0;
        while (i3 < arrayList2.size()) {
            TLRPC.Document document2 = (TLRPC.Document) arrayList2.get(i3);
            if ("application/x-mpegurl".equalsIgnoreCase(document2.mime_type) && (str = document2.file_name_fixed) != null && str.startsWith("mtproto")) {
                try {
                    longSparseArray.put(Long.parseLong(document2.file_name_fixed.substring(7)), document2);
                    arrayList2.remove(i3);
                    i3--;
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    llc d = llc.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            llc llcVar = (llc) arrayList3.get(i5);
            String str2 = llcVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(llcVar.m) && !"hevc".equals(llcVar.m) && !"h265".equals(llcVar.m) && !"vp9".equals(llcVar.m)) || C0(llcVar.m))) {
                arrayList4.add(llcVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((llc) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            llc llcVar2 = (llc) obj;
            if (llcVar2.b) {
                arrayList6.add(new jlc(llcVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 < size2) {
                        Object obj2 = arrayList6.get(i8);
                        i8++;
                        jlcVar = (jlc) obj2;
                        if (!jlcVar.a && jlcVar.b == llcVar2.i && jlcVar.c == llcVar2.j) {
                            break;
                        }
                    } else {
                        jlcVar = null;
                        break;
                    }
                }
                if (jlcVar != null && !mka.M0) {
                    jlcVar.d.add(llcVar2);
                } else {
                    arrayList6.add(new jlc(llcVar2));
                }
            }
        }
        return arrayList6;
    }

    public static llc a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((jlc) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                llc llcVar = (llc) obj2;
                if (llcVar.b && llcVar.b()) {
                    return llcVar;
                }
            }
        }
        int size3 = arrayList.size();
        llc llcVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((jlc) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                llc llcVar3 = (llc) obj4;
                if (!llcVar3.b && C0(llcVar3.m) && (llcVar2 == null || (i = llcVar3.i * llcVar3.j) > (i2 = llcVar2.i * llcVar2.j) || (i == i2 && llcVar3.l < llcVar2.l))) {
                    llcVar2 = llcVar3;
                }
            }
        }
        if (llcVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((jlc) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    llc llcVar4 = (llc) obj6;
                    if (llcVar2 == null || llcVar2.i * llcVar2.j > llcVar4.i * llcVar4.j || llcVar4.l < llcVar2.l) {
                        llcVar2 = llcVar4;
                    }
                }
            }
        }
        return llcVar2;
    }

    public static llc b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((jlc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                llc llcVar = (llc) obj2;
                if (llcVar.b()) {
                    return llcVar;
                }
            }
        }
        int size3 = arrayList.size();
        llc llcVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((jlc) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                llc llcVar3 = (llc) obj4;
                if (!llcVar3.b && (llcVar2 == null || llcVar2.i * llcVar2.j > llcVar3.i * llcVar3.j || llcVar3.l < llcVar2.l)) {
                    if (llcVar3.i <= 900 && llcVar3.j <= 900) {
                        llcVar2 = llcVar3;
                    }
                }
            }
        }
        if (llcVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((jlc) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    llc llcVar4 = (llc) obj6;
                    if (llcVar2 == null || llcVar2.i * llcVar2.j > llcVar4.i * llcVar4.j || llcVar4.l < llcVar2.l) {
                        llcVar2 = llcVar4;
                    }
                }
            }
        }
        return llcVar2;
    }

    public static void m0(u87 u87Var, boolean z) {
        if (u87Var == null) {
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("media_saved_pos", 0);
        sharedPreferences.edit().putBoolean(u87.B0(u87Var.k) + "_" + u87Var.f1() + "loop", z).apply();
    }

    public static void n0(jlc jlcVar, u87 u87Var) {
        String str;
        if (u87Var == null) {
            return;
        }
        long B0 = u87.B0(u87Var.k);
        int f1 = u87Var.f1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (jlcVar == null) {
            edit.remove(B0 + "_" + f1 + "q2");
        } else {
            String str2 = B0 + "_" + f1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(jlcVar.b);
            sb.append("x");
            sb.append(jlcVar.c);
            if (jlcVar.a) {
                str = "s";
            } else {
                str = "";
            }
            sb.append(str);
            edit.putString(str2, sb.toString());
        }
        edit.apply();
    }

    public final void A0(float f) {
        u84 u84Var = this.d;
        if (u84Var != null) {
            u84Var.R(f);
        }
        u84 u84Var2 = this.e;
        if (u84Var2 != null) {
            u84Var2.R(f);
        }
    }

    public final void B0(wq3 wq3Var) {
        this.b = wq3Var;
        u84 u84Var = this.d;
        if (wq3Var != null) {
            u84Var.s0 = new gg2(wq3Var, (byte) 7);
        } else {
            u84Var.s0 = null;
        }
    }

    @Override
    public final void F(g84 g84Var) {
        pl.e3(new cac(this, g84Var, (byte) 19));
    }

    @Override
    public final void H(int r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mlc.H(int, boolean):void");
    }

    public final void I() {
        int i;
        int i2;
        oe3 oe3Var;
        int i3;
        HashMap hashMap = new HashMap();
        hashMap.put(ol8.c.a, 144179200);
        ag0 ag0Var = new ag0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        ee3.a(i2, 0, "bufferForPlaybackMs", "0");
        ee3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        ee3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        ee3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        ee3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        ee3.a(0, 0, "backBufferDurationMs", "0");
        ee3 ee3Var = new ee3(ag0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        if (this.d == null) {
            if (this.L != null) {
                oe3Var = new hlc(this, a.b);
            } else {
                oe3Var = new oe3(a.b);
            }
            oe3Var.c = true;
            h84 h84Var = new h84(a.b);
            v2f.p(!h84Var.A);
            h84Var.c = new he3(oe3Var, (byte) 3);
            mf3 mf3Var = this.f;
            v2f.p(!h84Var.A);
            mf3Var.getClass();
            h84Var.e = new he3(mf3Var, (byte) 2);
            h84Var.b(ee3Var);
            v2f.p(!h84Var.A);
            h84Var.C = false;
            u84 a = h84Var.a();
            this.d = a;
            a.i0(new o00(3, 0, 1, 1, false, 0, true), false);
            ec3 ec3Var = this.d.s;
            ec3Var.getClass();
            ec3Var.f.a(this);
            this.d.m.a(this);
            this.d.t0.add(this);
            TextureView textureView = this.n;
            if (textureView != null) {
                this.d.s1(textureView);
            } else {
                Surface surface = this.s;
                if (surface != null) {
                    this.d.r1(surface);
                } else {
                    SurfaceView surfaceView = this.r;
                    if (surfaceView != null) {
                        u84 u84Var = this.d;
                        u84Var.y1();
                        u84Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            u84 u84Var2 = this.d;
            if (this.X) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            u84Var2.n0(i3);
        }
        if (this.y && this.e == null) {
            h84 h84Var2 = new h84(a.b);
            mf3 mf3Var2 = this.f;
            v2f.p(!h84Var2.A);
            mf3Var2.getClass();
            h84Var2.e = new he3(mf3Var2, (byte) 2);
            h84Var2.b(ee3Var);
            v2f.p(!h84Var2.A);
            h84Var2.C = false;
            u84 a2 = h84Var2.a();
            this.e = a2;
            a2.i0(new o00(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new z30(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final long N() {
        u84 u84Var = this.d;
        if (u84Var != null) {
            if (this.w) {
                return u84Var.b0();
            }
            return u84Var.getDuration();
        }
        return 0L;
    }

    public final gj2 Q(String str, String str2, String str3) {
        String str4;
        String str5 = "video/mp4";
        if (this.O == null) {
            if (this.S == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.S.getQueryParameter("mime");
            if (!TextUtils.isEmpty(queryParameter)) {
                str5 = queryParameter;
            }
            ej2 ej2Var = new ej2(str5, this.S, concat);
            ej2Var.e = str2;
            ej2Var.f = str3;
            return new gj2(new fj2(ej2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((jlc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                llc llcVar = (llc) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(llcVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = llcVar.g;
                if (document != null) {
                    str4 = document.mime_type;
                } else {
                    str4 = null;
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                ej2 ej2Var2 = new ej2(str4, llcVar.d, sb2);
                ej2Var2.e = str2;
                ej2Var2.f = str3;
                int i4 = llcVar.i;
                int i5 = llcVar.j;
                ej2Var2.a = i4;
                ej2Var2.b = i5;
                arrayList.add(new fj2(ej2Var2));
                size = i3;
            }
        }
        return new gj2(arrayList);
    }

    public final TLRPC.Document R() {
        ArrayList arrayList;
        llc llcVar;
        TLRPC.Document document;
        u84 u84Var = this.d;
        if (u84Var != null) {
            if (!this.g0 && (llcVar = this.Q) != null && (document = llcVar.g) != null) {
                return document;
            }
            u84Var.y1();
            er4 er4Var = u84Var.S;
            if (er4Var != null && er4Var.p != 0 && (arrayList = this.O) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ArrayList arrayList2 = ((jlc) obj).d;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        llc llcVar2 = (llc) obj2;
                        if (llcVar2.c == er4Var.p) {
                            return llcVar2.g;
                        }
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final long S() {
        long j = this.i0;
        if (j != -9223372036854775807L) {
            return j;
        }
        u84 u84Var = this.d;
        if (u84Var != null) {
            return u84Var.k();
        }
        return 0L;
    }

    public final int T() {
        if (this.f0 == -1) {
            try {
                if (this.e0) {
                    for (int i = 0; i < Y(); i++) {
                        if (Z(i).a) {
                            return i;
                        }
                    }
                }
                u84 u84Var = this.d;
                if (u84Var != null) {
                    u84Var.y1();
                    er4 er4Var = u84Var.S;
                    if (er4Var != null) {
                        for (int i2 = 0; i2 < Y(); i2++) {
                            jlc Z = Z(i2);
                            if (!Z.a && er4Var.A == Z.b && er4Var.B == Z.c && er4Var.k == ((int) Math.floor(((llc) Z.d.get(0)).l * 8.0d))) {
                                return i2;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                ve4.g(e, true);
                return -1;
            }
        }
        return this.f0;
    }

    public final long U() {
        long j = this.h0;
        if (j != -9223372036854775807L) {
            return j;
        }
        u84 u84Var = this.d;
        if (u84Var != null) {
            return u84Var.getDuration();
        }
        return 0L;
    }

    public final vdb V(vdb vdbVar) {
        vdb vdbVar2 = vdbVar;
        if (vdbVar == null) {
            vdbVar2 = new Object();
        }
        try {
            u84 u84Var = this.d;
            u84Var.y1();
            MediaFormat mediaFormat = ((qq6) u84Var.g[0]).e0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    vdbVar2.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    vdbVar2.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return vdbVar2;
    }

    public final jlc W(Boolean bool) {
        jlc jlcVar = null;
        for (int i = 0; i < Y(); i++) {
            jlc Z = Z(i);
            if (Z.a == bool.booleanValue() && (jlcVar == null || jlcVar.b * jlcVar.c < Z.b * Z.c)) {
                jlcVar = Z;
            }
        }
        return jlcVar;
    }

    public final int Y() {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final jlc Z(int i) {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return W(Boolean.FALSE);
        }
        if (i >= 0 && i < arrayList.size()) {
            return (jlc) this.O.get(i);
        }
        return W(Boolean.FALSE);
    }

    @Override
    public final void a(imc imcVar) {
        if (!Objects.equals(imcVar, imc.d)) {
            this.K.onVideoSizeChanged(imcVar.a, imcVar.b, 0, imcVar.c);
        }
    }

    public final boolean c0() {
        if (!this.y || !this.J) {
            u84 u84Var = this.d;
            if (u84Var != null && u84Var.s()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final Uri d0(ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder("#EXTM3U\n#EXT-X-VERSION:6\n#EXT-X-INDEPENDENT-SEGMENTS\n\n");
        this.R = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList3 = ((jlc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                llc llcVar = (llc) obj2;
                long j = llcVar.c;
                Uri uri = llcVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(llcVar.e, llcVar.f);
                if (llcVar.f != null) {
                    this.R.add(llcVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(llcVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(llcVar.i);
                    sb2.append("x");
                    sb2.append(llcVar.j);
                    String str2 = llcVar.m;
                    if (str2 == null) {
                        str = null;
                    } else {
                        char c = 65535;
                        switch (str2.hashCode()) {
                            case 96924:
                                if (str2.equals("av1")) {
                                    c = 0;
                                    break;
                                }
                                break;
                            case 96974:
                                if (str2.equals("avc")) {
                                    c = 1;
                                    break;
                                }
                                break;
                            case 116926:
                                if (str2.equals("vp8")) {
                                    c = 2;
                                    break;
                                }
                                break;
                            case 116927:
                                if (str2.equals("vp9")) {
                                    c = 3;
                                    break;
                                }
                                break;
                            case 3004662:
                                if (str2.equals("av01")) {
                                    c = 4;
                                    break;
                                }
                                break;
                            case 3148040:
                                if (str2.equals("h264")) {
                                    c = 5;
                                    break;
                                }
                                break;
                            case 3148041:
                                if (str2.equals("h265")) {
                                    c = 6;
                                    break;
                                }
                                break;
                            case 3199082:
                                if (str2.equals("hevc")) {
                                    c = 7;
                                    break;
                                }
                                break;
                        }
                        switch (c) {
                            case 0:
                            case 4:
                                str = "video/av01";
                                break;
                            case 1:
                            case 5:
                                str = "video/avc";
                                break;
                            case 2:
                                str = "video/x-vnd.on2.vp8";
                                break;
                            case 3:
                                str = "video/x-vnd.on2.vp9";
                                break;
                            case 6:
                            case 7:
                                str = "video/hevc";
                                break;
                            default:
                                str = "video/".concat(str2);
                                break;
                        }
                    }
                    if (str != null) {
                        op8.z(",MIME=\"", str, "\"", sb2);
                    }
                    if (llcVar.b() && llcVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(llcVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(llcVar.a);
                    sb2.append("\"\n");
                    if (llcVar.c()) {
                        sb2.append(llcVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(llcVar.e);
                        sb2.append("\n\n");
                    }
                    arrayList2.add(sb2.toString());
                    z = true;
                }
            }
        }
        if (!z) {
            return null;
        }
        Collections.reverse(arrayList2);
        sb.append(TextUtils.join("", arrayList2));
        return Uri.parse("data:application/x-mpegurl;base64," + Base64.encodeToString(sb.toString().getBytes(), 2));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.K4 && ((mlc) objArr[0]) != this && c0() && !this.E) {
            f0();
        }
    }

    public final qh0 e0(long j, Uri uri, String str) {
        boolean z;
        ww6 ww6Var;
        yw6 yw6Var;
        rt3 rt3Var;
        rt3 rt3Var2;
        vw6 vw6Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        rw6 rw6Var = new rw6();
        uw6 uw6Var = new uw6();
        List list = Collections.EMPTY_LIST;
        is5 is5Var = ks5.b;
        te9 te9Var = te9.e;
        ww6 ww6Var2 = new ww6();
        zw6 zw6Var = zw6.d;
        if (uw6Var.b != null && uw6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        v2f.p(z);
        if (uri != null) {
            if (uw6Var.a != null) {
                vw6Var = new vw6(uw6Var);
            } else {
                vw6Var = null;
            }
            ww6Var = ww6Var2;
            yw6Var = new yw6(uri, null, vw6Var, null, list, null, te9Var, -9223372036854775807L);
        } else {
            ww6Var = ww6Var2;
            yw6Var = null;
        }
        dx6 dx6Var = new dx6("", new sw6(rw6Var), yw6Var, new xw6(ww6Var), lx6.M, zw6Var);
        if (j != 0) {
            i12 i12Var = new i12(this, j, (byte) 14);
            i48 i48Var = new i48(new dd3(), (byte) 21);
            Object obj = new Object();
            qdf qdfVar = new qdf((byte) 17);
            dx6Var.b.getClass();
            dx6Var.b.getClass();
            vw6 vw6Var2 = dx6Var.b.c;
            if (vw6Var2 == null) {
                rt3Var2 = rt3.u;
            } else {
                synchronized (obj) {
                    if (!vw6Var2.equals(null)) {
                        rt3Var = p17.A(vw6Var2);
                    } else {
                        rt3Var = null;
                    }
                    rt3Var.getClass();
                }
                rt3Var2 = rt3Var;
            }
            return new o19(dx6Var, i12Var, i48Var, rt3Var2, qdfVar, 1048576, null);
        }
        str.getClass();
        if (!str.equals("hls")) {
            if (!str.equals("dash")) {
                n19 n19Var = this.b0;
                if (n19Var == null) {
                    n19Var = new n19(extendedDefaultDataSourceFactory, new dd3());
                    this.b0 = n19Var;
                }
                return n19Var.d(dx6Var);
            }
            DashMediaSource$Factory dashMediaSource$Factory = this.Z;
            DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
            if (dashMediaSource$Factory == null) {
                ?? r1 = new s37(extendedDefaultDataSourceFactory) {
                    public final bj2 a;
                    public final f93 b;
                    public final p17 c;
                    public final xk7 d;
                    public final qdf e;
                    public final short f;
                    public final int g;

                    {
                        bj2 bj2Var = new bj2(extendedDefaultDataSourceFactory);
                        this.a = bj2Var;
                        this.b = extendedDefaultDataSourceFactory;
                        this.c = new p17();
                        this.e = new qdf((byte) 17);
                        this.f = (short) 30000;
                        this.g = 5000000;
                        this.d = new xk7((byte) 17);
                        ((m41) bj2Var.c).b = true;
                    }

                    @Override
                    public final s37 a() {
                        ((m41) this.a.c).b = true;
                        return this;
                    }

                    @Override
                    public final s37 b() {
                        Object obj2 = this.a.c;
                        return this;
                    }

                    @Override
                    public final s37 c(lpf lpfVar) {
                        ((m41) this.a.c).c = lpfVar;
                        return this;
                    }

                    @Override
                    public final qh0 d(dx6 dx6Var2) {
                        h38 h38Var;
                        dx6Var2.b.getClass();
                        h38 b83Var = new b83();
                        List list2 = dx6Var2.b.e;
                        if (!list2.isEmpty()) {
                            h38Var = new o17(b83Var, list2, false, (byte) 27);
                        } else {
                            h38Var = b83Var;
                        }
                        return new i83(dx6Var2, this.b, h38Var, this.a, this.d, this.c.H(dx6Var2), this.e, this.f, this.g);
                    }
                };
                this.Z = r1;
                dashMediaSource$Factory2 = r1;
            }
            return dashMediaSource$Factory2.d(dx6Var);
        }
        HlsMediaSource$Factory hlsMediaSource$Factory = this.a0;
        HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
        if (hlsMediaSource$Factory == null) {
            ?? r12 = new s37(extendedDefaultDataSourceFactory) {
                public final vu2 a;
                public id3 b;
                public lpf c;
                public final p17 i = new p17();
                public final qaf f = new qaf((byte) 17);
                public final dc3 g = md3.N;
                public final qdf j = new qdf((byte) 17);
                public final xk7 h = new xk7((byte) 17);
                public final boolean l = true;
                public final long m = -9223372036854775807L;
                public final boolean k = true;
                public byte e = 3;
                public boolean d = true;

                {
                    this.a = new vu2(extendedDefaultDataSourceFactory);
                }

                @Override
                public final s37 a() {
                    this.d = true;
                    return this;
                }

                @Override
                public final s37 b() {
                    this.e = (byte) 3;
                    return this;
                }

                @Override
                public final s37 c(lpf lpfVar) {
                    this.c = lpfVar;
                    return this;
                }

                @Override
                public final cl5 d(dx6 dx6Var2) {
                    dx6Var2.b.getClass();
                    id3 id3Var = this.b;
                    id3 id3Var2 = id3Var;
                    if (id3Var == null) {
                        ?? obj2 = new Object();
                        obj2.c = new lpf((byte) 17);
                        obj2.b = (byte) 3;
                        this.b = obj2;
                        id3Var2 = obj2;
                    }
                    id3 id3Var3 = id3Var2;
                    lpf lpfVar = this.c;
                    if (lpfVar != null) {
                        id3Var3.c = lpfVar;
                    }
                    id3Var3.a = this.d;
                    id3Var3.b = this.e;
                    List list2 = dx6Var2.b.e;
                    boolean isEmpty = list2.isEmpty();
                    jl5 jl5Var = this.f;
                    if (!isEmpty) {
                        jl5Var = new bj2(jl5Var, list2, (byte) 29);
                    }
                    rt3 H = this.i.H(dx6Var2);
                    this.g.getClass();
                    vu2 vu2Var = this.a;
                    qdf qdfVar2 = this.j;
                    return new cl5(dx6Var2, vu2Var, id3Var3, this.h, H, qdfVar2, new md3(vu2Var, qdfVar2, jl5Var), this.m, this.k, this.l ? 1 : 0);
                }
            };
            this.a0 = r12;
            hlsMediaSource$Factory2 = r12;
        }
        return hlsMediaSource$Factory2.d(dx6Var);
    }

    public void f0() {
        this.J = false;
        u84 u84Var = this.d;
        if (u84Var != null) {
            u84Var.V(false);
        }
        u84 u84Var2 = this.e;
        if (u84Var2 != null) {
            u84Var2.V(false);
        }
        if (this.L != null) {
            this.c0.removeCallbacksAndMessages(null);
            this.L.t(false, null);
        }
    }

    public void g0() {
        this.J = true;
        if (this.y && (!this.I || !this.H)) {
            u84 u84Var = this.d;
            if (u84Var != null) {
                u84Var.V(false);
            }
            u84 u84Var2 = this.e;
            if (u84Var2 != null) {
                u84Var2.V(false);
                return;
            }
            return;
        }
        u84 u84Var3 = this.d;
        if (u84Var3 != null) {
            u84Var3.V(true);
        }
        u84 u84Var4 = this.e;
        if (u84Var4 != null) {
            u84Var4.V(true);
        }
    }

    public final void h0(long j, Uri uri, String str) {
        String str2 = null;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.S = uri;
        this.U = str;
        this.T = null;
        this.V = null;
        boolean z = false;
        this.W = false;
        this.e0 = false;
        this.g0 = false;
        this.H = false;
        this.y = false;
        this.G = uri;
        if (uri != null) {
            str2 = uri.getScheme();
        }
        if (str2 != null && !str2.startsWith("file")) {
            z = true;
        }
        this.w = z;
        I();
        this.d.n1(e0(j, uri, str), true);
        this.d.a();
    }

    public final void i0(Uri uri, String str) {
        h0(0L, uri, str);
    }

    public final void j0(ArrayList arrayList, jlc jlcVar) {
        int i;
        ArrayList arrayList2;
        this.O = arrayList;
        this.P = jlcVar;
        this.Q = null;
        this.S = null;
        this.U = "hls";
        this.T = null;
        this.V = null;
        this.W = false;
        this.e0 = false;
        this.H = false;
        this.y = false;
        this.G = null;
        this.w = true;
        I();
        this.g0 = false;
        if (jlcVar != null && (arrayList2 = this.O) != null) {
            i = arrayList2.indexOf(jlcVar);
        } else {
            i = -1;
        }
        this.f0 = i;
        v0(true, jlcVar);
        if (this.e0) {
            this.f0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        fm6 fm6Var = null;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.S = uri;
        this.T = uri2;
        this.U = str;
        this.V = str2;
        this.W = true;
        this.g0 = false;
        this.y = true;
        this.I = false;
        this.H = false;
        I();
        fm6 fm6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            fm6 fm6Var3 = new fm6(e0(0L, uri3, str3));
            if (i == 0) {
                fm6Var = fm6Var3;
            } else {
                fm6Var2 = fm6Var3;
            }
        }
        this.d.n1(fm6Var, true);
        this.d.a();
        this.e.n1(fm6Var2, true);
        this.e.a();
        m0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        m0.remove(Integer.valueOf(this.a));
        u84 u84Var = this.d;
        if (u84Var != null) {
            u84Var.g1();
            this.d = null;
        }
        u84 u84Var2 = this.e;
        if (u84Var2 != null) {
            u84Var2.g1();
            this.e = null;
        }
        if (this.Y) {
            es7.e().n(this, es7.K4);
        }
    }

    @Override
    public final void m(a8c a8cVar) {
        ze8 ze8Var = this.j0;
        if (ze8Var != null) {
            pl.e3(ze8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override
    public final void onRenderedFirstFrame(ck ckVar) {
        this.i0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        klc klcVar = this.K;
        if (klcVar != null) {
            klcVar.onRenderedFirstFrame(ckVar);
        }
    }

    @Override
    public final void onSeekStarted(ck ckVar) {
        klc klcVar = this.K;
        if (klcVar != null) {
            klcVar.onSeekStarted(ckVar);
        }
    }

    public final void p0(long j, boolean z) {
        l4a l4aVar;
        u84 u84Var = this.d;
        if (u84Var != null) {
            if (z) {
                l4aVar = l4a.d;
            } else {
                l4aVar = l4a.c;
            }
            u84Var.p1(l4aVar);
            this.d.k1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        l4a l4aVar;
        if (this.d != null) {
            if (runnable != null) {
                this.k0.add(runnable);
            }
            u84 u84Var = this.d;
            if (z) {
                l4aVar = l4a.d;
            } else {
                l4aVar = l4a.c;
            }
            u84Var.p1(l4aVar);
            this.d.k1(j);
        }
    }

    public final void r0(boolean z) {
        int i;
        if (this.X != z) {
            this.X = z;
            u84 u84Var = this.d;
            if (u84Var != null) {
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                u84Var.n0(i);
            }
        }
    }

    public final void s0(boolean z) {
        float f;
        u84 u84Var = this.d;
        float f2 = 1.0f;
        if (u84Var != null) {
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            u84Var.R(f);
        }
        u84 u84Var2 = this.e;
        if (u84Var2 != null) {
            if (z) {
                f2 = 0.0f;
            }
            u84Var2.R(f2);
        }
    }

    public void t0(boolean z) {
        this.J = z;
        if (z && this.y && (!this.I || !this.H)) {
            u84 u84Var = this.d;
            if (u84Var != null) {
                u84Var.V(false);
            }
            u84 u84Var2 = this.e;
            if (u84Var2 != null) {
                u84Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        u84 u84Var3 = this.d;
        if (u84Var3 != null) {
            u84Var3.V(z);
        }
        u84 u84Var4 = this.e;
        if (u84Var4 != null) {
            u84Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            u84 u84Var = this.d;
            if (u84Var != null) {
                float f2 = 1.0f;
                if (f > 1.0f) {
                    f2 = 0.98f;
                }
                u84Var.c(new uk8(f, f2));
            }
        } catch (Exception unused) {
        }
    }

    public final void v0(boolean r21, defpackage.jlc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mlc.v0(boolean, jlc):void");
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        u84 u84Var = this.d;
        if (u84Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            u84Var.i0(new o00(i5, 0, i4, 1, false, 0, true), false);
        }
        u84 u84Var2 = this.e;
        if (u84Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            u84Var2.i0(new o00(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            u84 u84Var = this.d;
            if (u84Var == null) {
                return;
            }
            u84Var.r1(surface);
        }
    }

    @Override
    public final void y(ck ckVar, int i) {
        if (i == 1) {
            klc klcVar = this.K;
            if (klcVar != null) {
                klcVar.onSeekFinished(ckVar);
            }
            ArrayList arrayList = this.k0;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((Runnable) obj).run();
            }
            arrayList.clear();
        }
    }

    public final void y0(SurfaceView surfaceView) {
        SurfaceHolder holder;
        if (this.r != surfaceView) {
            this.r = surfaceView;
            u84 u84Var = this.d;
            if (u84Var == null) {
                return;
            }
            u84Var.y1();
            if (surfaceView == null) {
                holder = null;
            } else {
                holder = surfaceView.getHolder();
            }
            u84Var.Q(holder);
        }
    }

    @Override
    public final void z(d8c d8cVar) {
        ze8 ze8Var = this.j0;
        if (ze8Var != null) {
            pl.e3(ze8Var);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            u84 u84Var = this.d;
            if (u84Var == null) {
                return;
            }
            u84Var.s1(textureView);
        }
    }

    @Override
    public void onRenderedFirstFrame() {
        this.K.onRenderedFirstFrame();
    }

    @Override
    public final void B(lx6 lx6Var) {
    }

    @Override
    public final void C(lx6 lx6Var) {
    }

    @Override
    public final void E(g84 g84Var) {
    }

    @Override
    public final void G(te9 te9Var) {
    }

    @Override
    public final void J(uk8 uk8Var) {
    }

    @Override
    public final void K(fl8 fl8Var) {
    }

    @Override
    public final void L(ak7 ak7Var) {
    }

    @Override
    public final void P(boolean z) {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void c(gl8 gl8Var) {
    }

    @Override
    public final void d(boolean z) {
    }

    @Override
    public final void e(int i) {
    }

    @Override
    public final void f(int i) {
    }

    @Override
    public final void g(int i) {
    }

    @Override
    public final void h(hx6 hx6Var) {
    }

    @Override
    public final void i(boolean z) {
    }

    @Override
    public final void j(pb3 pb3Var) {
    }

    @Override
    public final void l(o00 o00Var) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void q(float f) {
    }

    @Override
    public final void s(imc imcVar) {
    }

    @Override
    public final void t(int i) {
    }

    @Override
    public final void u(g84 g84Var) {
    }

    @Override
    public final void v(boolean z) {
    }

    @Override
    public final void x(n63 n63Var) {
    }

    @Override
    public final void D(wxb wxbVar, int i) {
    }

    @Override
    public final void M(int i, int i2) {
    }

    @Override
    public final void k(u84 u84Var, o17 o17Var) {
    }

    @Override
    public final void p(int i, boolean z) {
    }

    @Override
    public final void r(int i, dx6 dx6Var) {
    }

    @Override
    public final void w(ck ckVar, hx6 hx6Var) {
    }

    @Override
    public final void A(int i, il8 il8Var, il8 il8Var2) {
    }

    @Override
    public final void n(ck ckVar, int i, long j) {
    }

    public mlc() {
        this(true, false);
    }
}
