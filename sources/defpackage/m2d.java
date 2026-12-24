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
public class m2d implements cx8, q1d, ql, f38 {
    public static int s0;
    public static final HashSet t0 = new HashSet();
    public static HashMap u0;
    public boolean H;
    public boolean I;
    public Uri J;
    public boolean K;
    public boolean L;
    public boolean M;
    public k2d N;
    public g2d O;
    public kc9 P;
    public int Q;
    public boolean R;
    public ArrayList S;
    public j2d T;
    public l2d U;
    public ArrayList V;
    public Uri W;
    public Uri X;
    public String Y;
    public String Z;
    public final int a;
    public boolean a0;
    public qv3 b;
    public boolean b0;
    public boolean c;
    public final boolean c0;
    public ae4 d;
    public DashMediaSource$Factory d0;
    public ae4 e;
    public HlsMediaSource$Factory e0;
    public final kj3 f;
    public vd9 f0;
    public final Handler g0;
    public final ExtendedDefaultDataSourceFactory h;
    public final boolean h0;
    public List i0;
    public j3b j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public TextureView n;
    public long n0;
    public long o0;
    public long p0;
    public vq8 q0;
    public SurfaceView r;
    public final ArrayList r0;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public m2d(boolean z, boolean z2) {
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
        kj3 kj3Var = new kj3(a.b, new o7g((byte) 13));
        this.f = kj3Var;
        if (z2) {
            fj3 fj3Var = kj3Var.f;
            fj3Var.getClass();
            ej3 ej3Var = new ej3(fj3Var);
            ej3Var.I.add(1);
            kj3Var.m(new fj3(ej3Var));
        }
        this.Q = 1;
        this.c0 = z;
        if (z) {
            j38.e().a(this, j38.Q4);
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
                        tk4.g(e, true);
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
            if (!pq7.f1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && x07.i(codecInfoAt, concat)) {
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

    public static l2d O(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ArrayList arrayList2 = ((j2d) obj).d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    l2d l2dVar = (l2d) obj2;
                    if (l2dVar.b()) {
                        return l2dVar;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        j2d j2dVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!pq7.v1(i).r4.h3.f && arrayList != null) {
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
                    tk4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    l2d d = l2d.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                tk4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            l2d l2dVar = (l2d) arrayList3.get(i5);
            String str2 = l2dVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(l2dVar.m) && !"hevc".equals(l2dVar.m) && !"h265".equals(l2dVar.m) && !"vp9".equals(l2dVar.m)) || D0(l2dVar.m))) {
                arrayList4.add(l2dVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((l2d) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            l2d l2dVar2 = (l2d) obj;
            if (l2dVar2.b) {
                arrayList6.add(new j2d(l2dVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 < size2) {
                        Object obj2 = arrayList6.get(i8);
                        i8++;
                        j2dVar = (j2d) obj2;
                        if (!j2dVar.a && j2dVar.b == l2dVar2.i && j2dVar.c == l2dVar2.j) {
                            break;
                        }
                    } else {
                        j2dVar = null;
                        break;
                    }
                }
                if (j2dVar != null && !yxa.N0) {
                    j2dVar.d.add(l2dVar2);
                } else {
                    arrayList6.add(new j2d(l2dVar2));
                }
            }
        }
        return arrayList6;
    }

    public static l2d a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((j2d) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                l2d l2dVar = (l2d) obj2;
                if (l2dVar.b && l2dVar.b()) {
                    return l2dVar;
                }
            }
        }
        int size3 = arrayList.size();
        l2d l2dVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((j2d) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                l2d l2dVar3 = (l2d) obj4;
                if (!l2dVar3.b && D0(l2dVar3.m) && (l2dVar2 == null || (i = l2dVar3.i * l2dVar3.j) > (i2 = l2dVar2.i * l2dVar2.j) || (i == i2 && l2dVar3.l < l2dVar2.l))) {
                    l2dVar2 = l2dVar3;
                }
            }
        }
        if (l2dVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((j2d) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    l2d l2dVar4 = (l2d) obj6;
                    if (l2dVar2 == null || l2dVar2.i * l2dVar2.j > l2dVar4.i * l2dVar4.j || l2dVar4.l < l2dVar2.l) {
                        l2dVar2 = l2dVar4;
                    }
                }
            }
        }
        return l2dVar2;
    }

    public static l2d b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((j2d) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                l2d l2dVar = (l2d) obj2;
                if (l2dVar.b()) {
                    return l2dVar;
                }
            }
        }
        int size3 = arrayList.size();
        l2d l2dVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((j2d) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                l2d l2dVar3 = (l2d) obj4;
                if (!l2dVar3.b && (l2dVar2 == null || l2dVar2.i * l2dVar2.j > l2dVar3.i * l2dVar3.j || l2dVar3.l < l2dVar2.l)) {
                    if (l2dVar3.i <= 900 && l2dVar3.j <= 900) {
                        l2dVar2 = l2dVar3;
                    }
                }
            }
        }
        if (l2dVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((j2d) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    l2d l2dVar4 = (l2d) obj6;
                    if (l2dVar2 == null || l2dVar2.i * l2dVar2.j > l2dVar4.i * l2dVar4.j || l2dVar4.l < l2dVar2.l) {
                        l2dVar2 = l2dVar4;
                    }
                }
            }
        }
        return l2dVar2;
    }

    public static void m0(fi7 fi7Var, boolean z) {
        if (fi7Var == null) {
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("media_saved_pos", 0);
        sharedPreferences.edit().putBoolean(fi7.E0(fi7Var.k) + "_" + fi7Var.i1() + "loop", z).apply();
    }

    public static void n0(j2d j2dVar, fi7 fi7Var) {
        String str;
        if (fi7Var == null) {
            return;
        }
        long E0 = fi7.E0(fi7Var.k);
        int i1 = fi7Var.i1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (j2dVar == null) {
            edit.remove(E0 + "_" + i1 + "q2");
        } else {
            String str2 = E0 + "_" + i1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(j2dVar.b);
            sb.append("x");
            sb.append(j2dVar.c);
            if (j2dVar.a) {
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
    public final void A(cnc cncVar) {
        vq8 vq8Var = this.q0;
        if (vq8Var != null) {
            cn.g3(vq8Var);
        }
    }

    public final void A0(List list) {
        this.i0 = list;
        if (this.j0 == null && list != null && !list.isEmpty()) {
            this.j0 = new j3b();
        }
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            ae4Var.r1(list);
            j3b j3bVar = this.j0;
            if (j3bVar != null) {
                this.d.s1(j3bVar);
            }
        }
    }

    public final void B0(float f) {
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            ae4Var.R(f);
        }
        ae4 ae4Var2 = this.e;
        if (ae4Var2 != null) {
            ae4Var2.R(f);
        }
    }

    public final void C0(qv3 qv3Var) {
        this.b = qv3Var;
        ae4 ae4Var = this.d;
        if (qv3Var != null) {
            ae4Var.s0 = new dj2(qv3Var, (byte) 6);
        } else {
            ae4Var.s0 = null;
        }
    }

    @Override
    public final void G(jd4 jd4Var) {
        cn.g3(new fxc(this, jd4Var, (byte) 14));
    }

    @Override
    public final void I(int r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m2d.I(int, boolean):void");
    }

    public final long J() {
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            if (this.w) {
                return ae4Var.b0();
            }
            return ae4Var.getDuration();
        }
        return 0L;
    }

    public final gm2 Q(String str, String str2, String str3) {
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
            em2 em2Var = new em2(str5, this.W, concat);
            em2Var.e = str2;
            em2Var.f = str3;
            return new gm2(new fm2(em2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.S;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((j2d) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                l2d l2dVar = (l2d) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(l2dVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = l2dVar.g;
                if (document != null) {
                    str4 = document.mime_type;
                } else {
                    str4 = null;
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                em2 em2Var2 = new em2(str4, l2dVar.d, sb2);
                em2Var2.e = str2;
                em2Var2.f = str3;
                int i4 = l2dVar.i;
                int i5 = l2dVar.j;
                em2Var2.a = i4;
                em2Var2.b = i5;
                arrayList.add(new fm2(em2Var2));
                size = i3;
            }
        }
        return new gm2(arrayList);
    }

    public final TLRPC.Document R() {
        long j;
        ArrayList arrayList;
        l2d l2dVar;
        TLRPC.Document document;
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            if (!this.m0 && (l2dVar = this.U) != null && (document = l2dVar.g) != null) {
                return document;
            }
            ae4Var.B1();
            ix4 ix4Var = ae4Var.S;
            if (ix4Var == null) {
                j = 0;
            } else {
                j = ix4Var.p;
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
                    ArrayList arrayList2 = ((j2d) obj).d;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        l2d l2dVar2 = (l2d) obj2;
                        if (l2dVar2.c == j) {
                            return l2dVar2.g;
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
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            return ae4Var.k();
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
                                if (((l2d) obj).c == document.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    ae4 ae4Var = this.d;
                    ae4Var.B1();
                    ix4 ix4Var = ae4Var.S;
                    if (ix4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            j2d Z = Z(i4);
                            if (!Z.a && ix4Var.A == Z.b && ix4Var.B == Z.c && ix4Var.k == ((int) Math.floor(((l2d) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                tk4.g(e, true);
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
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            return ae4Var.getDuration();
        }
        return 0L;
    }

    public final asb V(asb asbVar) {
        asb asbVar2 = asbVar;
        if (asbVar == null) {
            asbVar2 = new Object();
        }
        try {
            ae4 ae4Var = this.d;
            ae4Var.B1();
            MediaFormat mediaFormat = ((r07) ae4Var.g[0]).h0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    asbVar2.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    asbVar2.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return asbVar2;
    }

    public final j2d W(Boolean bool) {
        j2d j2dVar = null;
        for (int i = 0; i < Y(); i++) {
            j2d Z = Z(i);
            if (Z.a == bool.booleanValue() && (j2dVar == null || j2dVar.b * j2dVar.c < Z.b * Z.c)) {
                j2dVar = Z;
            }
        }
        return j2dVar;
    }

    public final int Y() {
        ArrayList arrayList = this.S;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final j2d Z(int i) {
        ArrayList arrayList = this.S;
        if (arrayList == null) {
            return W(Boolean.FALSE);
        }
        if (i >= 0 && i < arrayList.size()) {
            return (j2d) this.S.get(i);
        }
        return W(Boolean.FALSE);
    }

    @Override
    public final void b(l3d l3dVar) {
        if (!Objects.equals(l3dVar, l3d.d)) {
            this.N.onVideoSizeChanged(l3dVar.a, l3dVar.b, 0, l3dVar.c);
        }
    }

    public final boolean c0() {
        if (!this.y || !this.M) {
            ae4 ae4Var = this.d;
            if (ae4Var != null && ae4Var.s()) {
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
            ArrayList arrayList3 = ((j2d) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                l2d l2dVar = (l2d) obj2;
                long j = l2dVar.c;
                Uri uri = l2dVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(l2dVar.e, l2dVar.f);
                if (l2dVar.f != null) {
                    this.V.add(l2dVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(l2dVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(l2dVar.i);
                    sb2.append("x");
                    sb2.append(l2dVar.j);
                    String str2 = l2dVar.m;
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
                        j19.A(",MIME=\"", str, "\"", sb2);
                    }
                    if (l2dVar.b() && l2dVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(l2dVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(l2dVar.a);
                    sb2.append("\"\n");
                    if (l2dVar.c()) {
                        sb2.append(l2dVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(l2dVar.e);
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
        if (i == j38.Q4 && ((m2d) objArr[0]) != this && c0() && !this.H) {
            f0();
        }
    }

    public final nj0 e0(long j, Uri uri, String str) {
        boolean z;
        l67 l67Var;
        n67 n67Var;
        ly3 ly3Var;
        ly3 ly3Var2;
        k67 k67Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        g67 g67Var = new g67();
        j67 j67Var = new j67();
        List list = Collections.EMPTY_LIST;
        bw4 bw4Var = b16.b;
        zq9 zq9Var = zq9.e;
        l67 l67Var2 = new l67();
        o67 o67Var = o67.d;
        if (j67Var.b != null && j67Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        alf.q(z);
        if (uri != null) {
            if (j67Var.a != null) {
                k67Var = new k67(j67Var);
            } else {
                k67Var = null;
            }
            l67Var = l67Var2;
            n67Var = new n67(uri, null, k67Var, null, list, null, zq9Var, -9223372036854775807L);
        } else {
            l67Var = l67Var2;
            n67Var = null;
        }
        s67 s67Var = new s67("", new h67(g67Var), n67Var, new m67(l67Var), a77.M, o67Var);
        if (j != 0) {
            l32 l32Var = new l32(this, j, (byte) 17);
            xc8 xc8Var = new xc8(new yg3(), (byte) 26);
            Object obj = new Object();
            ?? obj2 = new Object();
            s67Var.b.getClass();
            s67Var.b.getClass();
            k67 k67Var2 = s67Var.b.c;
            if (k67Var2 == null) {
                ly3Var2 = ly3.u;
            } else {
                synchronized (obj) {
                    if (!k67Var2.equals(null)) {
                        ly3Var = b73.j(k67Var2);
                    } else {
                        ly3Var = null;
                    }
                    ly3Var.getClass();
                }
                ly3Var2 = ly3Var;
            }
            return new wd9(s67Var, l32Var, xc8Var, ly3Var2, obj2, 1048576, null);
        }
        str.getClass();
        if (!str.equals("hls")) {
            if (!str.equals("dash")) {
                vd9 vd9Var = this.f0;
                if (vd9Var == null) {
                    vd9Var = new vd9(extendedDefaultDataSourceFactory, new yg3());
                    this.f0 = vd9Var;
                }
                return vd9Var.d(s67Var);
            }
            DashMediaSource$Factory dashMediaSource$Factory = this.d0;
            DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
            if (dashMediaSource$Factory == null) {
                ?? r1 = new ed7(extendedDefaultDataSourceFactory) {
                    public final bm2 a;
                    public final kc3 b;
                    public final b73 c;
                    public final ho2 d;
                    public final sye e;
                    public final short f;
                    public final int g;

                    {
                        bm2 bm2Var = new bm2(extendedDefaultDataSourceFactory);
                        this.a = bm2Var;
                        this.b = extendedDefaultDataSourceFactory;
                        this.c = new b73((byte) 3);
                        this.e = new Object();
                        this.f = (short) 30000;
                        this.g = 5000000;
                        this.d = new ho2((byte) 18);
                        ((n61) bm2Var.c).b = true;
                    }

                    @Override
                    public final ed7 a() {
                        ((n61) this.a.c).b = true;
                        return this;
                    }

                    @Override
                    public final ed7 b(wuf wufVar) {
                        ((n61) this.a.c).c = wufVar;
                        return this;
                    }

                    @Override
                    public final ed7 c() {
                        Object obj3 = this.a.c;
                        return this;
                    }

                    @Override
                    public final nj0 d(s67 s67Var2) {
                        cf8 cf8Var;
                        s67Var2.b.getClass();
                        cf8 gb3Var = new gb3();
                        List list2 = s67Var2.b.e;
                        if (!list2.isEmpty()) {
                            cf8Var = new bm2(gb3Var, list2, false, (byte) 29);
                        } else {
                            cf8Var = gb3Var;
                        }
                        return new nb3(s67Var2, this.b, cf8Var, this.a, this.d, this.c.q(s67Var2), this.e, this.f, this.g);
                    }
                };
                this.d0 = r1;
                dashMediaSource$Factory2 = r1;
            }
            return dashMediaSource$Factory2.d(s67Var);
        }
        HlsMediaSource$Factory hlsMediaSource$Factory = this.e0;
        HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
        if (hlsMediaSource$Factory == null) {
            ?? r12 = new ed7(extendedDefaultDataSourceFactory) {
                public final qb5 a;
                public dh3 b;
                public wuf c;
                public final b73 i = new b73((byte) 3);
                public final nu7 f = new Object();
                public final mf3 g = hh3.Q;
                public final sye j = new Object();
                public final ho2 h = new ho2((byte) 18);
                public final boolean l = true;
                public final long m = -9223372036854775807L;
                public final boolean k = true;
                public byte e = 3;
                public boolean d = true;

                {
                    this.a = new qb5(extendedDefaultDataSourceFactory);
                }

                @Override
                public final ed7 a() {
                    this.d = true;
                    return this;
                }

                @Override
                public final ed7 b(wuf wufVar) {
                    this.c = wufVar;
                    return this;
                }

                @Override
                public final ed7 c() {
                    this.e = (byte) 3;
                    return this;
                }

                @Override
                public final rt5 d(s67 s67Var2) {
                    s67Var2.b.getClass();
                    dh3 dh3Var = this.b;
                    dh3 dh3Var2 = dh3Var;
                    if (dh3Var == null) {
                        ?? obj3 = new Object();
                        obj3.c = new wuf((byte) 18);
                        obj3.b = (byte) 3;
                        this.b = obj3;
                        dh3Var2 = obj3;
                    }
                    dh3 dh3Var3 = dh3Var2;
                    wuf wufVar = this.c;
                    if (wufVar != null) {
                        dh3Var3.c = wufVar;
                    }
                    dh3Var3.a = this.d;
                    dh3Var3.b = this.e;
                    List list2 = s67Var2.b.e;
                    boolean isEmpty = list2.isEmpty();
                    yt5 yt5Var = this.f;
                    if (!isEmpty) {
                        yt5Var = new aj4(yt5Var, list2, (byte) 1);
                    }
                    ly3 q = this.i.q(s67Var2);
                    this.g.getClass();
                    qb5 qb5Var = this.a;
                    sye syeVar = this.j;
                    return new rt5(s67Var2, qb5Var, dh3Var3, this.h, q, syeVar, new hh3(qb5Var, syeVar, yt5Var), this.m, this.k, this.l ? 1 : 0);
                }
            };
            this.e0 = r12;
            hlsMediaSource$Factory2 = r12;
        }
        return hlsMediaSource$Factory2.d(s67Var);
    }

    public void f0() {
        this.M = false;
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            ae4Var.V(false);
        }
        ae4 ae4Var2 = this.e;
        if (ae4Var2 != null) {
            ae4Var2.V(false);
        }
        if (this.O != null) {
            this.g0.removeCallbacksAndMessages(null);
            this.O.M(false, null);
        }
    }

    public void g0() {
        this.M = true;
        if (this.y && (!this.L || !this.K)) {
            ae4 ae4Var = this.d;
            if (ae4Var != null) {
                ae4Var.V(false);
            }
            ae4 ae4Var2 = this.e;
            if (ae4Var2 != null) {
                ae4Var2.V(false);
                return;
            }
            return;
        }
        ae4 ae4Var3 = this.d;
        if (ae4Var3 != null) {
            ae4Var3.V(true);
        }
        ae4 ae4Var4 = this.e;
        if (ae4Var4 != null) {
            ae4Var4.V(true);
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

    public final void j0(ArrayList arrayList, j2d j2dVar) {
        int i;
        ArrayList arrayList2;
        this.S = arrayList;
        this.T = j2dVar;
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
        if (j2dVar != null && (arrayList2 = this.S) != null) {
            i = arrayList2.indexOf(j2dVar);
        } else {
            i = -1;
        }
        this.l0 = i;
        v0(true, j2dVar);
        if (this.k0) {
            this.l0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        qv6 qv6Var = null;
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
        qv6 qv6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            qv6 qv6Var3 = new qv6(e0(0L, uri3, str3));
            if (i == 0) {
                qv6Var = qv6Var3;
            } else {
                qv6Var2 = qv6Var3;
            }
        }
        this.d.o1(qv6Var, true);
        this.d.d();
        this.e.o1(qv6Var2, true);
        this.e.d();
        t0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        t0.remove(Integer.valueOf(this.a));
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            ae4Var.h1();
            this.d = null;
        }
        ae4 ae4Var2 = this.e;
        if (ae4Var2 != null) {
            ae4Var2.h1();
            this.e = null;
        }
        if (this.c0) {
            j38.e().n(this, j38.Q4);
        }
    }

    @Override
    public final void n(anc ancVar) {
        vq8 vq8Var = this.q0;
        if (vq8Var != null) {
            cn.g3(vq8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override
    public final void onRenderedFirstFrame(pl plVar) {
        this.p0 = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        k2d k2dVar = this.N;
        if (k2dVar != null) {
            k2dVar.onRenderedFirstFrame(plVar);
        }
    }

    @Override
    public final void onSeekStarted(pl plVar) {
        k2d k2dVar = this.N;
        if (k2dVar != null) {
            k2dVar.onSeekStarted(plVar);
        }
    }

    public final void p0(long j, boolean z) {
        jha jhaVar;
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            if (z) {
                jhaVar = jha.d;
            } else {
                jhaVar = jha.c;
            }
            ae4Var.q1(jhaVar);
            this.d.l1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        jha jhaVar;
        if (this.d != null) {
            if (runnable != null) {
                this.r0.add(runnable);
            }
            ae4 ae4Var = this.d;
            if (z) {
                jhaVar = jha.d;
            } else {
                jhaVar = jha.c;
            }
            ae4Var.q1(jhaVar);
            this.d.l1(j);
        }
    }

    public final void r0(boolean z) {
        int i;
        if (this.b0 != z) {
            this.b0 = z;
            ae4 ae4Var = this.d;
            if (ae4Var != null) {
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                ae4Var.n0(i);
            }
        }
    }

    public final void s0(boolean z) {
        float f;
        ae4 ae4Var = this.d;
        float f2 = 1.0f;
        if (ae4Var != null) {
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ae4Var.R(f);
        }
        ae4 ae4Var2 = this.e;
        if (ae4Var2 != null) {
            if (z) {
                f2 = 0.0f;
            }
            ae4Var2.R(f2);
        }
    }

    @Override
    public final void t(pl plVar, w67 w67Var) {
        ix4 ix4Var;
        int i = w67Var.b;
        if ((i == 0 || i == 2) && (ix4Var = w67Var.c) != null) {
            long j = ix4Var.p;
            if (j != 0 && j != this.n0) {
                this.n0 = j;
                vq8 vq8Var = this.q0;
                if (vq8Var != null) {
                    cn.g3(vq8Var);
                }
            }
        }
    }

    public void t0(boolean z) {
        this.M = z;
        if (z && this.y && (!this.L || !this.K)) {
            ae4 ae4Var = this.d;
            if (ae4Var != null) {
                ae4Var.V(false);
            }
            ae4 ae4Var2 = this.e;
            if (ae4Var2 != null) {
                ae4Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        ae4 ae4Var3 = this.d;
        if (ae4Var3 != null) {
            ae4Var3.V(z);
        }
        ae4 ae4Var4 = this.e;
        if (ae4Var4 != null) {
            ae4Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            ae4 ae4Var = this.d;
            if (ae4Var != null) {
                float f2 = 1.0f;
                if (f > 1.0f) {
                    f2 = 0.98f;
                }
                ae4Var.b(new ow8(f, f2));
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void v(pl plVar, int i) {
        if (i == 1) {
            k2d k2dVar = this.N;
            if (k2dVar != null) {
                k2dVar.onSeekFinished(plVar);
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

    public final void v0(boolean r21, defpackage.j2d r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m2d.v0(boolean, j2d):void");
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        ae4 ae4Var = this.d;
        if (ae4Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            ae4Var.i0(new e20(i5, 0, i4, 1, false, 0, true), false);
        }
        ae4 ae4Var2 = this.e;
        if (ae4Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            ae4Var2.i0(new e20(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            ae4 ae4Var = this.d;
            if (ae4Var == null) {
                return;
            }
            ae4Var.u1(surface);
        }
    }

    public final void y0(SurfaceView surfaceView) {
        SurfaceHolder holder;
        if (this.r != surfaceView) {
            this.r = surfaceView;
            ae4 ae4Var = this.d;
            if (ae4Var == null) {
                return;
            }
            ae4Var.B1();
            if (surfaceView == null) {
                holder = null;
            } else {
                holder = surfaceView.getHolder();
            }
            ae4Var.Q(holder);
        }
    }

    public final void z() {
        int i;
        int i2;
        ki3 ki3Var;
        int i3;
        HashMap hashMap = new HashMap();
        hashMap.put(jx8.c.a, 144179200);
        xh0 xh0Var = new xh0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        yh3.a(i2, 0, "bufferForPlaybackMs", "0");
        yh3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        yh3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        yh3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        yh3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        yh3.a(0, 0, "backBufferDurationMs", "0");
        yh3 yh3Var = new yh3(xh0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        if (this.d == null) {
            if (this.O != null) {
                ki3Var = new h2d(this, a.b);
            } else {
                ki3Var = new ki3(a.b);
            }
            ki3Var.c = true;
            kd4 kd4Var = new kd4(a.b);
            alf.q(!kd4Var.A);
            kd4Var.c = new bi3(ki3Var, (byte) 4);
            kd4Var.d(this.f);
            kd4Var.c(yh3Var);
            kd4Var.b();
            ae4 a = kd4Var.a();
            this.d = a;
            List list = this.i0;
            if (list != null) {
                a.r1(list);
            }
            j3b j3bVar = this.j0;
            if (j3bVar != null) {
                this.d.s1(j3bVar);
            }
            this.d.i0(new e20(3, 0, 1, 1, false, 0, true), false);
            nf3 nf3Var = this.d.s;
            nf3Var.getClass();
            nf3Var.f.a(this);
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
                        ae4 ae4Var = this.d;
                        ae4Var.B1();
                        ae4Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            ae4 ae4Var2 = this.d;
            if (this.b0) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            ae4Var2.n0(i3);
        }
        if (this.y && this.e == null) {
            kd4 kd4Var2 = new kd4(a.b);
            kd4Var2.d(this.f);
            kd4Var2.c(yh3Var);
            kd4Var2.b();
            ae4 a2 = kd4Var2.a();
            this.e = a2;
            a2.i0(new e20(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new t50(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            ae4 ae4Var = this.d;
            if (ae4Var == null) {
                return;
            }
            ae4Var.v1(textureView);
        }
    }

    @Override
    public void onRenderedFirstFrame() {
        this.N.onRenderedFirstFrame();
    }

    @Override
    public final void C(a77 a77Var) {
    }

    @Override
    public final void D(a77 a77Var) {
    }

    @Override
    public final void F(jd4 jd4Var) {
    }

    @Override
    public final void H(zq9 zq9Var) {
    }

    @Override
    public final void K(ow8 ow8Var) {
    }

    @Override
    public final void L(ax8 ax8Var) {
    }

    @Override
    public final void M(qt7 qt7Var) {
    }

    @Override
    public final void P(boolean z) {
    }

    @Override
    public final void a(w67 w67Var) {
    }

    @Override
    public final void c(int i) {
    }

    @Override
    public final void d(bx8 bx8Var) {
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
    public final void i(ye3 ye3Var) {
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void l(e20 e20Var) {
    }

    @Override
    public final void m(l3d l3dVar) {
    }

    @Override
    public final void o(jd4 jd4Var) {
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
    public final void y(p93 p93Var) {
    }

    @Override
    public final void E(wcc wccVar, int i) {
    }

    @Override
    public final void N(int i, int i2) {
    }

    @Override
    public final void q(int i, boolean z) {
    }

    @Override
    public final void s(int i, s67 s67Var) {
    }

    @Override
    public final void x(ae4 ae4Var, bm2 bm2Var) {
    }

    @Override
    public final void B(int i, dx8 dx8Var, dx8 dx8Var2) {
    }

    @Override
    public final void k(pl plVar, int i, long j) {
    }

    public m2d() {
        this(true, false);
    }
}
