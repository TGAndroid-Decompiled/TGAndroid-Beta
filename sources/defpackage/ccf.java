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
public class ccf implements no8, gbf, bl, uv7 {
    public static int s0;
    public static final HashSet t0 = new HashSet();
    public static HashMap u0;
    public boolean H;
    public boolean I;
    public Uri J;
    public boolean K;
    public boolean L;
    public boolean M;
    public acf N;
    public wbf O;
    public l39 P;
    public int Q;
    public boolean R;
    public ArrayList S;
    public zbf T;
    public bcf U;
    public ArrayList V;
    public Uri W;
    public Uri X;
    public String Y;
    public String Z;
    public final int a;
    public boolean a0;
    public js3 b;
    public boolean b0;
    public boolean c;
    public final boolean c0;
    public ea4 d;
    public DashMediaSource$Factory d0;
    public ea4 e;
    public HlsMediaSource$Factory e0;
    public final gg3 f;
    public u49 f0;
    public final Handler g0;
    public final ExtendedDefaultDataSourceFactory h;
    public final boolean h0;
    public List i0;
    public dsa j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public TextureView n;
    public long n0;
    public long o0;
    public long p0;
    public hi8 q0;
    public SurfaceView r;
    public final ArrayList r0;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public ccf(boolean z, boolean z2) {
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
        gg3 gg3Var = new gg3(a.b, new chi((byte) 13));
        this.f = gg3Var;
        if (z2) {
            bg3 bg3Var = gg3Var.f;
            bg3Var.getClass();
            ag3 ag3Var = new ag3(bg3Var);
            ag3Var.I.add(1);
            gg3Var.m(new bg3(ag3Var));
        }
        this.Q = 1;
        this.c0 = z;
        if (z) {
            yv7.e().a(this, yv7.Q4);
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
                        tg4.g(e, true);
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
            if (!gj7.g1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && rt6.i(codecInfoAt, concat)) {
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

    public static bcf O(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ArrayList arrayList2 = ((zbf) obj).d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    bcf bcfVar = (bcf) obj2;
                    if (bcfVar.b()) {
                        return bcfVar;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        zbf zbfVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!gj7.w1(i).r4.i3.f && arrayList != null) {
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
                    tg4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    bcf d = bcf.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            bcf bcfVar = (bcf) arrayList3.get(i5);
            String str2 = bcfVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(bcfVar.m) && !"hevc".equals(bcfVar.m) && !"h265".equals(bcfVar.m) && !"vp9".equals(bcfVar.m)) || D0(bcfVar.m))) {
                arrayList4.add(bcfVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((bcf) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            bcf bcfVar2 = (bcf) obj;
            if (bcfVar2.b) {
                arrayList6.add(new zbf(bcfVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 < size2) {
                        Object obj2 = arrayList6.get(i8);
                        i8++;
                        zbfVar = (zbf) obj2;
                        if (!zbfVar.a && zbfVar.b == bcfVar2.i && zbfVar.c == bcfVar2.j) {
                            break;
                        }
                    } else {
                        zbfVar = null;
                        break;
                    }
                }
                if (zbfVar != null && !fna.N0) {
                    zbfVar.d.add(bcfVar2);
                } else {
                    arrayList6.add(new zbf(bcfVar2));
                }
            }
        }
        return arrayList6;
    }

    public static bcf a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((zbf) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                bcf bcfVar = (bcf) obj2;
                if (bcfVar.b && bcfVar.b()) {
                    return bcfVar;
                }
            }
        }
        int size3 = arrayList.size();
        bcf bcfVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((zbf) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                bcf bcfVar3 = (bcf) obj4;
                if (!bcfVar3.b && D0(bcfVar3.m) && (bcfVar2 == null || (i = bcfVar3.i * bcfVar3.j) > (i2 = bcfVar2.i * bcfVar2.j) || (i == i2 && bcfVar3.l < bcfVar2.l))) {
                    bcfVar2 = bcfVar3;
                }
            }
        }
        if (bcfVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((zbf) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    bcf bcfVar4 = (bcf) obj6;
                    if (bcfVar2 == null || bcfVar2.i * bcfVar2.j > bcfVar4.i * bcfVar4.j || bcfVar4.l < bcfVar2.l) {
                        bcfVar2 = bcfVar4;
                    }
                }
            }
        }
        return bcfVar2;
    }

    public static bcf b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((zbf) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                bcf bcfVar = (bcf) obj2;
                if (bcfVar.b()) {
                    return bcfVar;
                }
            }
        }
        int size3 = arrayList.size();
        bcf bcfVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((zbf) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                bcf bcfVar3 = (bcf) obj4;
                if (!bcfVar3.b && (bcfVar2 == null || bcfVar2.i * bcfVar2.j > bcfVar3.i * bcfVar3.j || bcfVar3.l < bcfVar2.l)) {
                    if (bcfVar3.i <= 900 && bcfVar3.j <= 900) {
                        bcfVar2 = bcfVar3;
                    }
                }
            }
        }
        if (bcfVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((zbf) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    bcf bcfVar4 = (bcf) obj6;
                    if (bcfVar2 == null || bcfVar2.i * bcfVar2.j > bcfVar4.i * bcfVar4.j || bcfVar4.l < bcfVar2.l) {
                        bcfVar2 = bcfVar4;
                    }
                }
            }
        }
        return bcfVar2;
    }

    public static void m0(xa7 xa7Var, boolean z) {
        if (xa7Var == null) {
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("media_saved_pos", 0);
        sharedPreferences.edit().putBoolean(xa7.E0(xa7Var.k) + "_" + xa7Var.j1() + "loop", z).apply();
    }

    public static void n0(zbf zbfVar, xa7 xa7Var) {
        String str;
        if (xa7Var == null) {
            return;
        }
        long E0 = xa7.E0(xa7Var.k);
        int j1 = xa7Var.j1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (zbfVar == null) {
            edit.remove(E0 + "_" + j1 + "q2");
        } else {
            String str2 = E0 + "_" + j1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(zbfVar.b);
            sb.append("x");
            sb.append(zbfVar.c);
            if (zbfVar.a) {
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
    public final void A(ixe ixeVar) {
        hi8 hi8Var = this.q0;
        if (hi8Var != null) {
            nm.h3(hi8Var);
        }
    }

    public final void A0(List list) {
        this.i0 = list;
        if (this.j0 == null && list != null && !list.isEmpty()) {
            this.j0 = new dsa();
        }
        ea4 ea4Var = this.d;
        if (ea4Var != null) {
            ea4Var.r1(list);
            dsa dsaVar = this.j0;
            if (dsaVar != null) {
                this.d.s1(dsaVar);
            }
        }
    }

    public final void B0(float f) {
        ea4 ea4Var = this.d;
        if (ea4Var != null) {
            ea4Var.R(f);
        }
        ea4 ea4Var2 = this.e;
        if (ea4Var2 != null) {
            ea4Var2.R(f);
        }
    }

    public final void C0(js3 js3Var) {
        this.b = js3Var;
        ea4 ea4Var = this.d;
        if (js3Var != null) {
            ea4Var.s0 = new ig2(js3Var, (byte) 6);
        } else {
            ea4Var.s0 = null;
        }
    }

    @Override
    public final void G(n94 n94Var) {
        nm.h3(new g7f(this, n94Var, (byte) 10));
    }

    @Override
    public final void I(int r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ccf.I(int, boolean):void");
    }

    public final long J() {
        ea4 ea4Var = this.d;
        if (ea4Var != null) {
            if (this.w) {
                return ea4Var.b0();
            }
            return ea4Var.getDuration();
        }
        return 0L;
    }

    public final kj2 Q(String str, String str2, String str3) {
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
            ij2 ij2Var = new ij2(str5, this.W, concat);
            ij2Var.e = str2;
            ij2Var.f = str3;
            return new kj2(new jj2(ij2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.S;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((zbf) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                bcf bcfVar = (bcf) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(bcfVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = bcfVar.g;
                if (document != null) {
                    str4 = document.mime_type;
                } else {
                    str4 = null;
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                ij2 ij2Var2 = new ij2(str4, bcfVar.d, sb2);
                ij2Var2.e = str2;
                ij2Var2.f = str3;
                int i4 = bcfVar.i;
                int i5 = bcfVar.j;
                ij2Var2.a = i4;
                ij2Var2.b = i5;
                arrayList.add(new jj2(ij2Var2));
                size = i3;
            }
        }
        return new kj2(arrayList);
    }

    public final TLRPC.Document R() {
        long j;
        ArrayList arrayList;
        bcf bcfVar;
        TLRPC.Document document;
        ea4 ea4Var = this.d;
        if (ea4Var != null) {
            if (!this.m0 && (bcfVar = this.U) != null && (document = bcfVar.g) != null) {
                return document;
            }
            ea4Var.B1();
            dt4 dt4Var = ea4Var.S;
            if (dt4Var == null) {
                j = 0;
            } else {
                j = dt4Var.p;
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
                    ArrayList arrayList2 = ((zbf) obj).d;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        bcf bcfVar2 = (bcf) obj2;
                        if (bcfVar2.c == j) {
                            return bcfVar2.g;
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
        ea4 ea4Var = this.d;
        if (ea4Var != null) {
            return ea4Var.k();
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
                                if (((bcf) obj).c == document.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    ea4 ea4Var = this.d;
                    ea4Var.B1();
                    dt4 dt4Var = ea4Var.S;
                    if (dt4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            zbf Z = Z(i4);
                            if (!Z.a && dt4Var.A == Z.b && dt4Var.B == Z.c && dt4Var.k == ((int) Math.floor(((bcf) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                tg4.g(e, true);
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
        ea4 ea4Var = this.d;
        if (ea4Var != null) {
            return ea4Var.getDuration();
        }
        return 0L;
    }

    public final jgb V(jgb jgbVar) {
        jgb jgbVar2 = jgbVar;
        if (jgbVar == null) {
            jgbVar2 = new Object();
        }
        try {
            ea4 ea4Var = this.d;
            ea4Var.B1();
            MediaFormat mediaFormat = ((lt6) ea4Var.g[0]).h0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    jgbVar2.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    jgbVar2.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return jgbVar2;
    }

    public final zbf W(Boolean bool) {
        zbf zbfVar = null;
        for (int i = 0; i < Y(); i++) {
            zbf Z = Z(i);
            if (Z.a == bool.booleanValue() && (zbfVar == null || zbfVar.b * zbfVar.c < Z.b * Z.c)) {
                zbfVar = Z;
            }
        }
        return zbfVar;
    }

    public final int Y() {
        ArrayList arrayList = this.S;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final zbf Z(int i) {
        ArrayList arrayList = this.S;
        if (arrayList == null) {
            return W(Boolean.FALSE);
        }
        if (i >= 0 && i < arrayList.size()) {
            return (zbf) this.S.get(i);
        }
        return W(Boolean.FALSE);
    }

    public final boolean c0() {
        if (!this.y || !this.M) {
            ea4 ea4Var = this.d;
            if (ea4Var != null && ea4Var.s()) {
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
            ArrayList arrayList3 = ((zbf) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                bcf bcfVar = (bcf) obj2;
                long j = bcfVar.c;
                Uri uri = bcfVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(bcfVar.e, bcfVar.f);
                if (bcfVar.f != null) {
                    this.V.add(bcfVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(bcfVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(bcfVar.i);
                    sb2.append("x");
                    sb2.append(bcfVar.j);
                    String str2 = bcfVar.m;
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
                        vs8.A(",MIME=\"", str, "\"", sb2);
                    }
                    if (bcfVar.b() && bcfVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(bcfVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(bcfVar.a);
                    sb2.append("\"\n");
                    if (bcfVar.c()) {
                        sb2.append(bcfVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(bcfVar.e);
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
        if (i == yv7.Q4 && ((ccf) objArr[0]) != this && c0() && !this.H) {
            f0();
        }
    }

    @Override
    public final void e(edf edfVar) {
        if (!Objects.equals(edfVar, edf.d)) {
            this.N.onVideoSizeChanged(edfVar.a, edfVar.b, 0, edfVar.c);
        }
    }

    public final ri0 e0(long j, Uri uri, String str) {
        boolean z;
        gz6 gz6Var;
        iz6 iz6Var;
        ev3 ev3Var;
        ev3 ev3Var2;
        fz6 fz6Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        bz6 bz6Var = new bz6();
        ez6 ez6Var = new ez6();
        List list = Collections.EMPTY_LIST;
        xr4 xr4Var = dv5.b;
        oh9 oh9Var = oh9.e;
        gz6 gz6Var2 = new gz6();
        jz6 jz6Var = jz6.d;
        if (ez6Var.b != null && ez6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        evh.q(z);
        if (uri != null) {
            if (ez6Var.a != null) {
                fz6Var = new fz6(ez6Var);
            } else {
                fz6Var = null;
            }
            gz6Var = gz6Var2;
            iz6Var = new iz6(uri, null, fz6Var, null, list, null, oh9Var, -9223372036854775807L);
        } else {
            gz6Var = gz6Var2;
            iz6Var = null;
        }
        nz6 nz6Var = new nz6("", new cz6(bz6Var), iz6Var, new hz6(gz6Var), vz6.M, jz6Var);
        if (j != 0) {
            j12 j12Var = new j12(this, j, (byte) 16);
            e58 e58Var = new e58(new td3(), (byte) 25);
            Object obj = new Object();
            k4i k4iVar = new k4i((byte) 18);
            nz6Var.b.getClass();
            nz6Var.b.getClass();
            fz6 fz6Var2 = nz6Var.b.c;
            if (fz6Var2 == null) {
                ev3Var2 = ev3.u;
            } else {
                synchronized (obj) {
                    if (!fz6Var2.equals(null)) {
                        ev3Var = bl2.j(fz6Var2);
                    } else {
                        ev3Var = null;
                    }
                    ev3Var.getClass();
                }
                ev3Var2 = ev3Var;
            }
            return new v49(nz6Var, j12Var, e58Var, ev3Var2, k4iVar, 1048576, null);
        }
        str.getClass();
        if (!str.equals("hls")) {
            if (!str.equals("dash")) {
                u49 u49Var = this.f0;
                if (u49Var == null) {
                    u49Var = new u49(extendedDefaultDataSourceFactory, new td3());
                    this.f0 = u49Var;
                }
                return u49Var.d(nz6Var);
            }
            DashMediaSource$Factory dashMediaSource$Factory = this.d0;
            DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
            if (dashMediaSource$Factory == null) {
                ?? r1 = new z57(extendedDefaultDataSourceFactory) {
                    public final v37 a;
                    public final f93 b;
                    public final bl2 c;
                    public final gn7 d;
                    public final k4i e;
                    public final short f;
                    public final int g;

                    {
                        v37 v37Var = new v37(extendedDefaultDataSourceFactory);
                        this.a = v37Var;
                        this.b = extendedDefaultDataSourceFactory;
                        this.c = new bl2((byte) 6);
                        this.e = new k4i((byte) 18);
                        this.f = (short) 30000;
                        this.g = 5000000;
                        this.d = new Object();
                        ((e51) v37Var.c).b = true;
                    }

                    @Override
                    public final z57 a() {
                        ((e51) this.a.c).b = true;
                        return this;
                    }

                    @Override
                    public final z57 b() {
                        Object obj2 = this.a.c;
                        return this;
                    }

                    @Override
                    public final z57 c(egi egiVar) {
                        ((e51) this.a.c).c = egiVar;
                        return this;
                    }

                    @Override
                    public final ri0 d(nz6 nz6Var2) {
                        d78 d78Var;
                        nz6Var2.b.getClass();
                        d78 b83Var = new b83();
                        List list2 = nz6Var2.b.e;
                        if (!list2.isEmpty()) {
                            d78Var = new jf4(b83Var, list2, (byte) 1);
                        } else {
                            d78Var = b83Var;
                        }
                        return new i83(nz6Var2, this.b, d78Var, this.a, this.d, this.c.s(nz6Var2), this.e, this.f, this.g);
                    }
                };
                this.d0 = r1;
                dashMediaSource$Factory2 = r1;
            }
            return dashMediaSource$Factory2.d(nz6Var);
        }
        HlsMediaSource$Factory hlsMediaSource$Factory = this.e0;
        HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
        if (hlsMediaSource$Factory == null) {
            ?? r12 = new z57(extendedDefaultDataSourceFactory) {
                public final yd3 a;
                public zd3 b;
                public egi c;
                public final bl2 i = new bl2((byte) 6);
                public final k1i f = new k1i((byte) 18);
                public final hc3 g = ee3.Q;
                public final k4i j = new k4i((byte) 18);
                public final gn7 h = new Object();
                public final boolean l = true;
                public final long m = -9223372036854775807L;
                public final boolean k = true;
                public byte e = 3;
                public boolean d = true;

                {
                    this.a = new yd3(extendedDefaultDataSourceFactory, (byte) 0);
                }

                @Override
                public final z57 a() {
                    this.d = true;
                    return this;
                }

                @Override
                public final z57 b() {
                    this.e = (byte) 3;
                    return this;
                }

                @Override
                public final z57 c(egi egiVar) {
                    this.c = egiVar;
                    return this;
                }

                @Override
                public final tn5 d(nz6 nz6Var2) {
                    nz6Var2.b.getClass();
                    zd3 zd3Var = this.b;
                    zd3 zd3Var2 = zd3Var;
                    if (zd3Var == null) {
                        ?? obj2 = new Object();
                        obj2.c = new egi((byte) 18);
                        obj2.b = (byte) 3;
                        this.b = obj2;
                        zd3Var2 = obj2;
                    }
                    zd3 zd3Var3 = zd3Var2;
                    egi egiVar = this.c;
                    if (egiVar != null) {
                        zd3Var3.c = egiVar;
                    }
                    zd3Var3.a = this.d;
                    zd3Var3.b = this.e;
                    List list2 = nz6Var2.b.e;
                    boolean isEmpty = list2.isEmpty();
                    ao5 ao5Var = this.f;
                    if (!isEmpty) {
                        ao5Var = new dy3(ao5Var, list2, (byte) 5);
                    }
                    ev3 s = this.i.s(nz6Var2);
                    this.g.getClass();
                    yd3 yd3Var = this.a;
                    k4i k4iVar2 = this.j;
                    return new tn5(nz6Var2, yd3Var, zd3Var3, this.h, s, k4iVar2, new ee3(yd3Var, k4iVar2, ao5Var), this.m, this.k, this.l ? 1 : 0);
                }
            };
            this.e0 = r12;
            hlsMediaSource$Factory2 = r12;
        }
        return hlsMediaSource$Factory2.d(nz6Var);
    }

    public void f0() {
        this.M = false;
        ea4 ea4Var = this.d;
        if (ea4Var != null) {
            ea4Var.V(false);
        }
        ea4 ea4Var2 = this.e;
        if (ea4Var2 != null) {
            ea4Var2.V(false);
        }
        if (this.O != null) {
            this.g0.removeCallbacksAndMessages(null);
            this.O.M0(false, null);
        }
    }

    public void g0() {
        this.M = true;
        if (this.y && (!this.L || !this.K)) {
            ea4 ea4Var = this.d;
            if (ea4Var != null) {
                ea4Var.V(false);
            }
            ea4 ea4Var2 = this.e;
            if (ea4Var2 != null) {
                ea4Var2.V(false);
                return;
            }
            return;
        }
        ea4 ea4Var3 = this.d;
        if (ea4Var3 != null) {
            ea4Var3.V(true);
        }
        ea4 ea4Var4 = this.e;
        if (ea4Var4 != null) {
            ea4Var4.V(true);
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
        this.d.a();
    }

    public final void i0(Uri uri, String str) {
        h0(0L, uri, str);
    }

    public final void j0(ArrayList arrayList, zbf zbfVar) {
        int i;
        ArrayList arrayList2;
        this.S = arrayList;
        this.T = zbfVar;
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
        if (zbfVar != null && (arrayList2 = this.S) != null) {
            i = arrayList2.indexOf(zbfVar);
        } else {
            i = -1;
        }
        this.l0 = i;
        v0(true, zbfVar);
        if (this.k0) {
            this.l0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        bp6 bp6Var = null;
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
        bp6 bp6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            bp6 bp6Var3 = new bp6(e0(0L, uri3, str3));
            if (i == 0) {
                bp6Var = bp6Var3;
            } else {
                bp6Var2 = bp6Var3;
            }
        }
        this.d.o1(bp6Var, true);
        this.d.a();
        this.e.o1(bp6Var2, true);
        this.e.a();
        t0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        t0.remove(Integer.valueOf(this.a));
        ea4 ea4Var = this.d;
        if (ea4Var != null) {
            ea4Var.h1();
            this.d = null;
        }
        ea4 ea4Var2 = this.e;
        if (ea4Var2 != null) {
            ea4Var2.h1();
            this.e = null;
        }
        if (this.c0) {
            yv7.e().n(this, yv7.Q4);
        }
    }

    @Override
    public final void m(fxe fxeVar) {
        hi8 hi8Var = this.q0;
        if (hi8Var != null) {
            nm.h3(hi8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override
    public final void onRenderedFirstFrame(al alVar) {
        this.p0 = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        acf acfVar = this.N;
        if (acfVar != null) {
            acfVar.onRenderedFirstFrame(alVar);
        }
    }

    @Override
    public final void onSeekStarted(al alVar) {
        acf acfVar = this.N;
        if (acfVar != null) {
            acfVar.onSeekStarted(alVar);
        }
    }

    public final void p0(long j, boolean z) {
        g7a g7aVar;
        ea4 ea4Var = this.d;
        if (ea4Var != null) {
            if (z) {
                g7aVar = g7a.d;
            } else {
                g7aVar = g7a.c;
            }
            ea4Var.q1(g7aVar);
            this.d.l1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        g7a g7aVar;
        if (this.d != null) {
            if (runnable != null) {
                this.r0.add(runnable);
            }
            ea4 ea4Var = this.d;
            if (z) {
                g7aVar = g7a.d;
            } else {
                g7aVar = g7a.c;
            }
            ea4Var.q1(g7aVar);
            this.d.l1(j);
        }
    }

    public final void r0(boolean z) {
        int i;
        if (this.b0 != z) {
            this.b0 = z;
            ea4 ea4Var = this.d;
            if (ea4Var != null) {
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                ea4Var.n0(i);
            }
        }
    }

    public final void s0(boolean z) {
        float f;
        ea4 ea4Var = this.d;
        float f2 = 1.0f;
        if (ea4Var != null) {
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ea4Var.R(f);
        }
        ea4 ea4Var2 = this.e;
        if (ea4Var2 != null) {
            if (z) {
                f2 = 0.0f;
            }
            ea4Var2.R(f2);
        }
    }

    public void t0(boolean z) {
        this.M = z;
        if (z && this.y && (!this.L || !this.K)) {
            ea4 ea4Var = this.d;
            if (ea4Var != null) {
                ea4Var.V(false);
            }
            ea4 ea4Var2 = this.e;
            if (ea4Var2 != null) {
                ea4Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        ea4 ea4Var3 = this.d;
        if (ea4Var3 != null) {
            ea4Var3.V(z);
        }
        ea4 ea4Var4 = this.e;
        if (ea4Var4 != null) {
            ea4Var4.V(z);
        }
    }

    @Override
    public final void u(al alVar, rz6 rz6Var) {
        dt4 dt4Var;
        int i = rz6Var.b;
        if ((i == 0 || i == 2) && (dt4Var = rz6Var.c) != null) {
            long j = dt4Var.p;
            if (j != 0 && j != this.n0) {
                this.n0 = j;
                hi8 hi8Var = this.q0;
                if (hi8Var != null) {
                    nm.h3(hi8Var);
                }
            }
        }
    }

    public void u0(float f) {
        try {
            ea4 ea4Var = this.d;
            if (ea4Var != null) {
                float f2 = 1.0f;
                if (f > 1.0f) {
                    f2 = 0.98f;
                }
                ea4Var.c(new zn8(f, f2));
            }
        } catch (Exception unused) {
        }
    }

    public final void v0(boolean r21, defpackage.zbf r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ccf.v0(boolean, zbf):void");
    }

    @Override
    public final void w(al alVar, int i) {
        if (i == 1) {
            acf acfVar = this.N;
            if (acfVar != null) {
                acfVar.onSeekFinished(alVar);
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

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        ea4 ea4Var = this.d;
        if (ea4Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            ea4Var.i0(new n10(i5, 0, i4, 1, false, 0, true), false);
        }
        ea4 ea4Var2 = this.e;
        if (ea4Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            ea4Var2.i0(new n10(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            ea4 ea4Var = this.d;
            if (ea4Var == null) {
                return;
            }
            ea4Var.u1(surface);
        }
    }

    public final void y0(SurfaceView surfaceView) {
        SurfaceHolder holder;
        if (this.r != surfaceView) {
            this.r = surfaceView;
            ea4 ea4Var = this.d;
            if (ea4Var == null) {
                return;
            }
            ea4Var.B1();
            if (surfaceView == null) {
                holder = null;
            } else {
                holder = surfaceView.getHolder();
            }
            ea4Var.Q(holder);
        }
    }

    public final void z() {
        int i;
        int i2;
        hf3 hf3Var;
        int i3;
        HashMap hashMap = new HashMap();
        hashMap.put(uo8.c.a, 144179200);
        bh0 bh0Var = new bh0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        ve3.a(i2, 0, "bufferForPlaybackMs", "0");
        ve3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        ve3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        ve3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        ve3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        ve3.a(0, 0, "backBufferDurationMs", "0");
        ve3 ve3Var = new ve3(bh0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        if (this.d == null) {
            if (this.O != null) {
                hf3Var = new xbf(this, a.b);
            } else {
                hf3Var = new hf3(a.b);
            }
            hf3Var.c = true;
            o94 o94Var = new o94(a.b);
            evh.q(!o94Var.A);
            o94Var.c = new ye3(hf3Var, (byte) 4);
            o94Var.d(this.f);
            o94Var.c(ve3Var);
            o94Var.b();
            ea4 a = o94Var.a();
            this.d = a;
            List list = this.i0;
            if (list != null) {
                a.r1(list);
            }
            dsa dsaVar = this.j0;
            if (dsaVar != null) {
                this.d.s1(dsaVar);
            }
            this.d.i0(new n10(3, 0, 1, 1, false, 0, true), false);
            ic3 ic3Var = this.d.s;
            ic3Var.getClass();
            ic3Var.f.a(this);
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
                        ea4 ea4Var = this.d;
                        ea4Var.B1();
                        ea4Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            ea4 ea4Var2 = this.d;
            if (this.b0) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            ea4Var2.n0(i3);
        }
        if (this.y && this.e == null) {
            o94 o94Var2 = new o94(a.b);
            o94Var2.d(this.f);
            o94Var2.c(ve3Var);
            o94Var2.b();
            ea4 a2 = o94Var2.a();
            this.e = a2;
            a2.i0(new n10(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new c50(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            ea4 ea4Var = this.d;
            if (ea4Var == null) {
                return;
            }
            ea4Var.v1(textureView);
        }
    }

    @Override
    public void onRenderedFirstFrame() {
        this.N.onRenderedFirstFrame();
    }

    @Override
    public final void C(vz6 vz6Var) {
    }

    @Override
    public final void D(vz6 vz6Var) {
    }

    @Override
    public final void F(n94 n94Var) {
    }

    @Override
    public final void H(oh9 oh9Var) {
    }

    @Override
    public final void K(zn8 zn8Var) {
    }

    @Override
    public final void L(lo8 lo8Var) {
    }

    @Override
    public final void M(jm7 jm7Var) {
    }

    @Override
    public final void P(boolean z) {
    }

    @Override
    public final void a(rz6 rz6Var) {
    }

    @Override
    public final void b(tb3 tb3Var) {
    }

    @Override
    public final void c(int i) {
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
    public final void i(mo8 mo8Var) {
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void k(int i) {
    }

    @Override
    public final void l(n10 n10Var) {
    }

    @Override
    public final void n(edf edfVar) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void q(float f) {
    }

    @Override
    public final void s(n94 n94Var) {
    }

    @Override
    public final void t(int i) {
    }

    @Override
    public final void v(boolean z) {
    }

    @Override
    public final void y(k63 k63Var) {
    }

    @Override
    public final void E(cne cneVar, int i) {
    }

    @Override
    public final void N(int i, int i2) {
    }

    @Override
    public final void p(int i, boolean z) {
    }

    @Override
    public final void r(int i, nz6 nz6Var) {
    }

    @Override
    public final void x(ea4 ea4Var, fj2 fj2Var) {
    }

    @Override
    public final void B(int i, oo8 oo8Var, oo8 oo8Var2) {
    }

    @Override
    public final void d(al alVar, int i, long j) {
    }

    public ccf() {
        this(true, false);
    }
}
