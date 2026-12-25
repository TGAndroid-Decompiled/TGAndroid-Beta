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
public class a1d implements cw8, e0d, ql, r28 {
    public static int s0;
    public static final HashSet t0 = new HashSet();
    public static HashMap u0;
    public boolean H;
    public boolean I;
    public Uri J;
    public boolean K;
    public boolean L;
    public boolean M;
    public y0d N;
    public u0d O;
    public lb9 P;
    public int Q;
    public boolean R;
    public ArrayList S;
    public x0d T;
    public z0d U;
    public ArrayList V;
    public Uri W;
    public Uri X;
    public String Y;
    public String Z;
    public final int a;
    public boolean a0;
    public ov3 b;
    public boolean b0;
    public boolean c;
    public final boolean c0;
    public yd4 d;
    public DashMediaSource$Factory d0;
    public yd4 e;
    public HlsMediaSource$Factory e0;
    public final ij3 f;
    public vc9 f0;
    public final Handler g0;
    public final ExtendedDefaultDataSourceFactory h;
    public final boolean h0;
    public List i0;
    public j2b j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public TextureView n;
    public long n0;
    public long o0;
    public long p0;
    public vp8 q0;
    public SurfaceView r;
    public final ArrayList r0;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public a1d(boolean z, boolean z2) {
        int i = s0;
        s0 = i + 1;
        this.a = i;
        this.g0 = new Handler(Looper.getMainLooper());
        this.k0 = false;
        this.l0 = -1;
        this.o0 = -9223372036854775807L;
        this.p0 = -9223372036854775807L;
        this.r0 = new ArrayList();
        this.h0 = z2;
        this.h = new ExtendedDefaultDataSourceFactory(a.b, "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
        ij3 ij3Var = new ij3(a.b, new f6g((byte) 13));
        this.f = ij3Var;
        if (z2) {
            dj3 dj3Var = ij3Var.f;
            dj3Var.getClass();
            cj3 cj3Var = new cj3(dj3Var);
            cj3Var.I.add(1);
            ij3Var.m(new dj3(cj3Var));
        }
        this.Q = 1;
        this.c0 = z;
        if (z) {
            v28.e().a(this, v28.Q4);
        }
    }

    public static boolean D0(String str) {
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
                        rk4.g(e, true);
                        return false;
                    }
            }
        }
        if (concat != null) {
            HashMap hashMap = u0;
            if (hashMap == null) {
                hashMap = new HashMap();
                u0 = hashMap;
            }
            Boolean bool = (Boolean) hashMap.get(concat);
            if (bool != null) {
                return bool.booleanValue();
            }
            if (!cq7.g1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && i07.i(codecInfoAt, concat)) {
                        for (String str2 : codecInfoAt.getSupportedTypes()) {
                            if (str2.equalsIgnoreCase(concat)) {
                                u0.put(concat, Boolean.TRUE);
                                return true;
                            }
                        }
                        continue;
                    }
                }
                u0.put(concat, Boolean.FALSE);
                return false;
            }
        }
        return false;
    }

    public static z0d O(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ArrayList arrayList2 = ((x0d) obj).d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    z0d z0dVar = (z0d) obj2;
                    if (z0dVar.b()) {
                        return z0dVar;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        x0d x0dVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!cq7.w1(i).r4.h3.f && arrayList != null) {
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
                    rk4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    z0d d = z0d.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                rk4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            z0d z0dVar = (z0d) arrayList3.get(i5);
            String str2 = z0dVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(z0dVar.m) && !"hevc".equals(z0dVar.m) && !"h265".equals(z0dVar.m) && !"vp9".equals(z0dVar.m)) || D0(z0dVar.m))) {
                arrayList4.add(z0dVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((z0d) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            z0d z0dVar2 = (z0d) obj;
            if (z0dVar2.b) {
                arrayList6.add(new x0d(z0dVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 < size2) {
                        Object obj2 = arrayList6.get(i8);
                        i8++;
                        x0dVar = (x0d) obj2;
                        if (!x0dVar.a && x0dVar.b == z0dVar2.i && x0dVar.c == z0dVar2.j) {
                            break;
                        }
                    } else {
                        x0dVar = null;
                        break;
                    }
                }
                if (x0dVar != null && !xwa.N0) {
                    x0dVar.d.add(z0dVar2);
                } else {
                    arrayList6.add(new x0d(z0dVar2));
                }
            }
        }
        return arrayList6;
    }

    public static z0d a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((x0d) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                z0d z0dVar = (z0d) obj2;
                if (z0dVar.b && z0dVar.b()) {
                    return z0dVar;
                }
            }
        }
        int size3 = arrayList.size();
        z0d z0dVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((x0d) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                z0d z0dVar3 = (z0d) obj4;
                if (!z0dVar3.b && D0(z0dVar3.m) && (z0dVar2 == null || (i = z0dVar3.i * z0dVar3.j) > (i2 = z0dVar2.i * z0dVar2.j) || (i == i2 && z0dVar3.l < z0dVar2.l))) {
                    z0dVar2 = z0dVar3;
                }
            }
        }
        if (z0dVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((x0d) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    z0d z0dVar4 = (z0d) obj6;
                    if (z0dVar2 == null || z0dVar2.i * z0dVar2.j > z0dVar4.i * z0dVar4.j || z0dVar4.l < z0dVar2.l) {
                        z0dVar2 = z0dVar4;
                    }
                }
            }
        }
        return z0dVar2;
    }

    public static z0d b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((x0d) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                z0d z0dVar = (z0d) obj2;
                if (z0dVar.b()) {
                    return z0dVar;
                }
            }
        }
        int size3 = arrayList.size();
        z0d z0dVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((x0d) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                z0d z0dVar3 = (z0d) obj4;
                if (!z0dVar3.b && (z0dVar2 == null || z0dVar2.i * z0dVar2.j > z0dVar3.i * z0dVar3.j || z0dVar3.l < z0dVar2.l)) {
                    if (z0dVar3.i <= 900 && z0dVar3.j <= 900) {
                        z0dVar2 = z0dVar3;
                    }
                }
            }
        }
        if (z0dVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((x0d) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    z0d z0dVar4 = (z0d) obj6;
                    if (z0dVar2 == null || z0dVar2.i * z0dVar2.j > z0dVar4.i * z0dVar4.j || z0dVar4.l < z0dVar2.l) {
                        z0dVar2 = z0dVar4;
                    }
                }
            }
        }
        return z0dVar2;
    }

    public static void m0(qh7 qh7Var, boolean z) {
        if (qh7Var == null) {
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("media_saved_pos", 0);
        sharedPreferences.edit().putBoolean(qh7.E0(qh7Var.k) + "_" + qh7Var.i1() + "loop", z).apply();
    }

    public static void n0(x0d x0dVar, qh7 qh7Var) {
        String str;
        if (qh7Var == null) {
            return;
        }
        long E0 = qh7.E0(qh7Var.k);
        int i1 = qh7Var.i1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (x0dVar == null) {
            edit.remove(E0 + "_" + i1 + "q2");
        } else {
            String str2 = E0 + "_" + i1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(x0dVar.b);
            sb.append("x");
            sb.append(x0dVar.c);
            if (x0dVar.a) {
                str = "s";
            } else {
                str = "";
            }
            sb.append(str);
            edit.putString(str2, sb.toString());
        }
        edit.apply();
    }

    @Override
    public final void A(tlc tlcVar) {
        vp8 vp8Var = this.q0;
        if (vp8Var != null) {
            cn.g3(vp8Var);
        }
    }

    public final void A0(List list) {
        this.i0 = list;
        if (this.j0 == null && list != null && !list.isEmpty()) {
            this.j0 = new j2b();
        }
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            yd4Var.r1(list);
            j2b j2bVar = this.j0;
            if (j2bVar != null) {
                this.d.s1(j2bVar);
            }
        }
    }

    public final void B0(float f) {
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            yd4Var.R(f);
        }
        yd4 yd4Var2 = this.e;
        if (yd4Var2 != null) {
            yd4Var2.R(f);
        }
    }

    public final void C0(ov3 ov3Var) {
        this.b = ov3Var;
        yd4 yd4Var = this.d;
        if (ov3Var != null) {
            yd4Var.s0 = new bj2(ov3Var, (byte) 6);
        } else {
            yd4Var.s0 = null;
        }
    }

    @Override
    public final void G(hd4 hd4Var) {
        cn.g3(new yvc(this, hd4Var, (byte) 11));
    }

    @Override
    public final void I(int r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a1d.I(int, boolean):void");
    }

    public final long J() {
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            if (this.w) {
                return yd4Var.b0();
            }
            return yd4Var.getDuration();
        }
        return 0L;
    }

    public final em2 Q(String str, String str2, String str3) {
        String str4;
        String str5 = "video/mp4";
        if (this.S == null) {
            if (this.W == null) {
                return null;
            }
            String concat = "/mtproto_".concat(str);
            String queryParameter = this.W.getQueryParameter("mime");
            if (!TextUtils.isEmpty(queryParameter)) {
                str5 = queryParameter;
            }
            cm2 cm2Var = new cm2(str5, this.W, concat);
            cm2Var.e = str2;
            cm2Var.f = str3;
            return new em2(new dm2(cm2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.S;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((x0d) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                z0d z0dVar = (z0d) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(z0dVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = z0dVar.g;
                if (document != null) {
                    str4 = document.mime_type;
                } else {
                    str4 = null;
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                cm2 cm2Var2 = new cm2(str4, z0dVar.d, sb2);
                cm2Var2.e = str2;
                cm2Var2.f = str3;
                int i4 = z0dVar.i;
                int i5 = z0dVar.j;
                cm2Var2.a = i4;
                cm2Var2.b = i5;
                arrayList.add(new dm2(cm2Var2));
                size = i3;
            }
        }
        return new em2(arrayList);
    }

    public final TLRPC.Document R() {
        long j;
        ArrayList arrayList;
        z0d z0dVar;
        TLRPC.Document document;
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            if (!this.m0 && (z0dVar = this.U) != null && (document = z0dVar.g) != null) {
                return document;
            }
            yd4Var.B1();
            gx4 gx4Var = yd4Var.S;
            if (gx4Var == null) {
                j = 0;
            } else {
                j = gx4Var.p;
            }
            if (j == 0 && this.m0) {
                j = this.n0;
            }
            if (j != 0 && (arrayList = this.S) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ArrayList arrayList2 = ((x0d) obj).d;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        z0d z0dVar2 = (z0d) obj2;
                        if (z0dVar2.c == j) {
                            return z0dVar2.g;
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
        long j = this.p0;
        if (j != -9223372036854775807L) {
            return j;
        }
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            return yd4Var.k();
        }
        return 0L;
    }

    public final int T() {
        TLRPC.Document document;
        if (this.l0 == -1) {
            try {
                if (this.k0) {
                    for (int i = 0; i < Y(); i++) {
                        if (Z(i).a) {
                            return i;
                        }
                    }
                }
                if (this.d != null) {
                    if (this.m0) {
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
                                if (((z0d) obj).c == document.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    yd4 yd4Var = this.d;
                    yd4Var.B1();
                    gx4 gx4Var = yd4Var.S;
                    if (gx4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            x0d Z = Z(i4);
                            if (!Z.a && gx4Var.A == Z.b && gx4Var.B == Z.c && gx4Var.k == ((int) Math.floor(((z0d) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                rk4.g(e, true);
                return -1;
            }
        }
        return this.l0;
    }

    public final long U() {
        long j = this.o0;
        if (j != -9223372036854775807L) {
            return j;
        }
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            return yd4Var.getDuration();
        }
        return 0L;
    }

    public final brb V(brb brbVar) {
        brb brbVar2 = brbVar;
        if (brbVar == null) {
            brbVar2 = new Object();
        }
        try {
            yd4 yd4Var = this.d;
            yd4Var.B1();
            MediaFormat mediaFormat = ((c07) yd4Var.g[0]).h0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    brbVar2.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    brbVar2.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return brbVar2;
    }

    public final x0d W(Boolean bool) {
        x0d x0dVar = null;
        for (int i = 0; i < Y(); i++) {
            x0d Z = Z(i);
            if (Z.a == bool.booleanValue() && (x0dVar == null || x0dVar.b * x0dVar.c < Z.b * Z.c)) {
                x0dVar = Z;
            }
        }
        return x0dVar;
    }

    public final int Y() {
        ArrayList arrayList = this.S;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final x0d Z(int i) {
        ArrayList arrayList = this.S;
        if (arrayList == null) {
            return W(Boolean.FALSE);
        }
        if (i >= 0 && i < arrayList.size()) {
            return (x0d) this.S.get(i);
        }
        return W(Boolean.FALSE);
    }

    @Override
    public final void b(a2d a2dVar) {
        if (!Objects.equals(a2dVar, a2d.d)) {
            this.N.onVideoSizeChanged(a2dVar.a, a2dVar.b, 0, a2dVar.c);
        }
    }

    public final boolean c0() {
        if (!this.y || !this.M) {
            yd4 yd4Var = this.d;
            if (yd4Var != null && yd4Var.s()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final Uri d0(ArrayList arrayList) {
        String str;
        StringBuilder sb = new StringBuilder("#EXTM3U\n#EXT-X-VERSION:6\n#EXT-X-INDEPENDENT-SEGMENTS\n\n");
        this.V = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList3 = ((x0d) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                z0d z0dVar = (z0d) obj2;
                long j = z0dVar.c;
                Uri uri = z0dVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(z0dVar.e, z0dVar.f);
                if (z0dVar.f != null) {
                    this.V.add(z0dVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(z0dVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(z0dVar.i);
                    sb2.append("x");
                    sb2.append(z0dVar.j);
                    String str2 = z0dVar.m;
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
                        k09.A(",MIME=\"", str, "\"", sb2);
                    }
                    if (z0dVar.b() && z0dVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(z0dVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(z0dVar.a);
                    sb2.append("\"\n");
                    if (z0dVar.c()) {
                        sb2.append(z0dVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(z0dVar.e);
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
        if (i == v28.Q4 && ((a1d) objArr[0]) != this && c0() && !this.H) {
            f0();
        }
    }

    public final nj0 e0(long j, Uri uri, String str) {
        boolean z;
        w57 w57Var;
        y57 y57Var;
        jy3 jy3Var;
        jy3 jy3Var2;
        v57 v57Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        r57 r57Var = new r57();
        u57 u57Var = new u57();
        List list = Collections.EMPTY_LIST;
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        w57 w57Var2 = new w57();
        z57 z57Var = z57.d;
        if (u57Var.b != null && u57Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        tjf.q(z);
        if (uri != null) {
            if (u57Var.a != null) {
                v57Var = new v57(u57Var);
            } else {
                v57Var = null;
            }
            w57Var = w57Var2;
            y57Var = new y57(uri, null, v57Var, null, list, null, zp9Var, -9223372036854775807L);
        } else {
            w57Var = w57Var2;
            y57Var = null;
        }
        d67 d67Var = new d67("", new s57(r57Var), y57Var, new x57(w57Var), l67.M, z57Var);
        if (j != 0) {
            j32 j32Var = new j32(this, j, (byte) 16);
            dc8 dc8Var = new dc8(new wg3(), (byte) 25);
            Object obj = new Object();
            ?? obj2 = new Object();
            d67Var.b.getClass();
            d67Var.b.getClass();
            v57 v57Var2 = d67Var.b.c;
            if (v57Var2 == null) {
                jy3Var2 = jy3.u;
            } else {
                synchronized (obj) {
                    if (!v57Var2.equals(null)) {
                        jy3Var = z63.j(v57Var2);
                    } else {
                        jy3Var = null;
                    }
                    jy3Var.getClass();
                }
                jy3Var2 = jy3Var;
            }
            return new wc9(d67Var, j32Var, dc8Var, jy3Var2, obj2, 1048576, null);
        }
        str.getClass();
        if (!str.equals("hls")) {
            if (!str.equals("dash")) {
                vc9 vc9Var = this.f0;
                if (vc9Var == null) {
                    vc9Var = new vc9(extendedDefaultDataSourceFactory, new wg3());
                    this.f0 = vc9Var;
                }
                return vc9Var.d(d67Var);
            }
            DashMediaSource$Factory dashMediaSource$Factory = this.d0;
            DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
            if (dashMediaSource$Factory == null) {
                ?? r1 = new pc7(extendedDefaultDataSourceFactory) {
                    public final zl2 a;
                    public final ic3 b;
                    public final z63 c;
                    public final fo2 d;
                    public final jxe e;
                    public final short f;
                    public final int g;

                    {
                        zl2 zl2Var = new zl2(extendedDefaultDataSourceFactory);
                        this.a = zl2Var;
                        this.b = extendedDefaultDataSourceFactory;
                        this.c = new z63((byte) 3);
                        this.e = new Object();
                        this.f = (short) 30000;
                        this.g = 5000000;
                        this.d = new fo2((byte) 18);
                        ((l61) zl2Var.c).b = true;
                    }

                    @Override
                    public final pc7 a() {
                        ((l61) this.a.c).b = true;
                        return this;
                    }

                    @Override
                    public final pc7 b(ntf ntfVar) {
                        ((l61) this.a.c).c = ntfVar;
                        return this;
                    }

                    @Override
                    public final pc7 c() {
                        Object obj3 = this.a.c;
                        return this;
                    }

                    @Override
                    public final nj0 d(d67 d67Var2) {
                        ce8 ce8Var;
                        d67Var2.b.getClass();
                        ce8 eb3Var = new eb3();
                        List list2 = d67Var2.b.e;
                        if (!list2.isEmpty()) {
                            ce8Var = new zl2(eb3Var, list2, false, (byte) 29);
                        } else {
                            ce8Var = eb3Var;
                        }
                        return new lb3(d67Var2, this.b, ce8Var, this.a, this.d, this.c.q(d67Var2), this.e, this.f, this.g);
                    }
                };
                this.d0 = r1;
                dashMediaSource$Factory2 = r1;
            }
            return dashMediaSource$Factory2.d(d67Var);
        }
        HlsMediaSource$Factory hlsMediaSource$Factory = this.e0;
        HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
        if (hlsMediaSource$Factory == null) {
            ?? r12 = new pc7(extendedDefaultDataSourceFactory) {
                public final ob5 a;
                public bh3 b;
                public ntf c;
                public final z63 i = new z63((byte) 3);
                public final zt7 f = new Object();
                public final kf3 g = fh3.Q;
                public final jxe j = new Object();
                public final fo2 h = new fo2((byte) 18);
                public final boolean l = true;
                public final long m = -9223372036854775807L;
                public final boolean k = true;
                public byte e = 3;
                public boolean d = true;

                {
                    this.a = new ob5(extendedDefaultDataSourceFactory);
                }

                @Override
                public final pc7 a() {
                    this.d = true;
                    return this;
                }

                @Override
                public final pc7 b(ntf ntfVar) {
                    this.c = ntfVar;
                    return this;
                }

                @Override
                public final pc7 c() {
                    this.e = (byte) 3;
                    return this;
                }

                @Override
                public final nt5 d(d67 d67Var2) {
                    d67Var2.b.getClass();
                    bh3 bh3Var = this.b;
                    bh3 bh3Var2 = bh3Var;
                    if (bh3Var == null) {
                        ?? obj3 = new Object();
                        obj3.c = new ntf((byte) 18);
                        obj3.b = (byte) 3;
                        this.b = obj3;
                        bh3Var2 = obj3;
                    }
                    bh3 bh3Var3 = bh3Var2;
                    ntf ntfVar = this.c;
                    if (ntfVar != null) {
                        bh3Var3.c = ntfVar;
                    }
                    bh3Var3.a = this.d;
                    bh3Var3.b = this.e;
                    List list2 = d67Var2.b.e;
                    boolean isEmpty = list2.isEmpty();
                    ut5 ut5Var = this.f;
                    if (!isEmpty) {
                        ut5Var = new yi4(ut5Var, list2, (byte) 1);
                    }
                    jy3 q = this.i.q(d67Var2);
                    this.g.getClass();
                    ob5 ob5Var = this.a;
                    jxe jxeVar = this.j;
                    return new nt5(d67Var2, ob5Var, bh3Var3, this.h, q, jxeVar, new fh3(ob5Var, jxeVar, ut5Var), this.m, this.k, this.l ? 1 : 0);
                }
            };
            this.e0 = r12;
            hlsMediaSource$Factory2 = r12;
        }
        return hlsMediaSource$Factory2.d(d67Var);
    }

    public void f0() {
        this.M = false;
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            yd4Var.V(false);
        }
        yd4 yd4Var2 = this.e;
        if (yd4Var2 != null) {
            yd4Var2.V(false);
        }
        if (this.O != null) {
            this.g0.removeCallbacksAndMessages(null);
            this.O.M(false, null);
        }
    }

    public void g0() {
        this.M = true;
        if (this.y && (!this.L || !this.K)) {
            yd4 yd4Var = this.d;
            if (yd4Var != null) {
                yd4Var.V(false);
            }
            yd4 yd4Var2 = this.e;
            if (yd4Var2 != null) {
                yd4Var2.V(false);
                return;
            }
            return;
        }
        yd4 yd4Var3 = this.d;
        if (yd4Var3 != null) {
            yd4Var3.V(true);
        }
        yd4 yd4Var4 = this.e;
        if (yd4Var4 != null) {
            yd4Var4.V(true);
        }
    }

    public final void h0(long j, Uri uri, String str) {
        String str2 = null;
        this.S = null;
        this.T = null;
        this.U = null;
        this.n0 = 0L;
        this.W = uri;
        this.Y = str;
        this.X = null;
        this.Z = null;
        boolean z = false;
        this.a0 = false;
        this.k0 = false;
        this.m0 = false;
        this.K = false;
        this.y = false;
        this.J = uri;
        if (uri != null) {
            str2 = uri.getScheme();
        }
        if (str2 != null && !str2.startsWith("file")) {
            z = true;
        }
        this.w = z;
        z();
        this.d.o1(e0(j, uri, str), true);
        this.d.d();
    }

    public final void i0(Uri uri, String str) {
        h0(0L, uri, str);
    }

    public final void j0(ArrayList arrayList, x0d x0dVar) {
        int i;
        ArrayList arrayList2;
        this.S = arrayList;
        this.T = x0dVar;
        this.U = null;
        this.n0 = 0L;
        this.W = null;
        this.Y = "hls";
        this.X = null;
        this.Z = null;
        this.a0 = false;
        this.k0 = false;
        this.K = false;
        this.y = false;
        this.J = null;
        this.w = true;
        z();
        this.m0 = false;
        if (x0dVar != null && (arrayList2 = this.S) != null) {
            i = arrayList2.indexOf(x0dVar);
        } else {
            i = -1;
        }
        this.l0 = i;
        v0(true, x0dVar);
        if (this.k0) {
            this.l0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        nv6 nv6Var = null;
        this.S = null;
        this.T = null;
        this.U = null;
        this.n0 = 0L;
        this.W = uri;
        this.X = uri2;
        this.Y = str;
        this.Z = str2;
        this.a0 = true;
        this.m0 = false;
        this.y = true;
        this.L = false;
        this.K = false;
        z();
        nv6 nv6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            nv6 nv6Var3 = new nv6(e0(0L, uri3, str3));
            if (i == 0) {
                nv6Var = nv6Var3;
            } else {
                nv6Var2 = nv6Var3;
            }
        }
        this.d.o1(nv6Var, true);
        this.d.d();
        this.e.o1(nv6Var2, true);
        this.e.d();
        t0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        t0.remove(Integer.valueOf(this.a));
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            yd4Var.h1();
            this.d = null;
        }
        yd4 yd4Var2 = this.e;
        if (yd4Var2 != null) {
            yd4Var2.h1();
            this.e = null;
        }
        if (this.c0) {
            v28.e().n(this, v28.Q4);
        }
    }

    @Override
    public final void n(qlc qlcVar) {
        vp8 vp8Var = this.q0;
        if (vp8Var != null) {
            cn.g3(vp8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override
    public final void onRenderedFirstFrame(pl plVar) {
        this.p0 = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        y0d y0dVar = this.N;
        if (y0dVar != null) {
            y0dVar.onRenderedFirstFrame(plVar);
        }
    }

    @Override
    public final void onSeekStarted(pl plVar) {
        y0d y0dVar = this.N;
        if (y0dVar != null) {
            y0dVar.onSeekStarted(plVar);
        }
    }

    public final void p0(long j, boolean z) {
        jga jgaVar;
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            if (z) {
                jgaVar = jga.d;
            } else {
                jgaVar = jga.c;
            }
            yd4Var.q1(jgaVar);
            this.d.l1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        jga jgaVar;
        if (this.d != null) {
            if (runnable != null) {
                this.r0.add(runnable);
            }
            yd4 yd4Var = this.d;
            if (z) {
                jgaVar = jga.d;
            } else {
                jgaVar = jga.c;
            }
            yd4Var.q1(jgaVar);
            this.d.l1(j);
        }
    }

    public final void r0(boolean z) {
        int i;
        if (this.b0 != z) {
            this.b0 = z;
            yd4 yd4Var = this.d;
            if (yd4Var != null) {
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                yd4Var.n0(i);
            }
        }
    }

    public final void s0(boolean z) {
        float f;
        yd4 yd4Var = this.d;
        float f2 = 1.0f;
        if (yd4Var != null) {
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            yd4Var.R(f);
        }
        yd4 yd4Var2 = this.e;
        if (yd4Var2 != null) {
            if (z) {
                f2 = 0.0f;
            }
            yd4Var2.R(f2);
        }
    }

    @Override
    public final void t(pl plVar, h67 h67Var) {
        gx4 gx4Var;
        int i = h67Var.b;
        if ((i == 0 || i == 2) && (gx4Var = h67Var.c) != null) {
            long j = gx4Var.p;
            if (j != 0 && j != this.n0) {
                this.n0 = j;
                vp8 vp8Var = this.q0;
                if (vp8Var != null) {
                    cn.g3(vp8Var);
                }
            }
        }
    }

    public void t0(boolean z) {
        this.M = z;
        if (z && this.y && (!this.L || !this.K)) {
            yd4 yd4Var = this.d;
            if (yd4Var != null) {
                yd4Var.V(false);
            }
            yd4 yd4Var2 = this.e;
            if (yd4Var2 != null) {
                yd4Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        yd4 yd4Var3 = this.d;
        if (yd4Var3 != null) {
            yd4Var3.V(z);
        }
        yd4 yd4Var4 = this.e;
        if (yd4Var4 != null) {
            yd4Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            yd4 yd4Var = this.d;
            if (yd4Var != null) {
                float f2 = 1.0f;
                if (f > 1.0f) {
                    f2 = 0.98f;
                }
                yd4Var.b(new ov8(f, f2));
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void v(pl plVar, int i) {
        if (i == 1) {
            y0d y0dVar = this.N;
            if (y0dVar != null) {
                y0dVar.onSeekFinished(plVar);
            }
            ArrayList arrayList = this.r0;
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

    public final void v0(boolean r21, defpackage.x0d r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a1d.v0(boolean, x0d):void");
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        yd4 yd4Var = this.d;
        if (yd4Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            yd4Var.i0(new e20(i5, 0, i4, 1, false, 0, true), false);
        }
        yd4 yd4Var2 = this.e;
        if (yd4Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            yd4Var2.i0(new e20(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            yd4 yd4Var = this.d;
            if (yd4Var == null) {
                return;
            }
            yd4Var.u1(surface);
        }
    }

    public final void y0(SurfaceView surfaceView) {
        SurfaceHolder holder;
        if (this.r != surfaceView) {
            this.r = surfaceView;
            yd4 yd4Var = this.d;
            if (yd4Var == null) {
                return;
            }
            yd4Var.B1();
            if (surfaceView == null) {
                holder = null;
            } else {
                holder = surfaceView.getHolder();
            }
            yd4Var.Q(holder);
        }
    }

    public final void z() {
        int i;
        int i2;
        ii3 ii3Var;
        int i3;
        HashMap hashMap = new HashMap();
        hashMap.put(jw8.c.a, 144179200);
        xh0 xh0Var = new xh0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        wh3.a(i2, 0, "bufferForPlaybackMs", "0");
        wh3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        wh3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        wh3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        wh3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        wh3.a(0, 0, "backBufferDurationMs", "0");
        wh3 wh3Var = new wh3(xh0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        if (this.d == null) {
            if (this.O != null) {
                ii3Var = new v0d(this, a.b);
            } else {
                ii3Var = new ii3(a.b);
            }
            ii3Var.c = true;
            id4 id4Var = new id4(a.b);
            tjf.q(!id4Var.A);
            id4Var.c = new zh3(ii3Var, (byte) 4);
            id4Var.d(this.f);
            id4Var.c(wh3Var);
            id4Var.b();
            yd4 a = id4Var.a();
            this.d = a;
            List list = this.i0;
            if (list != null) {
                a.r1(list);
            }
            j2b j2bVar = this.j0;
            if (j2bVar != null) {
                this.d.s1(j2bVar);
            }
            this.d.i0(new e20(3, 0, 1, 1, false, 0, true), false);
            lf3 lf3Var = this.d.s;
            lf3Var.getClass();
            lf3Var.f.a(this);
            this.d.m.a(this);
            this.d.t0.add(this);
            TextureView textureView = this.n;
            if (textureView != null) {
                this.d.v1(textureView);
            } else {
                Surface surface = this.s;
                if (surface != null) {
                    this.d.u1(surface);
                } else {
                    SurfaceView surfaceView = this.r;
                    if (surfaceView != null) {
                        yd4 yd4Var = this.d;
                        yd4Var.B1();
                        yd4Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            yd4 yd4Var2 = this.d;
            if (this.b0) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            yd4Var2.n0(i3);
        }
        if (this.y && this.e == null) {
            id4 id4Var2 = new id4(a.b);
            id4Var2.d(this.f);
            id4Var2.c(wh3Var);
            id4Var2.b();
            yd4 a2 = id4Var2.a();
            this.e = a2;
            a2.i0(new e20(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new t50(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            yd4 yd4Var = this.d;
            if (yd4Var == null) {
                return;
            }
            yd4Var.v1(textureView);
        }
    }

    @Override
    public void onRenderedFirstFrame() {
        this.N.onRenderedFirstFrame();
    }

    @Override
    public final void C(l67 l67Var) {
    }

    @Override
    public final void D(l67 l67Var) {
    }

    @Override
    public final void F(hd4 hd4Var) {
    }

    @Override
    public final void H(zp9 zp9Var) {
    }

    @Override
    public final void K(ov8 ov8Var) {
    }

    @Override
    public final void L(aw8 aw8Var) {
    }

    @Override
    public final void M(ct7 ct7Var) {
    }

    @Override
    public final void P(boolean z) {
    }

    @Override
    public final void a(h67 h67Var) {
    }

    @Override
    public final void c(int i) {
    }

    @Override
    public final void d(bw8 bw8Var) {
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
    public final void h(int i) {
    }

    @Override
    public final void i(we3 we3Var) {
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void l(e20 e20Var) {
    }

    @Override
    public final void m(a2d a2dVar) {
    }

    @Override
    public final void o(hd4 hd4Var) {
    }

    @Override
    public final void p(boolean z) {
    }

    @Override
    public final void r(float f) {
    }

    @Override
    public final void u(int i) {
    }

    @Override
    public final void w(boolean z) {
    }

    @Override
    public final void y(n93 n93Var) {
    }

    @Override
    public final void E(lbc lbcVar, int i) {
    }

    @Override
    public final void N(int i, int i2) {
    }

    @Override
    public final void q(int i, boolean z) {
    }

    @Override
    public final void s(int i, d67 d67Var) {
    }

    @Override
    public final void x(yd4 yd4Var, zl2 zl2Var) {
    }

    @Override
    public final void B(int i, dw8 dw8Var, dw8 dw8Var2) {
    }

    @Override
    public final void k(pl plVar, int i, long j) {
    }

    public a1d() {
        this(true, false);
    }
}
