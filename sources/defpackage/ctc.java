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
public class ctc implements oq8, usc, pk, tw7 {
    public static int n0;
    public static final HashSet o0 = new HashSet();
    public static HashMap p0;
    public boolean E;
    public boolean F;
    public Uri G;
    public boolean H;
    public boolean I;
    public boolean J;
    public atc K;
    public wsc L;
    public u59 M;
    public int N;
    public boolean O;
    public ArrayList P;
    public zsc Q;
    public btc R;
    public ArrayList S;
    public Uri T;
    public Uri U;
    public String V;
    public String W;
    public boolean X;
    public boolean Y;
    public final boolean Z;
    public final int a;
    public DashMediaSource$Factory a0;
    public xr3 b;
    public HlsMediaSource$Factory b0;
    public boolean c;
    public f79 c0;
    public o94 d;
    public final Handler d0;
    public o94 e;
    public final boolean e0;
    public final eg3 f;
    public boolean f0;
    public int g0;
    public final ExtendedDefaultDataSourceFactory h;
    public boolean h0;
    public long i0;
    public long j0;
    public long k0;
    public gk8 l0;
    public final ArrayList m0;
    public TextureView n;
    public SurfaceView r;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ctc(boolean z, boolean z2) {
        int i = n0;
        n0 = i + 1;
        this.a = i;
        this.d0 = new Handler(Looper.getMainLooper());
        this.f0 = false;
        this.g0 = -1;
        this.j0 = -9223372036854775807L;
        this.k0 = -9223372036854775807L;
        this.m0 = new ArrayList();
        this.e0 = z2;
        this.h = new ExtendedDefaultDataSourceFactory(a.b, "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
        eg3 eg3Var = new eg3(a.b, new rof((byte) 13));
        this.f = eg3Var;
        if (z2) {
            zf3 zf3Var = eg3Var.f;
            zf3Var.getClass();
            yf3 yf3Var = new yf3(zf3Var);
            yf3Var.I.add(1);
            eg3Var.m(new zf3(yf3Var));
        }
        this.N = 1;
        this.Z = z;
        if (z) {
            xw7.e().a(this, xw7.P4);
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
                        zf4.g(e, true);
                        return false;
                    }
            }
        }
        if (concat != null) {
            HashMap hashMap = p0;
            if (hashMap == null) {
                hashMap = new HashMap();
                p0 = hashMap;
            }
            Boolean bool = (Boolean) hashMap.get(concat);
            if (bool != null) {
                return bool.booleanValue();
            }
            if (!pk7.e1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && su6.i(codecInfoAt, concat)) {
                        for (String str2 : codecInfoAt.getSupportedTypes()) {
                            if (str2.equalsIgnoreCase(concat)) {
                                p0.put(concat, Boolean.TRUE);
                                return true;
                            }
                        }
                        continue;
                    }
                }
                p0.put(concat, Boolean.FALSE);
                return false;
            }
        }
        return false;
    }

    public static btc O(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ArrayList arrayList2 = ((zsc) obj).d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    btc btcVar = (btc) obj2;
                    if (btcVar.b()) {
                        return btcVar;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        zsc zscVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!pk7.u1(i).n4.h3.f && arrayList != null) {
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
                    zf4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    btc d = btc.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            btc btcVar = (btc) arrayList3.get(i5);
            String str2 = btcVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(btcVar.m) && !"hevc".equals(btcVar.m) && !"h265".equals(btcVar.m) && !"vp9".equals(btcVar.m)) || C0(btcVar.m))) {
                arrayList4.add(btcVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((btc) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            btc btcVar2 = (btc) obj;
            if (btcVar2.b) {
                arrayList6.add(new zsc(btcVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 < size2) {
                        Object obj2 = arrayList6.get(i8);
                        i8++;
                        zscVar = (zsc) obj2;
                        if (!zscVar.a && zscVar.b == btcVar2.i && zscVar.c == btcVar2.j) {
                            break;
                        }
                    } else {
                        zscVar = null;
                        break;
                    }
                }
                if (zscVar != null && !hqa.O0) {
                    zscVar.d.add(btcVar2);
                } else {
                    arrayList6.add(new zsc(btcVar2));
                }
            }
        }
        return arrayList6;
    }

    public static btc a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((zsc) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                btc btcVar = (btc) obj2;
                if (btcVar.b && btcVar.b()) {
                    return btcVar;
                }
            }
        }
        int size3 = arrayList.size();
        btc btcVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((zsc) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                btc btcVar3 = (btc) obj4;
                if (!btcVar3.b && C0(btcVar3.m) && (btcVar2 == null || (i = btcVar3.i * btcVar3.j) > (i2 = btcVar2.i * btcVar2.j) || (i == i2 && btcVar3.l < btcVar2.l))) {
                    btcVar2 = btcVar3;
                }
            }
        }
        if (btcVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((zsc) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    btc btcVar4 = (btc) obj6;
                    if (btcVar2 == null || btcVar2.i * btcVar2.j > btcVar4.i * btcVar4.j || btcVar4.l < btcVar2.l) {
                        btcVar2 = btcVar4;
                    }
                }
            }
        }
        return btcVar2;
    }

    public static btc b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((zsc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                btc btcVar = (btc) obj2;
                if (btcVar.b()) {
                    return btcVar;
                }
            }
        }
        int size3 = arrayList.size();
        btc btcVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((zsc) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                btc btcVar3 = (btc) obj4;
                if (!btcVar3.b && (btcVar2 == null || btcVar2.i * btcVar2.j > btcVar3.i * btcVar3.j || btcVar3.l < btcVar2.l)) {
                    if (btcVar3.i <= 900 && btcVar3.j <= 900) {
                        btcVar2 = btcVar3;
                    }
                }
            }
        }
        if (btcVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((zsc) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    btc btcVar4 = (btc) obj6;
                    if (btcVar2 == null || btcVar2.i * btcVar2.j > btcVar4.i * btcVar4.j || btcVar4.l < btcVar2.l) {
                        btcVar2 = btcVar4;
                    }
                }
            }
        }
        return btcVar2;
    }

    public static void m0(fc7 fc7Var, boolean z) {
        if (fc7Var == null) {
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("media_saved_pos", 0);
        sharedPreferences.edit().putBoolean(fc7.E0(fc7Var.k) + "_" + fc7Var.i1() + "loop", z).apply();
    }

    public static void n0(zsc zscVar, fc7 fc7Var) {
        String str;
        if (fc7Var == null) {
            return;
        }
        long E0 = fc7.E0(fc7Var.k);
        int i1 = fc7Var.i1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (zscVar == null) {
            edit.remove(E0 + "_" + i1 + "q2");
        } else {
            String str2 = E0 + "_" + i1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(zscVar.b);
            sb.append("x");
            sb.append(zscVar.c);
            if (zscVar.a) {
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
        o94 o94Var = this.d;
        if (o94Var != null) {
            o94Var.R(f);
        }
        o94 o94Var2 = this.e;
        if (o94Var2 != null) {
            o94Var2.R(f);
        }
    }

    public final void B0(xr3 xr3Var) {
        this.b = xr3Var;
        o94 o94Var = this.d;
        if (xr3Var != null) {
            o94Var.s0 = new wg2(xr3Var, (byte) 7);
        } else {
            o94Var.s0 = null;
        }
    }

    @Override
    public final void F(a94 a94Var) {
        bm.g3(new pfc(this, a94Var, (byte) 28));
    }

    @Override
    public final void H(int r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ctc.H(int, boolean):void");
    }

    public final void I() {
        int i;
        int i2;
        gf3 gf3Var;
        int i3;
        HashMap hashMap = new HashMap();
        hashMap.put(vq8.c.a, 144179200);
        lg0 lg0Var = new lg0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        we3.a(i2, 0, "bufferForPlaybackMs", "0");
        we3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        we3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        we3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        we3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        we3.a(0, 0, "backBufferDurationMs", "0");
        we3 we3Var = new we3(lg0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        if (this.d == null) {
            if (this.L != null) {
                gf3Var = new xsc(this, a.b);
            } else {
                gf3Var = new gf3(a.b);
            }
            gf3Var.c = true;
            b94 b94Var = new b94(a.b);
            vaf.p(!b94Var.A);
            b94Var.c = new ze3(gf3Var, (byte) 3);
            eg3 eg3Var = this.f;
            vaf.p(!b94Var.A);
            eg3Var.getClass();
            b94Var.e = new ze3(eg3Var, (byte) 2);
            b94Var.b(we3Var);
            vaf.p(!b94Var.A);
            b94Var.C = false;
            o94 a = b94Var.a();
            this.d = a;
            a.i0(new z00(3, 0, 1, 1, false, 0, true), false);
            uc3 uc3Var = this.d.s;
            uc3Var.getClass();
            uc3Var.f.a(this);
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
                        o94 o94Var = this.d;
                        o94Var.y1();
                        o94Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            o94 o94Var2 = this.d;
            if (this.Y) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            o94Var2.n0(i3);
        }
        if (this.y && this.e == null) {
            b94 b94Var2 = new b94(a.b);
            eg3 eg3Var2 = this.f;
            vaf.p(!b94Var2.A);
            eg3Var2.getClass();
            b94Var2.e = new ze3(eg3Var2, (byte) 2);
            b94Var2.b(we3Var);
            vaf.p(!b94Var2.A);
            b94Var2.C = false;
            o94 a2 = b94Var2.a();
            this.e = a2;
            a2.i0(new z00(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new j40(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final long N() {
        o94 o94Var = this.d;
        if (o94Var != null) {
            if (this.w) {
                return o94Var.b0();
            }
            return o94Var.getDuration();
        }
        return 0L;
    }

    public final ak2 Q(String str, String str2, String str3) {
        String str4;
        String str5 = "video/mp4";
        if (this.P == null) {
            if (this.T == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.T.getQueryParameter("mime");
            if (!TextUtils.isEmpty(queryParameter)) {
                str5 = queryParameter;
            }
            yj2 yj2Var = new yj2(str5, this.T, concat);
            yj2Var.e = str2;
            yj2Var.f = str3;
            return new ak2(new zj2(yj2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.P;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((zsc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                btc btcVar = (btc) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(btcVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = btcVar.g;
                if (document != null) {
                    str4 = document.mime_type;
                } else {
                    str4 = null;
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                yj2 yj2Var2 = new yj2(str4, btcVar.d, sb2);
                yj2Var2.e = str2;
                yj2Var2.f = str3;
                int i4 = btcVar.i;
                int i5 = btcVar.j;
                yj2Var2.a = i4;
                yj2Var2.b = i5;
                arrayList.add(new zj2(yj2Var2));
                size = i3;
            }
        }
        ?? obj3 = new Object();
        obj3.a = arrayList;
        return obj3;
    }

    public final TLRPC.Document R() {
        long j;
        ArrayList arrayList;
        btc btcVar;
        TLRPC.Document document;
        o94 o94Var = this.d;
        if (o94Var != null) {
            if (!this.h0 && (btcVar = this.R) != null && (document = btcVar.g) != null) {
                return document;
            }
            o94Var.y1();
            is4 is4Var = o94Var.S;
            if (is4Var == null) {
                j = 0;
            } else {
                j = is4Var.p;
            }
            if (j == 0 && this.h0) {
                j = this.i0;
            }
            if (j != 0 && (arrayList = this.P) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ArrayList arrayList2 = ((zsc) obj).d;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        btc btcVar2 = (btc) obj2;
                        if (btcVar2.c == j) {
                            return btcVar2.g;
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
        long j = this.k0;
        if (j != -9223372036854775807L) {
            return j;
        }
        o94 o94Var = this.d;
        if (o94Var != null) {
            return o94Var.k();
        }
        return 0L;
    }

    public final int T() {
        TLRPC.Document document;
        if (this.g0 == -1) {
            try {
                if (this.f0) {
                    for (int i = 0; i < Y(); i++) {
                        if (Z(i).a) {
                            return i;
                        }
                    }
                }
                if (this.d != null) {
                    if (this.h0) {
                        document = R();
                    } else {
                        document = null;
                    }
                    if (document != null) {
                        for (int i2 = 0; i2 < Y(); i2++) {
                            ArrayList arrayList = Z(i2).d;
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = arrayList.get(i3);
                                i3++;
                                if (((btc) obj).c == document.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    o94 o94Var = this.d;
                    o94Var.y1();
                    is4 is4Var = o94Var.S;
                    if (is4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            zsc Z = Z(i4);
                            if (!Z.a && is4Var.A == Z.b && is4Var.B == Z.c && is4Var.k == ((int) Math.floor(((btc) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                zf4.g(e, true);
                return -1;
            }
        }
        return this.g0;
    }

    public final long U() {
        long j = this.j0;
        if (j != -9223372036854775807L) {
            return j;
        }
        o94 o94Var = this.d;
        if (o94Var != null) {
            return o94Var.getDuration();
        }
        return 0L;
    }

    public final gkb V(gkb gkbVar) {
        gkb gkbVar2 = gkbVar;
        if (gkbVar == null) {
            gkbVar2 = new Object();
        }
        try {
            o94 o94Var = this.d;
            o94Var.y1();
            MediaFormat mediaFormat = ((nu6) o94Var.g[0]).e0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    gkbVar2.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    gkbVar2.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return gkbVar2;
    }

    public final zsc W(Boolean bool) {
        zsc zscVar = null;
        for (int i = 0; i < Y(); i++) {
            zsc Z = Z(i);
            if (Z.a == bool.booleanValue() && (zscVar == null || zscVar.b * zscVar.c < Z.b * Z.c)) {
                zscVar = Z;
            }
        }
        return zscVar;
    }

    public final int Y() {
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final zsc Z(int i) {
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return W(Boolean.FALSE);
        }
        if (i >= 0 && i < arrayList.size()) {
            return (zsc) this.P.get(i);
        }
        return W(Boolean.FALSE);
    }

    @Override
    public final void b(buc bucVar) {
        if (!Objects.equals(bucVar, buc.d)) {
            this.K.onVideoSizeChanged(bucVar.a, bucVar.b, 0, bucVar.c);
        }
    }

    public final boolean c0() {
        if (!this.y || !this.J) {
            o94 o94Var = this.d;
            if (o94Var != null && o94Var.s()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final Uri d0(ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder("#EXTM3U\n#EXT-X-VERSION:6\n#EXT-X-INDEPENDENT-SEGMENTS\n\n");
        this.S = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList3 = ((zsc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                btc btcVar = (btc) obj2;
                long j = btcVar.c;
                Uri uri = btcVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(btcVar.e, btcVar.f);
                if (btcVar.f != null) {
                    this.S.add(btcVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(btcVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(btcVar.i);
                    sb2.append("x");
                    sb2.append(btcVar.j);
                    String str2 = btcVar.m;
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
                        vu8.A(",MIME=\"", str, "\"", sb2);
                    }
                    if (btcVar.b() && btcVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(btcVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(btcVar.a);
                    sb2.append("\"\n");
                    if (btcVar.c()) {
                        sb2.append(btcVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(btcVar.e);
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
        if (i == xw7.P4 && ((ctc) objArr[0]) != this && c0() && !this.E) {
            f0();
        }
    }

    public final bi0 e0(long j, Uri uri, String str) {
        boolean z;
        i07 i07Var;
        k07 k07Var;
        qu3 qu3Var;
        qu3 qu3Var2;
        h07 h07Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        d07 d07Var = new d07();
        g07 g07Var = new g07();
        List list = Collections.EMPTY_LIST;
        jv5 jv5Var = lv5.b;
        gk9 gk9Var = gk9.e;
        i07 i07Var2 = new i07();
        l07 l07Var = l07.d;
        if (g07Var.b != null && g07Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        vaf.p(z);
        if (uri != null) {
            if (g07Var.a != null) {
                h07Var = new h07(g07Var);
            } else {
                h07Var = null;
            }
            i07Var = i07Var2;
            k07Var = new k07(uri, null, h07Var, null, list, null, gk9Var, -9223372036854775807L);
        } else {
            i07Var = i07Var2;
            k07Var = null;
        }
        p07 p07Var = new p07("", new e07(d07Var), k07Var, new j07(i07Var), x07.M, l07Var);
        if (j != 0) {
            f12 f12Var = new f12(this, j, (byte) 16);
            e78 e78Var = new e78(new td3(), (byte) 24);
            Object obj = new Object();
            llf llfVar = new llf((byte) 17);
            p07Var.b.getClass();
            p07Var.b.getClass();
            h07 h07Var2 = p07Var.b.c;
            if (h07Var2 == null) {
                qu3Var2 = qu3.u;
            } else {
                synchronized (obj) {
                    if (!h07Var2.equals(null)) {
                        qu3Var = b57.x(h07Var2);
                    } else {
                        qu3Var = null;
                    }
                    qu3Var.getClass();
                }
                qu3Var2 = qu3Var;
            }
            return new g79(p07Var, f12Var, e78Var, qu3Var2, llfVar, 1048576, null);
        }
        str.getClass();
        if (!str.equals("hls")) {
            if (!str.equals("dash")) {
                f79 f79Var = this.c0;
                if (f79Var == null) {
                    f79Var = new f79(extendedDefaultDataSourceFactory, new td3());
                    this.c0 = f79Var;
                }
                return f79Var.d(p07Var);
            }
            DashMediaSource$Factory dashMediaSource$Factory = this.a0;
            DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
            if (dashMediaSource$Factory == null) {
                ?? r1 = new e77(extendedDefaultDataSourceFactory) {
                    public final a57 a;
                    public final v93 b;
                    public final b57 c;
                    public final mo7 d;
                    public final llf e;
                    public final short f;
                    public final int g;

                    {
                        a57 a57Var = new a57(extendedDefaultDataSourceFactory);
                        this.a = a57Var;
                        this.b = extendedDefaultDataSourceFactory;
                        this.c = new b57();
                        this.e = new llf((byte) 17);
                        this.f = (short) 30000;
                        this.g = 5000000;
                        this.d = new mo7((byte) 17);
                        ((t41) a57Var.c).b = true;
                    }

                    @Override
                    public final e77 a() {
                        ((t41) this.a.c).b = true;
                        return this;
                    }

                    @Override
                    public final e77 b() {
                        Object obj2 = this.a.c;
                        return this;
                    }

                    @Override
                    public final e77 c(gxf gxfVar) {
                        ((t41) this.a.c).c = gxfVar;
                        return this;
                    }

                    @Override
                    public final bi0 d(p07 p07Var2) {
                        q88 q88Var;
                        p07Var2.b.getClass();
                        q88 r83Var = new r83();
                        List list2 = p07Var2.b.e;
                        if (!list2.isEmpty()) {
                            q88Var = new a57(r83Var, list2, false, (byte) 27);
                        } else {
                            q88Var = r83Var;
                        }
                        return new y83(p07Var2, this.b, q88Var, this.a, this.d, this.c.G(p07Var2), this.e, this.f, this.g);
                    }
                };
                this.a0 = r1;
                dashMediaSource$Factory2 = r1;
            }
            return dashMediaSource$Factory2.d(p07Var);
        }
        HlsMediaSource$Factory hlsMediaSource$Factory = this.b0;
        HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
        if (hlsMediaSource$Factory == null) {
            ?? r12 = new e77(extendedDefaultDataSourceFactory) {
                public final mnd a;
                public yd3 b;
                public gxf c;
                public final b57 i = new b57();
                public final lif f = new lif((byte) 17);
                public final tc3 g = de3.N;
                public final llf j = new llf((byte) 17);
                public final mo7 h = new mo7((byte) 17);
                public final boolean l = true;
                public final long m = -9223372036854775807L;
                public final boolean k = true;
                public byte e = 3;
                public boolean d = true;

                {
                    this.a = new mnd(extendedDefaultDataSourceFactory, (byte) 26);
                }

                @Override
                public final e77 a() {
                    this.d = true;
                    return this;
                }

                @Override
                public final e77 b() {
                    this.e = (byte) 3;
                    return this;
                }

                @Override
                public final e77 c(gxf gxfVar) {
                    this.c = gxfVar;
                    return this;
                }

                @Override
                public final do5 d(p07 p07Var2) {
                    p07Var2.b.getClass();
                    yd3 yd3Var = this.b;
                    yd3 yd3Var2 = yd3Var;
                    if (yd3Var == null) {
                        ?? obj2 = new Object();
                        obj2.c = new gxf((byte) 17);
                        obj2.b = (byte) 3;
                        this.b = obj2;
                        yd3Var2 = obj2;
                    }
                    yd3 yd3Var3 = yd3Var2;
                    gxf gxfVar = this.c;
                    if (gxfVar != null) {
                        yd3Var3.c = gxfVar;
                    }
                    yd3Var3.a = this.d;
                    yd3Var3.b = this.e;
                    List list2 = p07Var2.b.e;
                    boolean isEmpty = list2.isEmpty();
                    ko5 ko5Var = this.f;
                    if (!isEmpty) {
                        ko5Var = new vj2(ko5Var, list2, (byte) 29);
                    }
                    qu3 G = this.i.G(p07Var2);
                    this.g.getClass();
                    mnd mndVar = this.a;
                    llf llfVar2 = this.j;
                    return new do5(p07Var2, mndVar, yd3Var3, this.h, G, llfVar2, new de3(mndVar, llfVar2, ko5Var), this.m, this.k, this.l ? 1 : 0);
                }
            };
            this.b0 = r12;
            hlsMediaSource$Factory2 = r12;
        }
        return hlsMediaSource$Factory2.d(p07Var);
    }

    public void f0() {
        this.J = false;
        o94 o94Var = this.d;
        if (o94Var != null) {
            o94Var.V(false);
        }
        o94 o94Var2 = this.e;
        if (o94Var2 != null) {
            o94Var2.V(false);
        }
        if (this.L != null) {
            this.d0.removeCallbacksAndMessages(null);
            this.L.D(false, null);
        }
    }

    public void g0() {
        this.J = true;
        if (this.y && (!this.I || !this.H)) {
            o94 o94Var = this.d;
            if (o94Var != null) {
                o94Var.V(false);
            }
            o94 o94Var2 = this.e;
            if (o94Var2 != null) {
                o94Var2.V(false);
                return;
            }
            return;
        }
        o94 o94Var3 = this.d;
        if (o94Var3 != null) {
            o94Var3.V(true);
        }
        o94 o94Var4 = this.e;
        if (o94Var4 != null) {
            o94Var4.V(true);
        }
    }

    public final void h0(long j, Uri uri, String str) {
        String str2 = null;
        this.P = null;
        this.Q = null;
        this.R = null;
        this.i0 = 0L;
        this.T = uri;
        this.V = str;
        this.U = null;
        this.W = null;
        boolean z = false;
        this.X = false;
        this.f0 = false;
        this.h0 = false;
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

    public final void j0(ArrayList arrayList, zsc zscVar) {
        int i;
        ArrayList arrayList2;
        this.P = arrayList;
        this.Q = zscVar;
        this.R = null;
        this.i0 = 0L;
        this.T = null;
        this.V = "hls";
        this.U = null;
        this.W = null;
        this.X = false;
        this.f0 = false;
        this.H = false;
        this.y = false;
        this.G = null;
        this.w = true;
        I();
        this.h0 = false;
        if (zscVar != null && (arrayList2 = this.P) != null) {
            i = arrayList2.indexOf(zscVar);
        } else {
            i = -1;
        }
        this.g0 = i;
        v0(true, zscVar);
        if (this.f0) {
            this.g0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        op6 op6Var = null;
        this.P = null;
        this.Q = null;
        this.R = null;
        this.i0 = 0L;
        this.T = uri;
        this.U = uri2;
        this.V = str;
        this.W = str2;
        this.X = true;
        this.h0 = false;
        this.y = true;
        this.I = false;
        this.H = false;
        I();
        op6 op6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            op6 op6Var3 = new op6(e0(0L, uri3, str3));
            if (i == 0) {
                op6Var = op6Var3;
            } else {
                op6Var2 = op6Var3;
            }
        }
        this.d.n1(op6Var, true);
        this.d.a();
        this.e.n1(op6Var2, true);
        this.e.a();
        o0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        o0.remove(Integer.valueOf(this.a));
        o94 o94Var = this.d;
        if (o94Var != null) {
            o94Var.g1();
            this.d = null;
        }
        o94 o94Var2 = this.e;
        if (o94Var2 != null) {
            o94Var2.g1();
            this.e = null;
        }
        if (this.Z) {
            xw7.e().n(this, xw7.P4);
        }
    }

    @Override
    public final void m(bfc bfcVar) {
        gk8 gk8Var = this.l0;
        if (gk8Var != null) {
            bm.g3(gk8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
        this.k0 = -9223372036854775807L;
        this.j0 = -9223372036854775807L;
        atc atcVar = this.K;
        if (atcVar != null) {
            atcVar.onRenderedFirstFrame(okVar);
        }
    }

    @Override
    public final void onSeekStarted(ok okVar) {
        atc atcVar = this.K;
        if (atcVar != null) {
            atcVar.onSeekStarted(okVar);
        }
    }

    public final void p0(long j, boolean z) {
        w9a w9aVar;
        o94 o94Var = this.d;
        if (o94Var != null) {
            if (z) {
                w9aVar = w9a.d;
            } else {
                w9aVar = w9a.c;
            }
            o94Var.p1(w9aVar);
            this.d.k1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        w9a w9aVar;
        if (this.d != null) {
            if (runnable != null) {
                this.m0.add(runnable);
            }
            o94 o94Var = this.d;
            if (z) {
                w9aVar = w9a.d;
            } else {
                w9aVar = w9a.c;
            }
            o94Var.p1(w9aVar);
            this.d.k1(j);
        }
    }

    public final void r0(boolean z) {
        int i;
        if (this.Y != z) {
            this.Y = z;
            o94 o94Var = this.d;
            if (o94Var != null) {
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                o94Var.n0(i);
            }
        }
    }

    public final void s0(boolean z) {
        float f;
        o94 o94Var = this.d;
        float f2 = 1.0f;
        if (o94Var != null) {
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            o94Var.R(f);
        }
        o94 o94Var2 = this.e;
        if (o94Var2 != null) {
            if (z) {
                f2 = 0.0f;
            }
            o94Var2.R(f2);
        }
    }

    public void t0(boolean z) {
        this.J = z;
        if (z && this.y && (!this.I || !this.H)) {
            o94 o94Var = this.d;
            if (o94Var != null) {
                o94Var.V(false);
            }
            o94 o94Var2 = this.e;
            if (o94Var2 != null) {
                o94Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        o94 o94Var3 = this.d;
        if (o94Var3 != null) {
            o94Var3.V(z);
        }
        o94 o94Var4 = this.e;
        if (o94Var4 != null) {
            o94Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            o94 o94Var = this.d;
            if (o94Var != null) {
                float f2 = 1.0f;
                if (f > 1.0f) {
                    f2 = 0.98f;
                }
                o94Var.b(new bq8(f, f2));
            }
        } catch (Exception unused) {
        }
    }

    public final void v0(boolean r21, defpackage.zsc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ctc.v0(boolean, zsc):void");
    }

    @Override
    public final void w(ok okVar, t07 t07Var) {
        is4 is4Var;
        int i = t07Var.b;
        if ((i == 0 || i == 2) && (is4Var = t07Var.c) != null) {
            long j = is4Var.p;
            if (j != 0 && j != this.i0) {
                this.i0 = j;
                gk8 gk8Var = this.l0;
                if (gk8Var != null) {
                    bm.g3(gk8Var);
                }
            }
        }
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        o94 o94Var = this.d;
        if (o94Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            o94Var.i0(new z00(i5, 0, i4, 1, false, 0, true), false);
        }
        o94 o94Var2 = this.e;
        if (o94Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            o94Var2.i0(new z00(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            o94 o94Var = this.d;
            if (o94Var == null) {
                return;
            }
            o94Var.r1(surface);
        }
    }

    @Override
    public final void y(ok okVar, int i) {
        if (i == 1) {
            atc atcVar = this.K;
            if (atcVar != null) {
                atcVar.onSeekFinished(okVar);
            }
            ArrayList arrayList = this.m0;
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
            o94 o94Var = this.d;
            if (o94Var == null) {
                return;
            }
            o94Var.y1();
            if (surfaceView == null) {
                holder = null;
            } else {
                holder = surfaceView.getHolder();
            }
            o94Var.Q(holder);
        }
    }

    @Override
    public final void z(dfc dfcVar) {
        gk8 gk8Var = this.l0;
        if (gk8Var != null) {
            bm.g3(gk8Var);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            o94 o94Var = this.d;
            if (o94Var == null) {
                return;
            }
            o94Var.s1(textureView);
        }
    }

    @Override
    public void onRenderedFirstFrame() {
        this.K.onRenderedFirstFrame();
    }

    @Override
    public final void B(x07 x07Var) {
    }

    @Override
    public final void C(x07 x07Var) {
    }

    @Override
    public final void E(a94 a94Var) {
    }

    @Override
    public final void G(gk9 gk9Var) {
    }

    @Override
    public final void J(bq8 bq8Var) {
    }

    @Override
    public final void K(mq8 mq8Var) {
    }

    @Override
    public final void L(pn7 pn7Var) {
    }

    @Override
    public final void P(boolean z) {
    }

    @Override
    public final void a(t07 t07Var) {
    }

    @Override
    public final void c(int i) {
    }

    @Override
    public final void d(nq8 nq8Var) {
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
    public final void i(int i) {
    }

    @Override
    public final void j(fc3 fc3Var) {
    }

    @Override
    public final void l(z00 z00Var) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void q(float f) {
    }

    @Override
    public final void s(buc bucVar) {
    }

    @Override
    public final void t(int i) {
    }

    @Override
    public final void u(a94 a94Var) {
    }

    @Override
    public final void v(boolean z) {
    }

    @Override
    public final void x(d73 d73Var) {
    }

    @Override
    public final void D(y4c y4cVar, int i) {
    }

    @Override
    public final void M(int i, int i2) {
    }

    @Override
    public final void k(o94 o94Var, a57 a57Var) {
    }

    @Override
    public final void p(int i, boolean z) {
    }

    @Override
    public final void r(int i, p07 p07Var) {
    }

    @Override
    public final void A(int i, pq8 pq8Var, pq8 pq8Var2) {
    }

    @Override
    public final void n(ok okVar, int i, long j) {
    }

    public ctc() {
        this(true, false);
    }
}
