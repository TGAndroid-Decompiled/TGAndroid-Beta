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
public class okc implements pk8, gkc, uj, jr7 {
    public static int l0;
    public static final HashSet m0 = new HashSet();
    public static HashMap n0;
    public boolean E;
    public boolean F;
    public Uri G;
    public boolean H;
    public boolean I;
    public boolean J;
    public mkc K;
    public ikc L;
    public int M;
    public boolean N;
    public ArrayList O;
    public lkc P;
    public nkc Q;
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
    public bq3 b;
    public v09 b0;
    public boolean c;
    public final Handler c0;
    public z74 d;
    public final boolean d0;
    public z74 e;
    public boolean e0;
    public final se3 f;
    public int f0;
    public boolean g0;
    public final ExtendedDefaultDataSourceFactory h;
    public long h0;
    public long i0;
    public ie8 j0;
    public final ArrayList k0;
    public TextureView n;
    public SurfaceView r;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public okc(boolean z, boolean z2) {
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
        se3 se3Var = new se3(a.b, new wff((byte) 13));
        this.f = se3Var;
        if (z2) {
            ne3 ne3Var = se3Var.f;
            ne3Var.getClass();
            me3 me3Var = new me3(ne3Var);
            me3Var.I.add(1);
            se3Var.m(new ne3(me3Var));
        }
        this.M = 1;
        this.Y = z;
        if (z) {
            nr7.e().a(this, nr7.K4);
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
                        ae4.g(e, true);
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
            if (!fg7.e1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && cq6.i(codecInfoAt, concat)) {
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

    public static nkc O(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ArrayList arrayList2 = ((lkc) obj).d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    nkc nkcVar = (nkc) obj2;
                    if (nkcVar.b()) {
                        return nkcVar;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        lkc lkcVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!fg7.s1(i).l4.b3.f && arrayList != null) {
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
                    ae4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    nkc d = nkc.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                ae4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            nkc nkcVar = (nkc) arrayList3.get(i5);
            String str2 = nkcVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(nkcVar.m) && !"hevc".equals(nkcVar.m) && !"h265".equals(nkcVar.m) && !"vp9".equals(nkcVar.m)) || C0(nkcVar.m))) {
                arrayList4.add(nkcVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList5.get(i6);
            i6++;
            nkc nkcVar2 = (nkc) obj;
            if (nkcVar2.b) {
                arrayList6.add(new lkc(nkcVar2));
            } else {
                int size2 = arrayList6.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size2) {
                        Object obj2 = arrayList6.get(i7);
                        i7++;
                        lkcVar = (lkc) obj2;
                        if (!lkcVar.a && lkcVar.b == nkcVar2.i && lkcVar.c == nkcVar2.j) {
                            break;
                        }
                    } else {
                        lkcVar = null;
                        break;
                    }
                }
                if (lkcVar != null && !vja.N0) {
                    lkcVar.d.add(nkcVar2);
                } else {
                    arrayList6.add(new lkc(nkcVar2));
                }
            }
        }
        return arrayList6;
    }

    public static nkc a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((lkc) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                nkc nkcVar = (nkc) obj2;
                if (nkcVar.b && nkcVar.b()) {
                    return nkcVar;
                }
            }
        }
        int size3 = arrayList.size();
        nkc nkcVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((lkc) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                nkc nkcVar3 = (nkc) obj4;
                if (!nkcVar3.b && C0(nkcVar3.m) && (nkcVar2 == null || (i = nkcVar3.i * nkcVar3.j) > (i2 = nkcVar2.i * nkcVar2.j) || (i == i2 && nkcVar3.l < nkcVar2.l))) {
                    nkcVar2 = nkcVar3;
                }
            }
        }
        if (nkcVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((lkc) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    nkc nkcVar4 = (nkc) obj6;
                    if (nkcVar2 == null || nkcVar2.i * nkcVar2.j > nkcVar4.i * nkcVar4.j || nkcVar4.l < nkcVar2.l) {
                        nkcVar2 = nkcVar4;
                    }
                }
            }
        }
        return nkcVar2;
    }

    public static nkc b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((lkc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                nkc nkcVar = (nkc) obj2;
                if (nkcVar.b()) {
                    return nkcVar;
                }
            }
        }
        int size3 = arrayList.size();
        nkc nkcVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((lkc) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                nkc nkcVar3 = (nkc) obj4;
                if (!nkcVar3.b && (nkcVar2 == null || nkcVar2.i * nkcVar2.j > nkcVar3.i * nkcVar3.j || nkcVar3.l < nkcVar2.l)) {
                    if (nkcVar3.i <= 900 && nkcVar3.j <= 900) {
                        nkcVar2 = nkcVar3;
                    }
                }
            }
        }
        if (nkcVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((lkc) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    nkc nkcVar4 = (nkc) obj6;
                    if (nkcVar2 == null || nkcVar2.i * nkcVar2.j > nkcVar4.i * nkcVar4.j || nkcVar4.l < nkcVar2.l) {
                        nkcVar2 = nkcVar4;
                    }
                }
            }
        }
        return nkcVar2;
    }

    public static void m0(a87 a87Var, boolean z) {
        if (a87Var == null) {
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("media_saved_pos", 0);
        sharedPreferences.edit().putBoolean(a87.B0(a87Var.k) + "_" + a87Var.e1() + "loop", z).apply();
    }

    public static void n0(lkc lkcVar, a87 a87Var) {
        String str;
        if (a87Var == null) {
            return;
        }
        long B0 = a87.B0(a87Var.k);
        int e1 = a87Var.e1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (lkcVar == null) {
            edit.remove(B0 + "_" + e1 + "q2");
        } else {
            String str2 = B0 + "_" + e1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(lkcVar.b);
            sb.append("x");
            sb.append(lkcVar.c);
            if (lkcVar.a) {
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
        z74 z74Var = this.d;
        if (z74Var != null) {
            z74Var.R(f);
        }
        z74 z74Var2 = this.e;
        if (z74Var2 != null) {
            z74Var2.R(f);
        }
    }

    public final void B0(bq3 bq3Var) {
        this.b = bq3Var;
        z74 z74Var = this.d;
        if (bq3Var != null) {
            z74Var.s0 = new sf2(bq3Var, (byte) 7);
        } else {
            z74Var.s0 = null;
        }
    }

    @Override
    public final void F(l74 l74Var) {
        gl.d3(new xbc(this, l74Var, (byte) 18));
    }

    @Override
    public final void H(int r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.okc.H(int, boolean):void");
    }

    public final void I() {
        int i;
        int i2;
        ud3 ud3Var;
        int i3;
        HashMap hashMap = new HashMap();
        hashMap.put(wk8.c.a, 144179200);
        mf0 mf0Var = new mf0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        kd3.a(i2, 0, "bufferForPlaybackMs", "0");
        kd3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        kd3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        kd3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        kd3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        kd3.a(0, 0, "backBufferDurationMs", "0");
        kd3 kd3Var = new kd3(mf0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        if (this.d == null) {
            if (this.L != null) {
                ud3Var = new jkc(this, a.b);
            } else {
                ud3Var = new ud3(a.b);
            }
            ud3Var.c = true;
            m74 m74Var = new m74(a.b);
            x1f.p(!m74Var.A);
            m74Var.c = new nd3(ud3Var, (byte) 3);
            se3 se3Var = this.f;
            x1f.p(!m74Var.A);
            se3Var.getClass();
            m74Var.e = new nd3(se3Var, (byte) 2);
            m74Var.b(kd3Var);
            z74 a = m74Var.a();
            this.d = a;
            a.i0(new a00(3, 0, 1, 1, false, 0, true), false);
            kb3 kb3Var = this.d.s;
            kb3Var.getClass();
            kb3Var.f.a(this);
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
                        z74 z74Var = this.d;
                        z74Var.y1();
                        z74Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            z74 z74Var2 = this.d;
            if (this.X) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            z74Var2.n0(i3);
        }
        if (this.y && this.e == null) {
            m74 m74Var2 = new m74(a.b);
            se3 se3Var2 = this.f;
            x1f.p(!m74Var2.A);
            se3Var2.getClass();
            m74Var2.e = new nd3(se3Var2, (byte) 2);
            m74Var2.b(kd3Var);
            z74 a2 = m74Var2.a();
            this.e = a2;
            a2.i0(new a00(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new l30(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final long N() {
        z74 z74Var = this.d;
        if (z74Var != null) {
            if (this.w) {
                return z74Var.b0();
            }
            return z74Var.getDuration();
        }
        return 0L;
    }

    public final si2 Q(String str, String str2, String str3) {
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
            qi2 qi2Var = new qi2(str5, this.S, concat);
            qi2Var.e = str2;
            qi2Var.f = str3;
            return new si2(new ri2(qi2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((lkc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                nkc nkcVar = (nkc) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(nkcVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = nkcVar.g;
                if (document != null) {
                    str4 = document.mime_type;
                } else {
                    str4 = null;
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                qi2 qi2Var2 = new qi2(str4, nkcVar.d, sb2);
                qi2Var2.e = str2;
                qi2Var2.f = str3;
                int i4 = nkcVar.i;
                int i5 = nkcVar.j;
                qi2Var2.a = i4;
                qi2Var2.b = i5;
                arrayList.add(new ri2(qi2Var2));
                size = i3;
            }
        }
        return new si2(arrayList);
    }

    public final TLRPC.Document R() {
        ArrayList arrayList;
        nkc nkcVar;
        TLRPC.Document document;
        z74 z74Var = this.d;
        if (z74Var != null) {
            if (!this.g0 && (nkcVar = this.Q) != null && (document = nkcVar.g) != null) {
                return document;
            }
            z74Var.y1();
            kq4 kq4Var = z74Var.S;
            if (kq4Var != null && kq4Var.p != 0 && (arrayList = this.O) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ArrayList arrayList2 = ((lkc) obj).d;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        nkc nkcVar2 = (nkc) obj2;
                        if (nkcVar2.c == kq4Var.p) {
                            return nkcVar2.g;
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
        z74 z74Var = this.d;
        if (z74Var != null) {
            return z74Var.k();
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
                z74 z74Var = this.d;
                if (z74Var != null) {
                    z74Var.y1();
                    kq4 kq4Var = z74Var.S;
                    if (kq4Var != null) {
                        for (int i2 = 0; i2 < Y(); i2++) {
                            lkc Z = Z(i2);
                            if (!Z.a && kq4Var.A == Z.b && kq4Var.B == Z.c && kq4Var.k == ((int) Math.floor(((nkc) Z.d.get(0)).l * 8.0d))) {
                                return i2;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                ae4.g(e, true);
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
        z74 z74Var = this.d;
        if (z74Var != null) {
            return z74Var.getDuration();
        }
        return 0L;
    }

    public final bdb V(bdb bdbVar) {
        bdb bdbVar2 = bdbVar;
        if (bdbVar == null) {
            bdbVar2 = new Object();
        }
        try {
            z74 z74Var = this.d;
            z74Var.y1();
            MediaFormat mediaFormat = ((wp6) z74Var.g[0]).e0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    bdbVar2.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    bdbVar2.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return bdbVar2;
    }

    public final lkc W(Boolean bool) {
        lkc lkcVar = null;
        for (int i = 0; i < Y(); i++) {
            lkc Z = Z(i);
            if (Z.a == bool.booleanValue() && (lkcVar == null || lkcVar.b * lkcVar.c < Z.b * Z.c)) {
                lkcVar = Z;
            }
        }
        return lkcVar;
    }

    public final int Y() {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final lkc Z(int i) {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return W(Boolean.FALSE);
        }
        if (i >= 0 && i < arrayList.size()) {
            return (lkc) this.O.get(i);
        }
        return W(Boolean.FALSE);
    }

    @Override
    public final void a(klc klcVar) {
        if (!Objects.equals(klcVar, klc.d)) {
            this.K.onVideoSizeChanged(klcVar.a, klcVar.b, 0, klcVar.c);
        }
    }

    public final boolean c0() {
        if (!this.y || !this.J) {
            z74 z74Var = this.d;
            if (z74Var != null && z74Var.s()) {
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
            ArrayList arrayList3 = ((lkc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                nkc nkcVar = (nkc) obj2;
                long j = nkcVar.c;
                Uri uri = nkcVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(nkcVar.e, nkcVar.f);
                if (nkcVar.f != null) {
                    this.R.add(nkcVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(nkcVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(nkcVar.i);
                    sb2.append("x");
                    sb2.append(nkcVar.j);
                    String str2 = nkcVar.m;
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
                        yo8.z(",MIME=\"", str, "\"", sb2);
                    }
                    if (nkcVar.b() && nkcVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(nkcVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(nkcVar.a);
                    sb2.append("\"\n");
                    if (nkcVar.c()) {
                        sb2.append(nkcVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(nkcVar.e);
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
        if (i == nr7.K4 && ((okc) objArr[0]) != this && c0() && !this.E) {
            f0();
        }
    }

    public final ch0 e0(long j, Uri uri, String str) {
        boolean z;
        cw6 cw6Var;
        ew6 ew6Var;
        xs3 xs3Var;
        xs3 xs3Var2;
        bw6 bw6Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        xv6 xv6Var = new xv6();
        aw6 aw6Var = new aw6();
        List list = Collections.EMPTY_LIST;
        nr5 nr5Var = pr5.b;
        ce9 ce9Var = ce9.e;
        cw6 cw6Var2 = new cw6();
        fw6 fw6Var = fw6.d;
        if (aw6Var.b != null && aw6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        x1f.p(z);
        if (uri != null) {
            if (aw6Var.a != null) {
                bw6Var = new bw6(aw6Var);
            } else {
                bw6Var = null;
            }
            cw6Var = cw6Var2;
            ew6Var = new ew6(uri, null, bw6Var, null, list, null, ce9Var, -9223372036854775807L);
        } else {
            cw6Var = cw6Var2;
            ew6Var = null;
        }
        jw6 jw6Var = new jw6("", new yv6(xv6Var), ew6Var, new dw6(cw6Var), rw6.M, fw6Var);
        if (j != 0) {
            u02 u02Var = new u02(this, j, (byte) 14);
            d38 d38Var = new d38(new jc3(), (byte) 22);
            Object obj = new Object();
            qcf qcfVar = new qcf((byte) 17);
            jw6Var.b.getClass();
            jw6Var.b.getClass();
            bw6 bw6Var2 = jw6Var.b.c;
            if (bw6Var2 == null) {
                xs3Var2 = xs3.u;
            } else {
                synchronized (obj) {
                    if (!bw6Var2.equals(null)) {
                        xs3Var = v07.A(bw6Var2);
                    } else {
                        xs3Var = null;
                    }
                    xs3Var.getClass();
                }
                xs3Var2 = xs3Var;
            }
            return new w09(jw6Var, u02Var, d38Var, xs3Var2, qcfVar, 1048576, null);
        }
        str.getClass();
        if (!str.equals("hls")) {
            if (!str.equals("dash")) {
                v09 v09Var = this.b0;
                if (v09Var == null) {
                    v09Var = new v09(extendedDefaultDataSourceFactory, new jc3());
                    this.b0 = v09Var;
                }
                return v09Var.d(jw6Var);
            }
            DashMediaSource$Factory dashMediaSource$Factory = this.Z;
            DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
            if (dashMediaSource$Factory == null) {
                ?? r1 = new y27(extendedDefaultDataSourceFactory) {
                    public final ni2 a;
                    public final l83 b;
                    public final v07 c;
                    public final dk7 d;
                    public final qcf e;
                    public final short f;
                    public final int g;

                    {
                        ni2 ni2Var = new ni2(extendedDefaultDataSourceFactory);
                        this.a = ni2Var;
                        this.b = extendedDefaultDataSourceFactory;
                        this.c = new v07();
                        this.e = new qcf((byte) 17);
                        this.f = (short) 30000;
                        this.g = 5000000;
                        this.d = new dk7((byte) 17);
                        ((z31) ni2Var.c).b = true;
                    }

                    @Override
                    public final y27 a() {
                        ((z31) this.a.c).b = true;
                        return this;
                    }

                    @Override
                    public final y27 b() {
                        Object obj2 = this.a.c;
                        return this;
                    }

                    @Override
                    public final y27 c(lof lofVar) {
                        ((z31) this.a.c).c = lofVar;
                        return this;
                    }

                    @Override
                    public final ch0 d(jw6 jw6Var2) {
                        q28 q28Var;
                        jw6Var2.b.getClass();
                        q28 h73Var = new h73();
                        List list2 = jw6Var2.b.e;
                        if (!list2.isEmpty()) {
                            q28Var = new u07(h73Var, list2, false, (byte) 27);
                        } else {
                            q28Var = h73Var;
                        }
                        return new o73(jw6Var2, this.b, q28Var, this.a, this.d, this.c.H(jw6Var2), this.e, this.f, this.g);
                    }
                };
                this.Z = r1;
                dashMediaSource$Factory2 = r1;
            }
            return dashMediaSource$Factory2.d(jw6Var);
        }
        HlsMediaSource$Factory hlsMediaSource$Factory = this.a0;
        HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
        if (hlsMediaSource$Factory == null) {
            ?? r12 = new y27(extendedDefaultDataSourceFactory) {
                public final m25 a;
                public oc3 b;
                public lof c;
                public final v07 i = new v07();
                public final q9f f = new q9f((byte) 17);
                public final jb3 g = sc3.N;
                public final qcf j = new qcf((byte) 17);
                public final dk7 h = new dk7((byte) 17);
                public final boolean l = true;
                public final long m = -9223372036854775807L;
                public final boolean k = true;
                public byte e = 3;
                public boolean d = true;

                {
                    this.a = new m25(extendedDefaultDataSourceFactory);
                }

                @Override
                public final y27 a() {
                    this.d = true;
                    return this;
                }

                @Override
                public final y27 b() {
                    this.e = (byte) 3;
                    return this;
                }

                @Override
                public final y27 c(lof lofVar) {
                    this.c = lofVar;
                    return this;
                }

                @Override
                public final hk5 d(jw6 jw6Var2) {
                    jw6Var2.b.getClass();
                    oc3 oc3Var = this.b;
                    oc3 oc3Var2 = oc3Var;
                    if (oc3Var == null) {
                        ?? obj2 = new Object();
                        obj2.c = new lof((byte) 17);
                        obj2.b = (byte) 3;
                        this.b = obj2;
                        oc3Var2 = obj2;
                    }
                    oc3 oc3Var3 = oc3Var2;
                    lof lofVar = this.c;
                    if (lofVar != null) {
                        oc3Var3.c = lofVar;
                    }
                    oc3Var3.a = this.d;
                    oc3Var3.b = this.e;
                    List list2 = jw6Var2.b.e;
                    boolean isEmpty = list2.isEmpty();
                    ok5 ok5Var = this.f;
                    if (!isEmpty) {
                        ok5Var = new ni2(ok5Var, list2, (byte) 29);
                    }
                    xs3 H = this.i.H(jw6Var2);
                    this.g.getClass();
                    m25 m25Var = this.a;
                    qcf qcfVar2 = this.j;
                    return new hk5(jw6Var2, m25Var, oc3Var3, this.h, H, qcfVar2, new sc3(m25Var, qcfVar2, ok5Var), this.m, this.k, this.l ? 1 : 0);
                }
            };
            this.a0 = r12;
            hlsMediaSource$Factory2 = r12;
        }
        return hlsMediaSource$Factory2.d(jw6Var);
    }

    public void f0() {
        this.J = false;
        z74 z74Var = this.d;
        if (z74Var != null) {
            z74Var.V(false);
        }
        z74 z74Var2 = this.e;
        if (z74Var2 != null) {
            z74Var2.V(false);
        }
        if (this.L != null) {
            this.c0.removeCallbacksAndMessages(null);
            this.L.s(false, null);
        }
    }

    public void g0() {
        this.J = true;
        if (this.y && (!this.I || !this.H)) {
            z74 z74Var = this.d;
            if (z74Var != null) {
                z74Var.V(false);
            }
            z74 z74Var2 = this.e;
            if (z74Var2 != null) {
                z74Var2.V(false);
                return;
            }
            return;
        }
        z74 z74Var3 = this.d;
        if (z74Var3 != null) {
            z74Var3.V(true);
        }
        z74 z74Var4 = this.e;
        if (z74Var4 != null) {
            z74Var4.V(true);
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

    public final void j0(ArrayList arrayList, lkc lkcVar) {
        int i;
        ArrayList arrayList2;
        this.O = arrayList;
        this.P = lkcVar;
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
        if (lkcVar != null && (arrayList2 = this.O) != null) {
            i = arrayList2.indexOf(lkcVar);
        } else {
            i = -1;
        }
        this.f0 = i;
        v0(true, lkcVar);
        if (this.e0) {
            this.f0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        kl6 kl6Var = null;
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
        kl6 kl6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            kl6 kl6Var3 = new kl6(e0(0L, uri3, str3));
            if (i == 0) {
                kl6Var = kl6Var3;
            } else {
                kl6Var2 = kl6Var3;
            }
        }
        this.d.n1(kl6Var, true);
        this.d.a();
        this.e.n1(kl6Var2, true);
        this.e.a();
        m0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        m0.remove(Integer.valueOf(this.a));
        z74 z74Var = this.d;
        if (z74Var != null) {
            z74Var.g1();
            this.d = null;
        }
        z74 z74Var2 = this.e;
        if (z74Var2 != null) {
            z74Var2.g1();
            this.e = null;
        }
        if (this.Y) {
            nr7.e().n(this, nr7.K4);
        }
    }

    @Override
    public final void m(f7c f7cVar) {
        ie8 ie8Var = this.j0;
        if (ie8Var != null) {
            gl.d3(ie8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
        this.i0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        mkc mkcVar = this.K;
        if (mkcVar != null) {
            mkcVar.onRenderedFirstFrame(tjVar);
        }
    }

    @Override
    public final void onSeekStarted(tj tjVar) {
        mkc mkcVar = this.K;
        if (mkcVar != null) {
            mkcVar.onSeekStarted(tjVar);
        }
    }

    public final void p0(long j, boolean z) {
        u3a u3aVar;
        z74 z74Var = this.d;
        if (z74Var != null) {
            if (z) {
                u3aVar = u3a.d;
            } else {
                u3aVar = u3a.c;
            }
            z74Var.p1(u3aVar);
            this.d.k1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        u3a u3aVar;
        if (this.d != null) {
            if (runnable != null) {
                this.k0.add(runnable);
            }
            z74 z74Var = this.d;
            if (z) {
                u3aVar = u3a.d;
            } else {
                u3aVar = u3a.c;
            }
            z74Var.p1(u3aVar);
            this.d.k1(j);
        }
    }

    public final void r0(boolean z) {
        int i;
        if (this.X != z) {
            this.X = z;
            z74 z74Var = this.d;
            if (z74Var != null) {
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                z74Var.n0(i);
            }
        }
    }

    public final void s0(boolean z) {
        float f;
        z74 z74Var = this.d;
        float f2 = 1.0f;
        if (z74Var != null) {
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            z74Var.R(f);
        }
        z74 z74Var2 = this.e;
        if (z74Var2 != null) {
            if (z) {
                f2 = 0.0f;
            }
            z74Var2.R(f2);
        }
    }

    public void t0(boolean z) {
        this.J = z;
        if (z && this.y && (!this.I || !this.H)) {
            z74 z74Var = this.d;
            if (z74Var != null) {
                z74Var.V(false);
            }
            z74 z74Var2 = this.e;
            if (z74Var2 != null) {
                z74Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        z74 z74Var3 = this.d;
        if (z74Var3 != null) {
            z74Var3.V(z);
        }
        z74 z74Var4 = this.e;
        if (z74Var4 != null) {
            z74Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            z74 z74Var = this.d;
            if (z74Var != null) {
                float f2 = 1.0f;
                if (f > 1.0f) {
                    f2 = 0.98f;
                }
                z74Var.c(new ck8(f, f2));
            }
        } catch (Exception unused) {
        }
    }

    public final void v0(boolean r21, defpackage.lkc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.okc.v0(boolean, lkc):void");
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        z74 z74Var = this.d;
        if (z74Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            z74Var.i0(new a00(i5, 0, i4, 1, false, 0, true), false);
        }
        z74 z74Var2 = this.e;
        if (z74Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            z74Var2.i0(new a00(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            z74 z74Var = this.d;
            if (z74Var == null) {
                return;
            }
            z74Var.r1(surface);
        }
    }

    @Override
    public final void y(tj tjVar, int i) {
        if (i == 1) {
            mkc mkcVar = this.K;
            if (mkcVar != null) {
                mkcVar.onSeekFinished(tjVar);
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
            z74 z74Var = this.d;
            if (z74Var == null) {
                return;
            }
            z74Var.y1();
            if (surfaceView == null) {
                holder = null;
            } else {
                holder = surfaceView.getHolder();
            }
            z74Var.Q(holder);
        }
    }

    @Override
    public final void z(i7c i7cVar) {
        ie8 ie8Var = this.j0;
        if (ie8Var != null) {
            gl.d3(ie8Var);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            z74 z74Var = this.d;
            if (z74Var == null) {
                return;
            }
            z74Var.s1(textureView);
        }
    }

    @Override
    public void onRenderedFirstFrame() {
        this.K.onRenderedFirstFrame();
    }

    @Override
    public final void B(rw6 rw6Var) {
    }

    @Override
    public final void C(rw6 rw6Var) {
    }

    @Override
    public final void E(l74 l74Var) {
    }

    @Override
    public final void G(ce9 ce9Var) {
    }

    @Override
    public final void J(ck8 ck8Var) {
    }

    @Override
    public final void K(nk8 nk8Var) {
    }

    @Override
    public final void L(gj7 gj7Var) {
    }

    @Override
    public final void P(boolean z) {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void c(ok8 ok8Var) {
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
    public final void h(nw6 nw6Var) {
    }

    @Override
    public final void i(boolean z) {
    }

    @Override
    public final void j(va3 va3Var) {
    }

    @Override
    public final void l(a00 a00Var) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void q(float f) {
    }

    @Override
    public final void s(klc klcVar) {
    }

    @Override
    public final void t(int i) {
    }

    @Override
    public final void u(l74 l74Var) {
    }

    @Override
    public final void v(boolean z) {
    }

    @Override
    public final void x(t53 t53Var) {
    }

    @Override
    public final void D(cxb cxbVar, int i) {
    }

    @Override
    public final void M(int i, int i2) {
    }

    @Override
    public final void k(z74 z74Var, u07 u07Var) {
    }

    @Override
    public final void p(int i, boolean z) {
    }

    @Override
    public final void r(int i, jw6 jw6Var) {
    }

    @Override
    public final void w(tj tjVar, nw6 nw6Var) {
    }

    @Override
    public final void A(int i, qk8 qk8Var, qk8 qk8Var2) {
    }

    @Override
    public final void n(tj tjVar, int i, long j) {
    }

    public okc() {
        this(true, false);
    }
}
