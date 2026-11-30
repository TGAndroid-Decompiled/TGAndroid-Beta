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
public class bic implements di8, thc, uj, ap7 {
    public static int k0;
    public static final HashSet l0 = new HashSet();
    public static HashMap m0;
    public boolean E;
    public boolean F;
    public Uri G;
    public boolean H;
    public boolean I;
    public boolean J;
    public zhc K;
    public vhc L;
    public int M;
    public boolean N;
    public ArrayList O;
    public yhc P;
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
    public jy8 a0;
    public ep3 b;
    public final Handler b0;
    public boolean c;
    public final boolean c0;
    public b74 d;
    public boolean d0;
    public b74 e;
    public int e0;
    public final ud3 f;
    public boolean f0;
    public long g0;
    public final ExtendedDefaultDataSourceFactory h;
    public long h0;
    public yb8 i0;
    public final ArrayList j0;
    public TextureView n;
    public SurfaceView r;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public bic(boolean z, boolean z2) {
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
        ud3 ud3Var = new ud3(a.b, new cdf((byte) 13));
        this.f = ud3Var;
        if (z2) {
            pd3 pd3Var = ud3Var.f;
            pd3Var.getClass();
            od3 od3Var = new od3(pd3Var);
            od3Var.I.add(1);
            ud3Var.m(new pd3(od3Var));
        }
        this.M = 1;
        this.X = z;
        if (z) {
            ep7.e().a(this, ep7.K4);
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
                        yc4.g(e, true);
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
            if (!ce7.e1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && bo6.i(codecInfoAt, concat)) {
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

    public static aic O(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ArrayList arrayList2 = ((yhc) obj).d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    aic aicVar = (aic) obj2;
                    if (aicVar.b()) {
                        return aicVar;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        yhc yhcVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!ce7.s1(i).l4.a3.f && arrayList != null) {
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
                    yc4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    aic d = aic.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                yc4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            aic aicVar = (aic) arrayList3.get(i5);
            String str2 = aicVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(aicVar.m) && !"hevc".equals(aicVar.m) && !"h265".equals(aicVar.m) && !"vp9".equals(aicVar.m)) || C0(aicVar.m))) {
                arrayList4.add(aicVar);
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
            aic aicVar2 = (aic) obj;
            if (aicVar2.b) {
                arrayList6.add(new yhc(aicVar2));
            } else {
                int size2 = arrayList6.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size2) {
                        Object obj2 = arrayList6.get(i7);
                        i7++;
                        yhcVar = (yhc) obj2;
                        if (!yhcVar.a && yhcVar.b == aicVar2.i && yhcVar.c == aicVar2.j) {
                            break;
                        }
                    } else {
                        yhcVar = null;
                        break;
                    }
                }
                if (yhcVar != null && !kha.N0) {
                    yhcVar.d.add(aicVar2);
                } else {
                    arrayList6.add(new yhc(aicVar2));
                }
            }
        }
        return arrayList6;
    }

    public static aic a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((yhc) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                aic aicVar = (aic) obj2;
                if (aicVar.b && aicVar.b()) {
                    return aicVar;
                }
            }
        }
        int size3 = arrayList.size();
        aic aicVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((yhc) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                aic aicVar3 = (aic) obj4;
                if (!aicVar3.b && C0(aicVar3.m) && (aicVar2 == null || (i = aicVar3.i * aicVar3.j) > (i2 = aicVar2.i * aicVar2.j) || (i == i2 && aicVar3.l < aicVar2.l))) {
                    aicVar2 = aicVar3;
                }
            }
        }
        if (aicVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((yhc) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    aic aicVar4 = (aic) obj6;
                    if (aicVar2 == null || aicVar2.i * aicVar2.j > aicVar4.i * aicVar4.j || aicVar4.l < aicVar2.l) {
                        aicVar2 = aicVar4;
                    }
                }
            }
        }
        return aicVar2;
    }

    public static aic b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((yhc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                aic aicVar = (aic) obj2;
                if (aicVar.b()) {
                    return aicVar;
                }
            }
        }
        int size3 = arrayList.size();
        aic aicVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((yhc) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                aic aicVar3 = (aic) obj4;
                if (!aicVar3.b && (aicVar2 == null || aicVar2.i * aicVar2.j > aicVar3.i * aicVar3.j || aicVar3.l < aicVar2.l)) {
                    if (aicVar3.i <= 900 && aicVar3.j <= 900) {
                        aicVar2 = aicVar3;
                    }
                }
            }
        }
        if (aicVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((yhc) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    aic aicVar4 = (aic) obj6;
                    if (aicVar2 == null || aicVar2.i * aicVar2.j > aicVar4.i * aicVar4.j || aicVar4.l < aicVar2.l) {
                        aicVar2 = aicVar4;
                    }
                }
            }
        }
        return aicVar2;
    }

    public static void m0(y57 y57Var, boolean z) {
        if (y57Var == null) {
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("media_saved_pos", 0);
        sharedPreferences.edit().putBoolean(y57.B0(y57Var.k) + "_" + y57Var.e1() + "loop", z).apply();
    }

    public static void n0(yhc yhcVar, y57 y57Var) {
        String str;
        if (y57Var == null) {
            return;
        }
        long B0 = y57.B0(y57Var.k);
        int e1 = y57Var.e1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (yhcVar == null) {
            edit.remove(B0 + "_" + e1 + "q2");
        } else {
            String str2 = B0 + "_" + e1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(yhcVar.b);
            sb.append("x");
            sb.append(yhcVar.c);
            if (yhcVar.a) {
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
        b74 b74Var = this.d;
        if (b74Var != null) {
            b74Var.R(f);
        }
        b74 b74Var2 = this.e;
        if (b74Var2 != null) {
            b74Var2.R(f);
        }
    }

    public final void B0(ep3 ep3Var) {
        this.b = ep3Var;
        b74 b74Var = this.d;
        if (ep3Var != null) {
            b74Var.s0 = new ye2(ep3Var, (byte) 7);
        } else {
            b74Var.s0 = null;
        }
    }

    @Override
    public final void F(n64 n64Var) {
        gl.d3(new n9c(this, n64Var, (byte) 17));
    }

    @Override
    public final void H(int r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bic.H(int, boolean):void");
    }

    public final void I() {
        int i;
        int i2;
        xc3 xc3Var;
        int i3;
        HashMap hashMap = new HashMap();
        hashMap.put(ki8.c.a, 144179200);
        cf0 cf0Var = new cf0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        nc3.a(i2, 0, "bufferForPlaybackMs", "0");
        nc3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        nc3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        nc3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        nc3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        nc3.a(0, 0, "backBufferDurationMs", "0");
        nc3 nc3Var = new nc3(cf0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        if (this.d == null) {
            if (this.L != null) {
                xc3Var = new whc(this, a.b);
            } else {
                xc3Var = new xc3(a.b);
            }
            xc3Var.c = true;
            o64 o64Var = new o64(a.b);
            yye.p(!o64Var.A);
            o64Var.c = new qc3(xc3Var, (byte) 3);
            ud3 ud3Var = this.f;
            yye.p(!o64Var.A);
            ud3Var.getClass();
            o64Var.e = new qc3(ud3Var, (byte) 2);
            o64Var.b(nc3Var);
            b74 a = o64Var.a();
            this.d = a;
            a.i0(new nz(3, 0, 1, 1, false, 0, true), false);
            na3 na3Var = this.d.s;
            na3Var.getClass();
            na3Var.f.a(this);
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
                        b74 b74Var = this.d;
                        b74Var.y1();
                        b74Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            b74 b74Var2 = this.d;
            if (this.W) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            b74Var2.n0(i3);
        }
        if (this.y && this.e == null) {
            o64 o64Var2 = new o64(a.b);
            ud3 ud3Var2 = this.f;
            yye.p(!o64Var2.A);
            ud3Var2.getClass();
            o64Var2.e = new qc3(ud3Var2, (byte) 2);
            o64Var2.b(nc3Var);
            b74 a2 = o64Var2.a();
            this.e = a2;
            a2.i0(new nz(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new b30(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final long N() {
        b74 b74Var = this.d;
        if (b74Var != null) {
            if (this.w) {
                return b74Var.b0();
            }
            return b74Var.getDuration();
        }
        return 0L;
    }

    public final yh2 Q(String str, String str2, String str3) {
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
            wh2 wh2Var = new wh2(str5, this.R, concat);
            wh2Var.e = str2;
            wh2Var.f = str3;
            return new yh2(new xh2(wh2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((yhc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                aic aicVar = (aic) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(aicVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = aicVar.g;
                if (document != null) {
                    str4 = document.mime_type;
                } else {
                    str4 = null;
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                wh2 wh2Var2 = new wh2(str4, aicVar.d, sb2);
                wh2Var2.e = str2;
                wh2Var2.f = str3;
                int i4 = aicVar.i;
                int i5 = aicVar.j;
                wh2Var2.a = i4;
                wh2Var2.b = i5;
                arrayList.add(new xh2(wh2Var2));
                size = i3;
            }
        }
        return new yh2(arrayList);
    }

    public final TLRPC.Document R() {
        ArrayList arrayList;
        b74 b74Var = this.d;
        if (b74Var != null) {
            b74Var.y1();
            ip4 ip4Var = b74Var.S;
            if (ip4Var != null && ip4Var.p != 0 && (arrayList = this.O) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ArrayList arrayList2 = ((yhc) obj).d;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        aic aicVar = (aic) obj2;
                        if (aicVar.c == ip4Var.p) {
                            return aicVar.g;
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
        b74 b74Var = this.d;
        if (b74Var != null) {
            return b74Var.k();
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
                b74 b74Var = this.d;
                if (b74Var != null) {
                    b74Var.y1();
                    ip4 ip4Var = b74Var.S;
                    if (ip4Var != null) {
                        for (int i2 = 0; i2 < Y(); i2++) {
                            yhc Z = Z(i2);
                            if (!Z.a && ip4Var.A == Z.b && ip4Var.B == Z.c && ip4Var.k == ((int) Math.floor(((aic) Z.d.get(0)).l * 8.0d))) {
                                return i2;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                yc4.g(e, true);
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
        b74 b74Var = this.d;
        if (b74Var != null) {
            return b74Var.getDuration();
        }
        return 0L;
    }

    public final qab V(qab qabVar) {
        qab qabVar2 = qabVar;
        if (qabVar == null) {
            qabVar2 = new Object();
        }
        try {
            b74 b74Var = this.d;
            b74Var.y1();
            MediaFormat mediaFormat = ((vn6) b74Var.g[0]).e0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    qabVar2.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    qabVar2.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return qabVar2;
    }

    public final yhc W(Boolean bool) {
        yhc yhcVar = null;
        for (int i = 0; i < Y(); i++) {
            yhc Z = Z(i);
            if (Z.a == bool.booleanValue() && (yhcVar == null || yhcVar.b * yhcVar.c < Z.b * Z.c)) {
                yhcVar = Z;
            }
        }
        return yhcVar;
    }

    public final int Y() {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final yhc Z(int i) {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return W(Boolean.FALSE);
        }
        if (i >= 0 && i < arrayList.size()) {
            return (yhc) this.O.get(i);
        }
        return W(Boolean.FALSE);
    }

    @Override
    public final void a(xic xicVar) {
        if (!Objects.equals(xicVar, xic.d)) {
            this.K.onVideoSizeChanged(xicVar.a, xicVar.b, 0, xicVar.c);
        }
    }

    public final boolean c0() {
        if (!this.y || !this.J) {
            b74 b74Var = this.d;
            if (b74Var != null && b74Var.s()) {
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
            ArrayList arrayList3 = ((yhc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                aic aicVar = (aic) obj2;
                long j = aicVar.c;
                Uri uri = aicVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(aicVar.e, aicVar.f);
                if (aicVar.f != null) {
                    this.Q.add(aicVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(aicVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(aicVar.i);
                    sb2.append("x");
                    sb2.append(aicVar.j);
                    String str2 = aicVar.m;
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
                        km8.z(",MIME=\"", str, "\"", sb2);
                    }
                    if (aicVar.b() && aicVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(aicVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(aicVar.a);
                    sb2.append("\"\n");
                    if (aicVar.c()) {
                        sb2.append(aicVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(aicVar.e);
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
        if (i == ep7.K4 && ((bic) objArr[0]) != this && c0() && !this.E) {
            f0();
        }
    }

    public final rg0 e0(long j, Uri uri, String str) {
        boolean z;
        cu6 cu6Var;
        eu6 eu6Var;
        zr3 zr3Var;
        zr3 zr3Var2;
        bu6 bu6Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        xt6 xt6Var = new xt6();
        au6 au6Var = new au6();
        List list = Collections.EMPTY_LIST;
        mp5 mp5Var = op5.b;
        rb9 rb9Var = rb9.e;
        cu6 cu6Var2 = new cu6();
        fu6 fu6Var = fu6.d;
        if (au6Var.b != null && au6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        yye.p(z);
        if (uri != null) {
            if (au6Var.a != null) {
                bu6Var = new bu6(au6Var);
            } else {
                bu6Var = null;
            }
            cu6Var = cu6Var2;
            eu6Var = new eu6(uri, null, bu6Var, null, list, null, rb9Var, -9223372036854775807L);
        } else {
            cu6Var = cu6Var2;
            eu6Var = null;
        }
        ju6 ju6Var = new ju6("", new yt6(xt6Var), eu6Var, new du6(cu6Var), ru6.M, fu6Var);
        if (j != 0) {
            l02 l02Var = new l02(this, j, (byte) 14);
            t08 t08Var = new t08(new mb3(), (byte) 22);
            Object obj = new Object();
            w9f w9fVar = new w9f((byte) 17);
            ju6Var.b.getClass();
            ju6Var.b.getClass();
            bu6 bu6Var2 = ju6Var.b.c;
            if (bu6Var2 == null) {
                zr3Var2 = zr3.u;
            } else {
                synchronized (obj) {
                    if (!bu6Var2.equals(null)) {
                        zr3Var = vy6.x(bu6Var2);
                    } else {
                        zr3Var = null;
                    }
                    zr3Var.getClass();
                }
                zr3Var2 = zr3Var;
            }
            return new ky8(ju6Var, l02Var, t08Var, zr3Var2, w9fVar, 1048576, null);
        }
        str.getClass();
        if (!str.equals("hls")) {
            if (!str.equals("dash")) {
                jy8 jy8Var = this.a0;
                if (jy8Var == null) {
                    jy8Var = new jy8(extendedDefaultDataSourceFactory, new mb3());
                    this.a0 = jy8Var;
                }
                return jy8Var.d(ju6Var);
            }
            DashMediaSource$Factory dashMediaSource$Factory = this.Y;
            DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
            if (dashMediaSource$Factory == null) {
                ?? r1 = new y07(extendedDefaultDataSourceFactory) {
                    public final uy6 a;
                    public final o73 b;
                    public final vy6 c;
                    public final zh7 d;
                    public final w9f e;
                    public final short f;
                    public final int g;

                    {
                        uy6 uy6Var = new uy6(extendedDefaultDataSourceFactory);
                        this.a = uy6Var;
                        this.b = extendedDefaultDataSourceFactory;
                        this.c = new vy6();
                        this.e = new w9f((byte) 17);
                        this.f = (short) 30000;
                        this.g = 5000000;
                        this.d = new zh7((byte) 17);
                        ((o31) uy6Var.c).b = true;
                    }

                    @Override
                    public final y07 a() {
                        ((o31) this.a.c).b = true;
                        return this;
                    }

                    @Override
                    public final y07 b() {
                        Object obj2 = this.a.c;
                        return this;
                    }

                    @Override
                    public final y07 c(rlf rlfVar) {
                        ((o31) this.a.c).c = rlfVar;
                        return this;
                    }

                    @Override
                    public final rg0 d(ju6 ju6Var2) {
                        f08 f08Var;
                        ju6Var2.b.getClass();
                        f08 k63Var = new k63();
                        List list2 = ju6Var2.b.e;
                        if (!list2.isEmpty()) {
                            f08Var = new th2(k63Var, list2, (byte) 28);
                        } else {
                            f08Var = k63Var;
                        }
                        return new r63(ju6Var2, this.b, f08Var, this.a, this.d, this.c.G(ju6Var2), this.e, this.f, this.g);
                    }
                };
                this.Y = r1;
                dashMediaSource$Factory2 = r1;
            }
            return dashMediaSource$Factory2.d(ju6Var);
        }
        HlsMediaSource$Factory hlsMediaSource$Factory = this.Z;
        HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
        if (hlsMediaSource$Factory == null) {
            ?? r12 = new y07(extendedDefaultDataSourceFactory) {
                public final wbd a;
                public rb3 b;
                public rlf c;
                public final vy6 i = new vy6();
                public final w6f f = new w6f((byte) 17);
                public final ma3 g = vb3.N;
                public final w9f j = new w9f((byte) 17);
                public final zh7 h = new zh7((byte) 17);
                public final boolean l = true;
                public final long m = -9223372036854775807L;
                public final boolean k = true;
                public byte e = 3;
                public boolean d = true;

                {
                    this.a = new wbd(extendedDefaultDataSourceFactory, (byte) 27);
                }

                @Override
                public final y07 a() {
                    this.d = true;
                    return this;
                }

                @Override
                public final y07 b() {
                    this.e = (byte) 3;
                    return this;
                }

                @Override
                public final y07 c(rlf rlfVar) {
                    this.c = rlfVar;
                    return this;
                }

                @Override
                public final fi5 d(ju6 ju6Var2) {
                    ju6Var2.b.getClass();
                    rb3 rb3Var = this.b;
                    rb3 rb3Var2 = rb3Var;
                    if (rb3Var == null) {
                        ?? obj2 = new Object();
                        obj2.c = new rlf((byte) 17);
                        obj2.b = (byte) 3;
                        this.b = obj2;
                        rb3Var2 = obj2;
                    }
                    rb3 rb3Var3 = rb3Var2;
                    rlf rlfVar = this.c;
                    if (rlfVar != null) {
                        rb3Var3.c = rlfVar;
                    }
                    rb3Var3.a = this.d;
                    rb3Var3.b = this.e;
                    List list2 = ju6Var2.b.e;
                    boolean isEmpty = list2.isEmpty();
                    mi5 mi5Var = this.f;
                    if (!isEmpty) {
                        mi5Var = new uy6(mi5Var, list2, false, (byte) 27);
                    }
                    zr3 G = this.i.G(ju6Var2);
                    this.g.getClass();
                    wbd wbdVar = this.a;
                    w9f w9fVar2 = this.j;
                    return new fi5(ju6Var2, wbdVar, rb3Var3, this.h, G, w9fVar2, new vb3(wbdVar, w9fVar2, mi5Var), this.m, this.k, this.l ? 1 : 0);
                }
            };
            this.Z = r12;
            hlsMediaSource$Factory2 = r12;
        }
        return hlsMediaSource$Factory2.d(ju6Var);
    }

    public void f0() {
        this.J = false;
        b74 b74Var = this.d;
        if (b74Var != null) {
            b74Var.V(false);
        }
        b74 b74Var2 = this.e;
        if (b74Var2 != null) {
            b74Var2.V(false);
        }
        if (this.L != null) {
            this.b0.removeCallbacksAndMessages(null);
            this.L.t(false, null);
        }
    }

    public void g0() {
        this.J = true;
        if (this.y && (!this.I || !this.H)) {
            b74 b74Var = this.d;
            if (b74Var != null) {
                b74Var.V(false);
            }
            b74 b74Var2 = this.e;
            if (b74Var2 != null) {
                b74Var2.V(false);
                return;
            }
            return;
        }
        b74 b74Var3 = this.d;
        if (b74Var3 != null) {
            b74Var3.V(true);
        }
        b74 b74Var4 = this.e;
        if (b74Var4 != null) {
            b74Var4.V(true);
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

    public final void j0(ArrayList arrayList, yhc yhcVar) {
        int i;
        ArrayList arrayList2;
        this.O = arrayList;
        this.P = yhcVar;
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
        if (yhcVar != null && (arrayList2 = this.O) != null) {
            i = arrayList2.indexOf(yhcVar);
        } else {
            i = -1;
        }
        this.e0 = i;
        v0(true, yhcVar);
        if (this.d0) {
            this.e0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        ij6 ij6Var = null;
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
        ij6 ij6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            ij6 ij6Var3 = new ij6(e0(0L, uri3, str3));
            if (i == 0) {
                ij6Var = ij6Var3;
            } else {
                ij6Var2 = ij6Var3;
            }
        }
        this.d.n1(ij6Var, true);
        this.d.a();
        this.e.n1(ij6Var2, true);
        this.e.a();
        l0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        l0.remove(Integer.valueOf(this.a));
        b74 b74Var = this.d;
        if (b74Var != null) {
            b74Var.g1();
            this.d = null;
        }
        b74 b74Var2 = this.e;
        if (b74Var2 != null) {
            b74Var2.g1();
            this.e = null;
        }
        if (this.X) {
            ep7.e().n(this, ep7.K4);
        }
    }

    @Override
    public final void m(t4c t4cVar) {
        yb8 yb8Var = this.i0;
        if (yb8Var != null) {
            gl.d3(yb8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
        this.h0 = -9223372036854775807L;
        this.g0 = -9223372036854775807L;
        zhc zhcVar = this.K;
        if (zhcVar != null) {
            zhcVar.onRenderedFirstFrame(tjVar);
        }
    }

    @Override
    public final void onSeekStarted(tj tjVar) {
        zhc zhcVar = this.K;
        if (zhcVar != null) {
            zhcVar.onSeekStarted(tjVar);
        }
    }

    public final void p0(long j, boolean z) {
        l1a l1aVar;
        b74 b74Var = this.d;
        if (b74Var != null) {
            if (z) {
                l1aVar = l1a.d;
            } else {
                l1aVar = l1a.c;
            }
            b74Var.p1(l1aVar);
            this.d.k1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        l1a l1aVar;
        if (this.d != null) {
            if (runnable != null) {
                this.j0.add(runnable);
            }
            b74 b74Var = this.d;
            if (z) {
                l1aVar = l1a.d;
            } else {
                l1aVar = l1a.c;
            }
            b74Var.p1(l1aVar);
            this.d.k1(j);
        }
    }

    public final void r0(boolean z) {
        int i;
        if (this.W != z) {
            this.W = z;
            b74 b74Var = this.d;
            if (b74Var != null) {
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                b74Var.n0(i);
            }
        }
    }

    public final void s0(boolean z) {
        float f;
        b74 b74Var = this.d;
        float f2 = 1.0f;
        if (b74Var != null) {
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            b74Var.R(f);
        }
        b74 b74Var2 = this.e;
        if (b74Var2 != null) {
            if (z) {
                f2 = 0.0f;
            }
            b74Var2.R(f2);
        }
    }

    public void t0(boolean z) {
        this.J = z;
        if (z && this.y && (!this.I || !this.H)) {
            b74 b74Var = this.d;
            if (b74Var != null) {
                b74Var.V(false);
            }
            b74 b74Var2 = this.e;
            if (b74Var2 != null) {
                b74Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        b74 b74Var3 = this.d;
        if (b74Var3 != null) {
            b74Var3.V(z);
        }
        b74 b74Var4 = this.e;
        if (b74Var4 != null) {
            b74Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            b74 b74Var = this.d;
            if (b74Var != null) {
                float f2 = 1.0f;
                if (f > 1.0f) {
                    f2 = 0.98f;
                }
                b74Var.c(new qh8(f, f2));
            }
        } catch (Exception unused) {
        }
    }

    public final void v0(boolean r21, defpackage.yhc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bic.v0(boolean, yhc):void");
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        b74 b74Var = this.d;
        if (b74Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            b74Var.i0(new nz(i5, 0, i4, 1, false, 0, true), false);
        }
        b74 b74Var2 = this.e;
        if (b74Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            b74Var2.i0(new nz(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            b74 b74Var = this.d;
            if (b74Var == null) {
                return;
            }
            b74Var.r1(surface);
        }
    }

    @Override
    public final void y(tj tjVar, int i) {
        if (i == 1) {
            zhc zhcVar = this.K;
            if (zhcVar != null) {
                zhcVar.onSeekFinished(tjVar);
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
            b74 b74Var = this.d;
            if (b74Var == null) {
                return;
            }
            b74Var.y1();
            if (surfaceView == null) {
                holder = null;
            } else {
                holder = surfaceView.getHolder();
            }
            b74Var.Q(holder);
        }
    }

    @Override
    public final void z(w4c w4cVar) {
        yb8 yb8Var = this.i0;
        if (yb8Var != null) {
            gl.d3(yb8Var);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            b74 b74Var = this.d;
            if (b74Var == null) {
                return;
            }
            b74Var.s1(textureView);
        }
    }

    @Override
    public void onRenderedFirstFrame() {
        this.K.onRenderedFirstFrame();
    }

    @Override
    public final void B(ru6 ru6Var) {
    }

    @Override
    public final void C(ru6 ru6Var) {
    }

    @Override
    public final void E(n64 n64Var) {
    }

    @Override
    public final void G(rb9 rb9Var) {
    }

    @Override
    public final void J(qh8 qh8Var) {
    }

    @Override
    public final void K(bi8 bi8Var) {
    }

    @Override
    public final void L(ch7 ch7Var) {
    }

    @Override
    public final void P(boolean z) {
    }

    @Override
    public final void b(int i) {
    }

    @Override
    public final void c(ci8 ci8Var) {
    }

    @Override
    public final void d(int i) {
    }

    @Override
    public final void e(boolean z) {
    }

    @Override
    public final void f(int i) {
    }

    @Override
    public final void g(int i) {
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void i(nu6 nu6Var) {
    }

    @Override
    public final void j(y93 y93Var) {
    }

    @Override
    public final void l(nz nzVar) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void q(float f) {
    }

    @Override
    public final void s(xic xicVar) {
    }

    @Override
    public final void t(int i) {
    }

    @Override
    public final void u(n64 n64Var) {
    }

    @Override
    public final void v(boolean z) {
    }

    @Override
    public final void x(w43 w43Var) {
    }

    @Override
    public final void D(qub qubVar, int i) {
    }

    @Override
    public final void M(int i, int i2) {
    }

    @Override
    public final void k(b74 b74Var, uy6 uy6Var) {
    }

    @Override
    public final void p(int i, boolean z) {
    }

    @Override
    public final void r(int i, ju6 ju6Var) {
    }

    @Override
    public final void w(tj tjVar, nu6 nu6Var) {
    }

    @Override
    public final void A(int i, ei8 ei8Var, ei8 ei8Var2) {
    }

    @Override
    public final void n(tj tjVar, int i, long j) {
    }

    public bic() {
        this(true, false);
    }
}
