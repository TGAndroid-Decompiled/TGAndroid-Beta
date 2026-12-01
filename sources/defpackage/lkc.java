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
public class lkc implements nk8, dkc, uj, gr7 {
    public static int k0;
    public static final HashSet l0 = new HashSet();
    public static HashMap m0;
    public boolean E;
    public boolean F;
    public Uri G;
    public boolean H;
    public boolean I;
    public boolean J;
    public jkc K;
    public fkc L;
    public int M;
    public boolean N;
    public ArrayList O;
    public ikc P;
    public ArrayList Q;
    public Uri R;
    public Uri S;
    public String T;
    public String U;
    public boolean V;
    public boolean W;
    public final boolean X;
    public DashMediaSource$Factory Y;
    public HlsMediaSource$Factory Z;
    public final int a;
    public s09 a0;
    public aq3 b;
    public final Handler b0;
    public boolean c;
    public final boolean c0;
    public y74 d;
    public boolean d0;
    public y74 e;
    public int e0;
    public final se3 f;
    public boolean f0;
    public long g0;
    public final ExtendedDefaultDataSourceFactory h;
    public long h0;
    public fe8 i0;
    public final ArrayList j0;
    public TextureView n;
    public SurfaceView r;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public lkc(boolean z, boolean z2) {
        int i = k0;
        k0 = i + 1;
        this.a = i;
        this.b0 = new Handler(Looper.getMainLooper());
        this.d0 = false;
        this.e0 = -1;
        this.g0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.j0 = new ArrayList();
        this.c0 = z2;
        this.h = new ExtendedDefaultDataSourceFactory(a.b, "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
        se3 se3Var = new se3(a.b, new tff((byte) 13));
        this.f = se3Var;
        if (z2) {
            ne3 ne3Var = se3Var.f;
            ne3Var.getClass();
            me3 me3Var = new me3(ne3Var);
            me3Var.I.add(1);
            se3Var.m(new ne3(me3Var));
        }
        this.M = 1;
        this.X = z;
        if (z) {
            kr7.e().a(this, kr7.K4);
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
                        zd4.g(e, true);
                        return false;
                    }
            }
        }
        if (concat != null) {
            HashMap hashMap = m0;
            if (hashMap == null) {
                hashMap = new HashMap();
                m0 = hashMap;
            }
            Boolean bool = (Boolean) hashMap.get(concat);
            if (bool != null) {
                return bool.booleanValue();
            }
            if (!fg7.e1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && bq6.i(codecInfoAt, concat)) {
                        for (String str2 : codecInfoAt.getSupportedTypes()) {
                            if (str2.equalsIgnoreCase(concat)) {
                                m0.put(concat, Boolean.TRUE);
                                return true;
                            }
                        }
                        continue;
                    }
                }
                m0.put(concat, Boolean.FALSE);
                return false;
            }
        }
        return false;
    }

    public static kkc O(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ArrayList arrayList2 = ((ikc) obj).d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    kkc kkcVar = (kkc) obj2;
                    if (kkcVar.b()) {
                        return kkcVar;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        ikc ikcVar;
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
                    zd4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    kkc d = kkc.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                zd4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            kkc kkcVar = (kkc) arrayList3.get(i5);
            String str2 = kkcVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(kkcVar.m) && !"hevc".equals(kkcVar.m) && !"h265".equals(kkcVar.m) && !"vp9".equals(kkcVar.m)) || C0(kkcVar.m))) {
                arrayList4.add(kkcVar);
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
            kkc kkcVar2 = (kkc) obj;
            if (kkcVar2.b) {
                arrayList6.add(new ikc(kkcVar2));
            } else {
                int size2 = arrayList6.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size2) {
                        Object obj2 = arrayList6.get(i7);
                        i7++;
                        ikcVar = (ikc) obj2;
                        if (!ikcVar.a && ikcVar.b == kkcVar2.i && ikcVar.c == kkcVar2.j) {
                            break;
                        }
                    } else {
                        ikcVar = null;
                        break;
                    }
                }
                if (ikcVar != null && !sja.N0) {
                    ikcVar.d.add(kkcVar2);
                } else {
                    arrayList6.add(new ikc(kkcVar2));
                }
            }
        }
        return arrayList6;
    }

    public static kkc a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((ikc) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                kkc kkcVar = (kkc) obj2;
                if (kkcVar.b && kkcVar.b()) {
                    return kkcVar;
                }
            }
        }
        int size3 = arrayList.size();
        kkc kkcVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((ikc) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                kkc kkcVar3 = (kkc) obj4;
                if (!kkcVar3.b && C0(kkcVar3.m) && (kkcVar2 == null || (i = kkcVar3.i * kkcVar3.j) > (i2 = kkcVar2.i * kkcVar2.j) || (i == i2 && kkcVar3.l < kkcVar2.l))) {
                    kkcVar2 = kkcVar3;
                }
            }
        }
        if (kkcVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((ikc) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    kkc kkcVar4 = (kkc) obj6;
                    if (kkcVar2 == null || kkcVar2.i * kkcVar2.j > kkcVar4.i * kkcVar4.j || kkcVar4.l < kkcVar2.l) {
                        kkcVar2 = kkcVar4;
                    }
                }
            }
        }
        return kkcVar2;
    }

    public static kkc b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((ikc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                kkc kkcVar = (kkc) obj2;
                if (kkcVar.b()) {
                    return kkcVar;
                }
            }
        }
        int size3 = arrayList.size();
        kkc kkcVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((ikc) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                kkc kkcVar3 = (kkc) obj4;
                if (!kkcVar3.b && (kkcVar2 == null || kkcVar2.i * kkcVar2.j > kkcVar3.i * kkcVar3.j || kkcVar3.l < kkcVar2.l)) {
                    if (kkcVar3.i <= 900 && kkcVar3.j <= 900) {
                        kkcVar2 = kkcVar3;
                    }
                }
            }
        }
        if (kkcVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((ikc) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    kkc kkcVar4 = (kkc) obj6;
                    if (kkcVar2 == null || kkcVar2.i * kkcVar2.j > kkcVar4.i * kkcVar4.j || kkcVar4.l < kkcVar2.l) {
                        kkcVar2 = kkcVar4;
                    }
                }
            }
        }
        return kkcVar2;
    }

    public static void m0(z77 z77Var, boolean z) {
        if (z77Var == null) {
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("media_saved_pos", 0);
        sharedPreferences.edit().putBoolean(z77.B0(z77Var.k) + "_" + z77Var.e1() + "loop", z).apply();
    }

    public static void n0(ikc ikcVar, z77 z77Var) {
        String str;
        if (z77Var == null) {
            return;
        }
        long B0 = z77.B0(z77Var.k);
        int e1 = z77Var.e1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (ikcVar == null) {
            edit.remove(B0 + "_" + e1 + "q2");
        } else {
            String str2 = B0 + "_" + e1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(ikcVar.b);
            sb.append("x");
            sb.append(ikcVar.c);
            if (ikcVar.a) {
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
        y74 y74Var = this.d;
        if (y74Var != null) {
            y74Var.R(f);
        }
        y74 y74Var2 = this.e;
        if (y74Var2 != null) {
            y74Var2.R(f);
        }
    }

    public final void B0(aq3 aq3Var) {
        this.b = aq3Var;
        y74 y74Var = this.d;
        if (aq3Var != null) {
            y74Var.s0 = new sf2(aq3Var, (byte) 7);
        } else {
            y74Var.s0 = null;
        }
    }

    @Override
    public final void F(k74 k74Var) {
        gl.d3(new ubc(this, k74Var, (byte) 18));
    }

    @Override
    public final void H(int r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lkc.H(int, boolean):void");
    }

    public final void I() {
        int i;
        int i2;
        ud3 ud3Var;
        int i3;
        HashMap hashMap = new HashMap();
        hashMap.put(uk8.c.a, 144179200);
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
                ud3Var = new gkc(this, a.b);
            } else {
                ud3Var = new ud3(a.b);
            }
            ud3Var.c = true;
            l74 l74Var = new l74(a.b);
            u1f.p(!l74Var.A);
            l74Var.c = new nd3(ud3Var, (byte) 3);
            se3 se3Var = this.f;
            u1f.p(!l74Var.A);
            se3Var.getClass();
            l74Var.e = new nd3(se3Var, (byte) 2);
            l74Var.b(kd3Var);
            y74 a = l74Var.a();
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
                        y74 y74Var = this.d;
                        y74Var.y1();
                        y74Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            y74 y74Var2 = this.d;
            if (this.W) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            y74Var2.n0(i3);
        }
        if (this.y && this.e == null) {
            l74 l74Var2 = new l74(a.b);
            se3 se3Var2 = this.f;
            u1f.p(!l74Var2.A);
            se3Var2.getClass();
            l74Var2.e = new nd3(se3Var2, (byte) 2);
            l74Var2.b(kd3Var);
            y74 a2 = l74Var2.a();
            this.e = a2;
            a2.i0(new a00(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new l30(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final long N() {
        y74 y74Var = this.d;
        if (y74Var != null) {
            if (this.w) {
                return y74Var.b0();
            }
            return y74Var.getDuration();
        }
        return 0L;
    }

    public final si2 Q(String str, String str2, String str3) {
        String str4;
        String str5 = "video/mp4";
        if (this.O == null) {
            if (this.R == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.R.getQueryParameter("mime");
            if (!TextUtils.isEmpty(queryParameter)) {
                str5 = queryParameter;
            }
            qi2 qi2Var = new qi2(str5, this.R, concat);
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
            ArrayList arrayList3 = ((ikc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                kkc kkcVar = (kkc) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(kkcVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = kkcVar.g;
                if (document != null) {
                    str4 = document.mime_type;
                } else {
                    str4 = null;
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                qi2 qi2Var2 = new qi2(str4, kkcVar.d, sb2);
                qi2Var2.e = str2;
                qi2Var2.f = str3;
                int i4 = kkcVar.i;
                int i5 = kkcVar.j;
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
        y74 y74Var = this.d;
        if (y74Var != null) {
            y74Var.y1();
            jq4 jq4Var = y74Var.S;
            if (jq4Var != null && jq4Var.p != 0 && (arrayList = this.O) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ArrayList arrayList2 = ((ikc) obj).d;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        kkc kkcVar = (kkc) obj2;
                        if (kkcVar.c == jq4Var.p) {
                            return kkcVar.g;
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
        long j = this.h0;
        if (j != -9223372036854775807L) {
            return j;
        }
        y74 y74Var = this.d;
        if (y74Var != null) {
            return y74Var.k();
        }
        return 0L;
    }

    public final int T() {
        if (this.e0 == -1) {
            try {
                if (this.d0) {
                    for (int i = 0; i < Y(); i++) {
                        if (Z(i).a) {
                            return i;
                        }
                    }
                }
                y74 y74Var = this.d;
                if (y74Var != null) {
                    y74Var.y1();
                    jq4 jq4Var = y74Var.S;
                    if (jq4Var != null) {
                        for (int i2 = 0; i2 < Y(); i2++) {
                            ikc Z = Z(i2);
                            if (!Z.a && jq4Var.A == Z.b && jq4Var.B == Z.c && jq4Var.k == ((int) Math.floor(((kkc) Z.d.get(0)).l * 8.0d))) {
                                return i2;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                zd4.g(e, true);
                return -1;
            }
        }
        return this.e0;
    }

    public final long U() {
        long j = this.g0;
        if (j != -9223372036854775807L) {
            return j;
        }
        y74 y74Var = this.d;
        if (y74Var != null) {
            return y74Var.getDuration();
        }
        return 0L;
    }

    public final ycb V(ycb ycbVar) {
        ycb ycbVar2 = ycbVar;
        if (ycbVar == null) {
            ycbVar2 = new Object();
        }
        try {
            y74 y74Var = this.d;
            y74Var.y1();
            MediaFormat mediaFormat = ((vp6) y74Var.g[0]).e0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    ycbVar2.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    ycbVar2.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return ycbVar2;
    }

    public final ikc W(Boolean bool) {
        ikc ikcVar = null;
        for (int i = 0; i < Y(); i++) {
            ikc Z = Z(i);
            if (Z.a == bool.booleanValue() && (ikcVar == null || ikcVar.b * ikcVar.c < Z.b * Z.c)) {
                ikcVar = Z;
            }
        }
        return ikcVar;
    }

    public final int Y() {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final ikc Z(int i) {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return W(Boolean.FALSE);
        }
        if (i >= 0 && i < arrayList.size()) {
            return (ikc) this.O.get(i);
        }
        return W(Boolean.FALSE);
    }

    @Override
    public final void a(hlc hlcVar) {
        if (!Objects.equals(hlcVar, hlc.d)) {
            this.K.onVideoSizeChanged(hlcVar.a, hlcVar.b, 0, hlcVar.c);
        }
    }

    public final boolean c0() {
        if (!this.y || !this.J) {
            y74 y74Var = this.d;
            if (y74Var != null && y74Var.s()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final Uri d0(ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder("#EXTM3U\n#EXT-X-VERSION:6\n#EXT-X-INDEPENDENT-SEGMENTS\n\n");
        this.Q = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList3 = ((ikc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                kkc kkcVar = (kkc) obj2;
                long j = kkcVar.c;
                Uri uri = kkcVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(kkcVar.e, kkcVar.f);
                if (kkcVar.f != null) {
                    this.Q.add(kkcVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(kkcVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(kkcVar.i);
                    sb2.append("x");
                    sb2.append(kkcVar.j);
                    String str2 = kkcVar.m;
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
                        vo8.z(",MIME=\"", str, "\"", sb2);
                    }
                    if (kkcVar.b() && kkcVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(kkcVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(kkcVar.a);
                    sb2.append("\"\n");
                    if (kkcVar.c()) {
                        sb2.append(kkcVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(kkcVar.e);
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
        if (i == kr7.K4 && ((lkc) objArr[0]) != this && c0() && !this.E) {
            f0();
        }
    }

    public final ch0 e0(long j, Uri uri, String str) {
        boolean z;
        bw6 bw6Var;
        dw6 dw6Var;
        ws3 ws3Var;
        ws3 ws3Var2;
        aw6 aw6Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        wv6 wv6Var = new wv6();
        zv6 zv6Var = new zv6();
        List list = Collections.EMPTY_LIST;
        mr5 mr5Var = or5.b;
        zd9 zd9Var = zd9.e;
        bw6 bw6Var2 = new bw6();
        ew6 ew6Var = ew6.d;
        if (zv6Var.b != null && zv6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        u1f.p(z);
        if (uri != null) {
            if (zv6Var.a != null) {
                aw6Var = new aw6(zv6Var);
            } else {
                aw6Var = null;
            }
            bw6Var = bw6Var2;
            dw6Var = new dw6(uri, null, aw6Var, null, list, null, zd9Var, -9223372036854775807L);
        } else {
            bw6Var = bw6Var2;
            dw6Var = null;
        }
        iw6 iw6Var = new iw6("", new xv6(wv6Var), dw6Var, new cw6(bw6Var), qw6.M, ew6Var);
        if (j != 0) {
            u02 u02Var = new u02(this, j, (byte) 14);
            a38 a38Var = new a38(new jc3(), (byte) 22);
            Object obj = new Object();
            ncf ncfVar = new ncf((byte) 17);
            iw6Var.b.getClass();
            iw6Var.b.getClass();
            aw6 aw6Var2 = iw6Var.b.c;
            if (aw6Var2 == null) {
                ws3Var2 = ws3.u;
            } else {
                synchronized (obj) {
                    if (!aw6Var2.equals(null)) {
                        ws3Var = u07.A(aw6Var2);
                    } else {
                        ws3Var = null;
                    }
                    ws3Var.getClass();
                }
                ws3Var2 = ws3Var;
            }
            return new t09(iw6Var, u02Var, a38Var, ws3Var2, ncfVar, 1048576, null);
        }
        str.getClass();
        if (!str.equals("hls")) {
            if (!str.equals("dash")) {
                s09 s09Var = this.a0;
                if (s09Var == null) {
                    s09Var = new s09(extendedDefaultDataSourceFactory, new jc3());
                    this.a0 = s09Var;
                }
                return s09Var.d(iw6Var);
            }
            DashMediaSource$Factory dashMediaSource$Factory = this.Y;
            DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
            if (dashMediaSource$Factory == null) {
                ?? r1 = new x27(extendedDefaultDataSourceFactory) {
                    public final ni2 a;
                    public final l83 b;
                    public final u07 c;
                    public final ck7 d;
                    public final ncf e;
                    public final short f;
                    public final int g;

                    {
                        ni2 ni2Var = new ni2(extendedDefaultDataSourceFactory);
                        this.a = ni2Var;
                        this.b = extendedDefaultDataSourceFactory;
                        this.c = new u07();
                        this.e = new ncf((byte) 17);
                        this.f = (short) 30000;
                        this.g = 5000000;
                        this.d = new ck7((byte) 17);
                        ((z31) ni2Var.c).b = true;
                    }

                    @Override
                    public final x27 a() {
                        ((z31) this.a.c).b = true;
                        return this;
                    }

                    @Override
                    public final x27 b() {
                        Object obj2 = this.a.c;
                        return this;
                    }

                    @Override
                    public final x27 c(iof iofVar) {
                        ((z31) this.a.c).c = iofVar;
                        return this;
                    }

                    @Override
                    public final ch0 d(iw6 iw6Var2) {
                        n28 n28Var;
                        iw6Var2.b.getClass();
                        n28 h73Var = new h73();
                        List list2 = iw6Var2.b.e;
                        if (!list2.isEmpty()) {
                            n28Var = new t07(h73Var, list2, false, (byte) 27);
                        } else {
                            n28Var = h73Var;
                        }
                        return new o73(iw6Var2, this.b, n28Var, this.a, this.d, this.c.H(iw6Var2), this.e, this.f, this.g);
                    }
                };
                this.Y = r1;
                dashMediaSource$Factory2 = r1;
            }
            return dashMediaSource$Factory2.d(iw6Var);
        }
        HlsMediaSource$Factory hlsMediaSource$Factory = this.Z;
        HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
        if (hlsMediaSource$Factory == null) {
            ?? r12 = new x27(extendedDefaultDataSourceFactory) {
                public final l25 a;
                public oc3 b;
                public iof c;
                public final u07 i = new u07();
                public final n9f f = new n9f((byte) 17);
                public final jb3 g = sc3.N;
                public final ncf j = new ncf((byte) 17);
                public final ck7 h = new ck7((byte) 17);
                public final boolean l = true;
                public final long m = -9223372036854775807L;
                public final boolean k = true;
                public byte e = 3;
                public boolean d = true;

                {
                    this.a = new l25(extendedDefaultDataSourceFactory);
                }

                @Override
                public final x27 a() {
                    this.d = true;
                    return this;
                }

                @Override
                public final x27 b() {
                    this.e = (byte) 3;
                    return this;
                }

                @Override
                public final x27 c(iof iofVar) {
                    this.c = iofVar;
                    return this;
                }

                @Override
                public final gk5 d(iw6 iw6Var2) {
                    iw6Var2.b.getClass();
                    oc3 oc3Var = this.b;
                    oc3 oc3Var2 = oc3Var;
                    if (oc3Var == null) {
                        ?? obj2 = new Object();
                        obj2.c = new iof((byte) 17);
                        obj2.b = (byte) 3;
                        this.b = obj2;
                        oc3Var2 = obj2;
                    }
                    oc3 oc3Var3 = oc3Var2;
                    iof iofVar = this.c;
                    if (iofVar != null) {
                        oc3Var3.c = iofVar;
                    }
                    oc3Var3.a = this.d;
                    oc3Var3.b = this.e;
                    List list2 = iw6Var2.b.e;
                    boolean isEmpty = list2.isEmpty();
                    nk5 nk5Var = this.f;
                    if (!isEmpty) {
                        nk5Var = new ni2(nk5Var, list2, (byte) 29);
                    }
                    ws3 H = this.i.H(iw6Var2);
                    this.g.getClass();
                    l25 l25Var = this.a;
                    ncf ncfVar2 = this.j;
                    return new gk5(iw6Var2, l25Var, oc3Var3, this.h, H, ncfVar2, new sc3(l25Var, ncfVar2, nk5Var), this.m, this.k, this.l ? 1 : 0);
                }
            };
            this.Z = r12;
            hlsMediaSource$Factory2 = r12;
        }
        return hlsMediaSource$Factory2.d(iw6Var);
    }

    public void f0() {
        this.J = false;
        y74 y74Var = this.d;
        if (y74Var != null) {
            y74Var.V(false);
        }
        y74 y74Var2 = this.e;
        if (y74Var2 != null) {
            y74Var2.V(false);
        }
        if (this.L != null) {
            this.b0.removeCallbacksAndMessages(null);
            this.L.s(false, null);
        }
    }

    public void g0() {
        this.J = true;
        if (this.y && (!this.I || !this.H)) {
            y74 y74Var = this.d;
            if (y74Var != null) {
                y74Var.V(false);
            }
            y74 y74Var2 = this.e;
            if (y74Var2 != null) {
                y74Var2.V(false);
                return;
            }
            return;
        }
        y74 y74Var3 = this.d;
        if (y74Var3 != null) {
            y74Var3.V(true);
        }
        y74 y74Var4 = this.e;
        if (y74Var4 != null) {
            y74Var4.V(true);
        }
    }

    public final void h0(long j, Uri uri, String str) {
        String str2 = null;
        this.O = null;
        this.P = null;
        this.R = uri;
        this.T = str;
        this.S = null;
        this.U = null;
        boolean z = false;
        this.V = false;
        this.d0 = false;
        this.f0 = false;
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

    public final void j0(ArrayList arrayList, ikc ikcVar) {
        int i;
        ArrayList arrayList2;
        this.O = arrayList;
        this.P = ikcVar;
        this.R = null;
        this.T = "hls";
        this.S = null;
        this.U = null;
        this.V = false;
        this.d0 = false;
        this.H = false;
        this.y = false;
        this.G = null;
        this.w = true;
        I();
        this.f0 = false;
        if (ikcVar != null && (arrayList2 = this.O) != null) {
            i = arrayList2.indexOf(ikcVar);
        } else {
            i = -1;
        }
        this.e0 = i;
        v0(true, ikcVar);
        if (this.d0) {
            this.e0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        jl6 jl6Var = null;
        this.O = null;
        this.P = null;
        this.R = uri;
        this.S = uri2;
        this.T = str;
        this.U = str2;
        this.V = true;
        this.f0 = false;
        this.y = true;
        this.I = false;
        this.H = false;
        I();
        jl6 jl6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            jl6 jl6Var3 = new jl6(e0(0L, uri3, str3));
            if (i == 0) {
                jl6Var = jl6Var3;
            } else {
                jl6Var2 = jl6Var3;
            }
        }
        this.d.n1(jl6Var, true);
        this.d.a();
        this.e.n1(jl6Var2, true);
        this.e.a();
        l0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        l0.remove(Integer.valueOf(this.a));
        y74 y74Var = this.d;
        if (y74Var != null) {
            y74Var.g1();
            this.d = null;
        }
        y74 y74Var2 = this.e;
        if (y74Var2 != null) {
            y74Var2.g1();
            this.e = null;
        }
        if (this.X) {
            kr7.e().n(this, kr7.K4);
        }
    }

    @Override
    public final void m(c7c c7cVar) {
        fe8 fe8Var = this.i0;
        if (fe8Var != null) {
            gl.d3(fe8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
        this.h0 = -9223372036854775807L;
        this.g0 = -9223372036854775807L;
        jkc jkcVar = this.K;
        if (jkcVar != null) {
            jkcVar.onRenderedFirstFrame(tjVar);
        }
    }

    @Override
    public final void onSeekStarted(tj tjVar) {
        jkc jkcVar = this.K;
        if (jkcVar != null) {
            jkcVar.onSeekStarted(tjVar);
        }
    }

    public final void p0(long j, boolean z) {
        r3a r3aVar;
        y74 y74Var = this.d;
        if (y74Var != null) {
            if (z) {
                r3aVar = r3a.d;
            } else {
                r3aVar = r3a.c;
            }
            y74Var.p1(r3aVar);
            this.d.k1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        r3a r3aVar;
        if (this.d != null) {
            if (runnable != null) {
                this.j0.add(runnable);
            }
            y74 y74Var = this.d;
            if (z) {
                r3aVar = r3a.d;
            } else {
                r3aVar = r3a.c;
            }
            y74Var.p1(r3aVar);
            this.d.k1(j);
        }
    }

    public final void r0(boolean z) {
        int i;
        if (this.W != z) {
            this.W = z;
            y74 y74Var = this.d;
            if (y74Var != null) {
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                y74Var.n0(i);
            }
        }
    }

    public final void s0(boolean z) {
        float f;
        y74 y74Var = this.d;
        float f2 = 1.0f;
        if (y74Var != null) {
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            y74Var.R(f);
        }
        y74 y74Var2 = this.e;
        if (y74Var2 != null) {
            if (z) {
                f2 = 0.0f;
            }
            y74Var2.R(f2);
        }
    }

    public void t0(boolean z) {
        this.J = z;
        if (z && this.y && (!this.I || !this.H)) {
            y74 y74Var = this.d;
            if (y74Var != null) {
                y74Var.V(false);
            }
            y74 y74Var2 = this.e;
            if (y74Var2 != null) {
                y74Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        y74 y74Var3 = this.d;
        if (y74Var3 != null) {
            y74Var3.V(z);
        }
        y74 y74Var4 = this.e;
        if (y74Var4 != null) {
            y74Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            y74 y74Var = this.d;
            if (y74Var != null) {
                float f2 = 1.0f;
                if (f > 1.0f) {
                    f2 = 0.98f;
                }
                y74Var.c(new ak8(f, f2));
            }
        } catch (Exception unused) {
        }
    }

    public final void v0(boolean r21, defpackage.ikc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lkc.v0(boolean, ikc):void");
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        y74 y74Var = this.d;
        if (y74Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            y74Var.i0(new a00(i5, 0, i4, 1, false, 0, true), false);
        }
        y74 y74Var2 = this.e;
        if (y74Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            y74Var2.i0(new a00(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            y74 y74Var = this.d;
            if (y74Var == null) {
                return;
            }
            y74Var.r1(surface);
        }
    }

    @Override
    public final void y(tj tjVar, int i) {
        if (i == 1) {
            jkc jkcVar = this.K;
            if (jkcVar != null) {
                jkcVar.onSeekFinished(tjVar);
            }
            ArrayList arrayList = this.j0;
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
            y74 y74Var = this.d;
            if (y74Var == null) {
                return;
            }
            y74Var.y1();
            if (surfaceView == null) {
                holder = null;
            } else {
                holder = surfaceView.getHolder();
            }
            y74Var.Q(holder);
        }
    }

    @Override
    public final void z(f7c f7cVar) {
        fe8 fe8Var = this.i0;
        if (fe8Var != null) {
            gl.d3(fe8Var);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            y74 y74Var = this.d;
            if (y74Var == null) {
                return;
            }
            y74Var.s1(textureView);
        }
    }

    @Override
    public void onRenderedFirstFrame() {
        this.K.onRenderedFirstFrame();
    }

    @Override
    public final void B(qw6 qw6Var) {
    }

    @Override
    public final void C(qw6 qw6Var) {
    }

    @Override
    public final void E(k74 k74Var) {
    }

    @Override
    public final void G(zd9 zd9Var) {
    }

    @Override
    public final void J(ak8 ak8Var) {
    }

    @Override
    public final void K(lk8 lk8Var) {
    }

    @Override
    public final void L(fj7 fj7Var) {
    }

    @Override
    public final void P(boolean z) {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void c(mk8 mk8Var) {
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
    public final void h(mw6 mw6Var) {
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
    public final void s(hlc hlcVar) {
    }

    @Override
    public final void t(int i) {
    }

    @Override
    public final void u(k74 k74Var) {
    }

    @Override
    public final void v(boolean z) {
    }

    @Override
    public final void x(t53 t53Var) {
    }

    @Override
    public final void D(zwb zwbVar, int i) {
    }

    @Override
    public final void M(int i, int i2) {
    }

    @Override
    public final void k(y74 y74Var, t07 t07Var) {
    }

    @Override
    public final void p(int i, boolean z) {
    }

    @Override
    public final void r(int i, iw6 iw6Var) {
    }

    @Override
    public final void w(tj tjVar, mw6 mw6Var) {
    }

    @Override
    public final void A(int i, ok8 ok8Var, ok8 ok8Var2) {
    }

    @Override
    public final void n(tj tjVar, int i, long j) {
    }

    public lkc() {
        this(true, false);
    }
}
