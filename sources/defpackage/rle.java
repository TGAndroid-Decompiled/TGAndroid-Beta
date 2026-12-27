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
public class rle implements xw8, vke, ol, a38 {
    public static int s0;
    public static final HashSet t0 = new HashSet();
    public static HashMap u0;
    public boolean H;
    public boolean I;
    public Uri J;
    public boolean K;
    public boolean L;
    public boolean M;
    public ple N;
    public lle O;
    public gc9 P;
    public int Q;
    public boolean R;
    public ArrayList S;
    public ole T;
    public qle U;
    public ArrayList V;
    public Uri W;
    public Uri X;
    public String Y;
    public String Z;
    public final int a;
    public boolean a0;
    public kv3 b;
    public boolean b0;
    public boolean c;
    public final boolean c0;
    public td4 d;
    public DashMediaSource$Factory d0;
    public td4 e;
    public HlsMediaSource$Factory e0;
    public final bj3 f;
    public rd9 f0;
    public final Handler g0;
    public final ExtendedDefaultDataSourceFactory h;
    public final boolean h0;
    public List i0;
    public b3b j0;
    public boolean k0;
    public int l0;
    public boolean m0;
    public TextureView n;
    public long n0;
    public long o0;
    public long p0;
    public qq8 q0;
    public SurfaceView r;
    public final ArrayList r0;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public rle(boolean z, boolean z2) {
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
        bj3 bj3Var = new bj3(a.b, new vqh((byte) 13));
        this.f = bj3Var;
        if (z2) {
            wi3 wi3Var = bj3Var.f;
            wi3Var.getClass();
            vi3 vi3Var = new vi3(wi3Var);
            vi3Var.I.add(1);
            bj3Var.m(new wi3(vi3Var));
        }
        this.Q = 1;
        this.c0 = z;
        if (z) {
            e38.e().a(this, e38.Q4);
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
                        mk4.g(e, true);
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
            if (!kq7.g1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && p07.i(codecInfoAt, concat)) {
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

    public static qle O(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ArrayList arrayList2 = ((ole) obj).d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    qle qleVar = (qle) obj2;
                    if (qleVar.b()) {
                        return qleVar;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        ole oleVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!kq7.w1(i).r4.j3.f && arrayList != null) {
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
                    mk4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    qle d = qle.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                mk4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            qle qleVar = (qle) arrayList3.get(i5);
            String str2 = qleVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(qleVar.m) && !"hevc".equals(qleVar.m) && !"h265".equals(qleVar.m) && !"vp9".equals(qleVar.m)) || D0(qleVar.m))) {
                arrayList4.add(qleVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((qle) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            qle qleVar2 = (qle) obj;
            if (qleVar2.b) {
                arrayList6.add(new ole(qleVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 < size2) {
                        Object obj2 = arrayList6.get(i8);
                        i8++;
                        oleVar = (ole) obj2;
                        if (!oleVar.a && oleVar.b == qleVar2.i && oleVar.c == qleVar2.j) {
                            break;
                        }
                    } else {
                        oleVar = null;
                        break;
                    }
                }
                if (oleVar != null && !pxa.N0) {
                    oleVar.d.add(qleVar2);
                } else {
                    arrayList6.add(new ole(qleVar2));
                }
            }
        }
        return arrayList6;
    }

    public static qle a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((ole) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                qle qleVar = (qle) obj2;
                if (qleVar.b && qleVar.b()) {
                    return qleVar;
                }
            }
        }
        int size3 = arrayList.size();
        qle qleVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((ole) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                qle qleVar3 = (qle) obj4;
                if (!qleVar3.b && D0(qleVar3.m) && (qleVar2 == null || (i = qleVar3.i * qleVar3.j) > (i2 = qleVar2.i * qleVar2.j) || (i == i2 && qleVar3.l < qleVar2.l))) {
                    qleVar2 = qleVar3;
                }
            }
        }
        if (qleVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((ole) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    qle qleVar4 = (qle) obj6;
                    if (qleVar2 == null || qleVar2.i * qleVar2.j > qleVar4.i * qleVar4.j || qleVar4.l < qleVar2.l) {
                        qleVar2 = qleVar4;
                    }
                }
            }
        }
        return qleVar2;
    }

    public static qle b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((ole) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                qle qleVar = (qle) obj2;
                if (qleVar.b()) {
                    return qleVar;
                }
            }
        }
        int size3 = arrayList.size();
        qle qleVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((ole) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                qle qleVar3 = (qle) obj4;
                if (!qleVar3.b && (qleVar2 == null || qleVar2.i * qleVar2.j > qleVar3.i * qleVar3.j || qleVar3.l < qleVar2.l)) {
                    if (qleVar3.i <= 900 && qleVar3.j <= 900) {
                        qleVar2 = qleVar3;
                    }
                }
            }
        }
        if (qleVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((ole) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    qle qleVar4 = (qle) obj6;
                    if (qleVar2 == null || qleVar2.i * qleVar2.j > qleVar4.i * qleVar4.j || qleVar4.l < qleVar2.l) {
                        qleVar2 = qleVar4;
                    }
                }
            }
        }
        return qleVar2;
    }

    public static void m0(vh7 vh7Var, boolean z) {
        if (vh7Var == null) {
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("media_saved_pos", 0);
        sharedPreferences.edit().putBoolean(vh7.E0(vh7Var.k) + "_" + vh7Var.i1() + "loop", z).apply();
    }

    public static void n0(ole oleVar, vh7 vh7Var) {
        String str;
        if (vh7Var == null) {
            return;
        }
        long E0 = vh7.E0(vh7Var.k);
        int i1 = vh7Var.i1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (oleVar == null) {
            edit.remove(E0 + "_" + i1 + "q2");
        } else {
            String str2 = E0 + "_" + i1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(oleVar.b);
            sb.append("x");
            sb.append(oleVar.c);
            if (oleVar.a) {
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
    public final void A(g6e g6eVar) {
        qq8 qq8Var = this.q0;
        if (qq8Var != null) {
            an.h3(qq8Var);
        }
    }

    public final void A0(List list) {
        this.i0 = list;
        if (this.j0 == null && list != null && !list.isEmpty()) {
            this.j0 = new b3b();
        }
        td4 td4Var = this.d;
        if (td4Var != null) {
            td4Var.r1(list);
            b3b b3bVar = this.j0;
            if (b3bVar != null) {
                this.d.s1(b3bVar);
            }
        }
    }

    public final void B0(float f) {
        td4 td4Var = this.d;
        if (td4Var != null) {
            td4Var.R(f);
        }
        td4 td4Var2 = this.e;
        if (td4Var2 != null) {
            td4Var2.R(f);
        }
    }

    public final void C0(kv3 kv3Var) {
        this.b = kv3Var;
        td4 td4Var = this.d;
        if (kv3Var != null) {
            td4Var.s0 = new ui2(kv3Var, (byte) 6);
        } else {
            td4Var.s0 = null;
        }
    }

    @Override
    public final void G(cd4 cd4Var) {
        an.h3(new mge(this, cd4Var, (byte) 13));
    }

    @Override
    public final void I(int r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rle.I(int, boolean):void");
    }

    public final long J() {
        td4 td4Var = this.d;
        if (td4Var != null) {
            if (this.w) {
                return td4Var.b0();
            }
            return td4Var.getDuration();
        }
        return 0L;
    }

    public final xl2 Q(String str, String str2, String str3) {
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
            vl2 vl2Var = new vl2(str5, this.W, concat);
            vl2Var.e = str2;
            vl2Var.f = str3;
            return new xl2(new wl2(vl2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.S;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((ole) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                qle qleVar = (qle) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(qleVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = qleVar.g;
                if (document != null) {
                    str4 = document.mime_type;
                } else {
                    str4 = null;
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                vl2 vl2Var2 = new vl2(str4, qleVar.d, sb2);
                vl2Var2.e = str2;
                vl2Var2.f = str3;
                int i4 = qleVar.i;
                int i5 = qleVar.j;
                vl2Var2.a = i4;
                vl2Var2.b = i5;
                arrayList.add(new wl2(vl2Var2));
                size = i3;
            }
        }
        return new xl2(arrayList);
    }

    public final TLRPC.Document R() {
        long j;
        ArrayList arrayList;
        qle qleVar;
        TLRPC.Document document;
        td4 td4Var = this.d;
        if (td4Var != null) {
            if (!this.m0 && (qleVar = this.U) != null && (document = qleVar.g) != null) {
                return document;
            }
            td4Var.B1();
            cx4 cx4Var = td4Var.S;
            if (cx4Var == null) {
                j = 0;
            } else {
                j = cx4Var.p;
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
                    ArrayList arrayList2 = ((ole) obj).d;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        qle qleVar2 = (qle) obj2;
                        if (qleVar2.c == j) {
                            return qleVar2.g;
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
        td4 td4Var = this.d;
        if (td4Var != null) {
            return td4Var.j();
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
                                if (((qle) obj).c == document.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    td4 td4Var = this.d;
                    td4Var.B1();
                    cx4 cx4Var = td4Var.S;
                    if (cx4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            ole Z = Z(i4);
                            if (!Z.a && cx4Var.A == Z.b && cx4Var.B == Z.c && cx4Var.k == ((int) Math.floor(((qle) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                mk4.g(e, true);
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
        td4 td4Var = this.d;
        if (td4Var != null) {
            return td4Var.getDuration();
        }
        return 0L;
    }

    public final trb V(trb trbVar) {
        trb trbVar2 = trbVar;
        if (trbVar == null) {
            trbVar2 = new Object();
        }
        try {
            td4 td4Var = this.d;
            td4Var.B1();
            MediaFormat mediaFormat = ((j07) td4Var.g[0]).h0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    trbVar2.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    trbVar2.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return trbVar2;
    }

    public final ole W(Boolean bool) {
        ole oleVar = null;
        for (int i = 0; i < Y(); i++) {
            ole Z = Z(i);
            if (Z.a == bool.booleanValue() && (oleVar == null || oleVar.b * oleVar.c < Z.b * Z.c)) {
                oleVar = Z;
            }
        }
        return oleVar;
    }

    public final int Y() {
        ArrayList arrayList = this.S;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final ole Z(int i) {
        ArrayList arrayList = this.S;
        if (arrayList == null) {
            return W(Boolean.FALSE);
        }
        if (i >= 0 && i < arrayList.size()) {
            return (ole) this.S.get(i);
        }
        return W(Boolean.FALSE);
    }

    @Override
    public final void b(rme rmeVar) {
        if (!Objects.equals(rmeVar, rme.d)) {
            this.N.onVideoSizeChanged(rmeVar.a, rmeVar.b, 0, rmeVar.c);
        }
    }

    public final boolean c0() {
        if (!this.y || !this.M) {
            td4 td4Var = this.d;
            if (td4Var != null && td4Var.s()) {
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
            ArrayList arrayList3 = ((ole) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                qle qleVar = (qle) obj2;
                long j = qleVar.c;
                Uri uri = qleVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(qleVar.e, qleVar.f);
                if (qleVar.f != null) {
                    this.V.add(qleVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(qleVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(qleVar.i);
                    sb2.append("x");
                    sb2.append(qleVar.j);
                    String str2 = qleVar.m;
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
                        g19.A(",MIME=\"", str, "\"", sb2);
                    }
                    if (qleVar.b() && qleVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(qleVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(qleVar.a);
                    sb2.append("\"\n");
                    if (qleVar.c()) {
                        sb2.append(qleVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(qleVar.e);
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
        if (i == e38.Q4 && ((rle) objArr[0]) != this && c0() && !this.H) {
            f0();
        }
    }

    public final kj0 e0(long j, Uri uri, String str) {
        boolean z;
        e67 e67Var;
        g67 g67Var;
        fy3 fy3Var;
        fy3 fy3Var2;
        d67 d67Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        z57 z57Var = new z57();
        c67 c67Var = new c67();
        List list = Collections.EMPTY_LIST;
        vv4 vv4Var = t06.b;
        tq9 tq9Var = tq9.e;
        e67 e67Var2 = new e67();
        h67 h67Var = h67.d;
        if (c67Var.b != null && c67Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        i4h.q(z);
        if (uri != null) {
            if (c67Var.a != null) {
                d67Var = new d67(c67Var);
            } else {
                d67Var = null;
            }
            e67Var = e67Var2;
            g67Var = new g67(uri, null, d67Var, null, list, null, tq9Var, -9223372036854775807L);
        } else {
            e67Var = e67Var2;
            g67Var = null;
        }
        l67 l67Var = new l67("", new a67(z57Var), g67Var, new f67(e67Var), t67.M, h67Var);
        if (j != 0) {
            e32 e32Var = new e32(this, j, (byte) 17);
            ha8 ha8Var = new ha8(new qg3(), (byte) 27);
            Object obj = new Object();
            ?? obj2 = new Object();
            l67Var.b.getClass();
            l67Var.b.getClass();
            d67 d67Var2 = l67Var.b.c;
            if (d67Var2 == null) {
                fy3Var2 = fy3.u;
            } else {
                synchronized (obj) {
                    if (!d67Var2.equals(null)) {
                        fy3Var = t63.j(d67Var2);
                    } else {
                        fy3Var = null;
                    }
                    fy3Var.getClass();
                }
                fy3Var2 = fy3Var;
            }
            return new sd9(l67Var, e32Var, ha8Var, fy3Var2, obj2, 1048576, null);
        }
        str.getClass();
        if (!str.equals("hls")) {
            if (!str.equals("dash")) {
                rd9 rd9Var = this.f0;
                if (rd9Var == null) {
                    rd9Var = new rd9(extendedDefaultDataSourceFactory, new qg3());
                    this.f0 = rd9Var;
                }
                return rd9Var.d(l67Var);
            }
            DashMediaSource$Factory dashMediaSource$Factory = this.d0;
            DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
            if (dashMediaSource$Factory == null) {
                ?? r1 = new wc7(extendedDefaultDataSourceFactory) {
                    public final sl2 a;
                    public final cc3 b;
                    public final t63 c;
                    public final zn2 d;
                    public final yhg e;
                    public final short f;
                    public final int g;

                    {
                        sl2 sl2Var = new sl2(extendedDefaultDataSourceFactory);
                        this.a = sl2Var;
                        this.b = extendedDefaultDataSourceFactory;
                        this.c = new t63((byte) 3);
                        this.e = new Object();
                        this.f = (short) 30000;
                        this.g = 5000000;
                        this.d = new zn2((byte) 18);
                        ((h61) sl2Var.c).b = true;
                    }

                    @Override
                    public final wc7 a() {
                        ((h61) this.a.c).b = true;
                        return this;
                    }

                    @Override
                    public final wc7 b(ceh cehVar) {
                        ((h61) this.a.c).c = cehVar;
                        return this;
                    }

                    @Override
                    public final wc7 c() {
                        Object obj3 = this.a.c;
                        return this;
                    }

                    @Override
                    public final kj0 d(l67 l67Var2) {
                        xe8 xe8Var;
                        l67Var2.b.getClass();
                        xe8 ya3Var = new ya3();
                        List list2 = l67Var2.b.e;
                        if (!list2.isEmpty()) {
                            xe8Var = new sl2(ya3Var, list2, false, (byte) 29);
                        } else {
                            xe8Var = ya3Var;
                        }
                        return new fb3(l67Var2, this.b, xe8Var, this.a, this.d, this.c.q(l67Var2), this.e, this.f, this.g);
                    }
                };
                this.d0 = r1;
                dashMediaSource$Factory2 = r1;
            }
            return dashMediaSource$Factory2.d(l67Var);
        }
        HlsMediaSource$Factory hlsMediaSource$Factory = this.e0;
        HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
        if (hlsMediaSource$Factory == null) {
            ?? r12 = new wc7(extendedDefaultDataSourceFactory) {
                public final xv6 a;
                public vg3 b;
                public ceh c;
                public final t63 i = new t63((byte) 3);
                public final ju7 f = new Object();
                public final ef3 g = zg3.Q;
                public final yhg j = new Object();
                public final zn2 h = new zn2((byte) 18);
                public final boolean l = true;
                public final long m = -9223372036854775807L;
                public final boolean k = true;
                public byte e = 3;
                public boolean d = true;

                {
                    this.a = new xv6(extendedDefaultDataSourceFactory);
                }

                @Override
                public final wc7 a() {
                    this.d = true;
                    return this;
                }

                @Override
                public final wc7 b(ceh cehVar) {
                    this.c = cehVar;
                    return this;
                }

                @Override
                public final wc7 c() {
                    this.e = (byte) 3;
                    return this;
                }

                @Override
                public final it5 d(l67 l67Var2) {
                    l67Var2.b.getClass();
                    vg3 vg3Var = this.b;
                    vg3 vg3Var2 = vg3Var;
                    if (vg3Var == null) {
                        ?? obj3 = new Object();
                        obj3.c = new ceh((byte) 18);
                        obj3.b = (byte) 3;
                        this.b = obj3;
                        vg3Var2 = obj3;
                    }
                    vg3 vg3Var3 = vg3Var2;
                    ceh cehVar = this.c;
                    if (cehVar != null) {
                        vg3Var3.c = cehVar;
                    }
                    vg3Var3.a = this.d;
                    vg3Var3.b = this.e;
                    List list2 = l67Var2.b.e;
                    boolean isEmpty = list2.isEmpty();
                    pt5 pt5Var = this.f;
                    if (!isEmpty) {
                        pt5Var = new ti4(pt5Var, list2, (byte) 1);
                    }
                    fy3 q = this.i.q(l67Var2);
                    this.g.getClass();
                    xv6 xv6Var = this.a;
                    yhg yhgVar = this.j;
                    return new it5(l67Var2, xv6Var, vg3Var3, this.h, q, yhgVar, new zg3(xv6Var, yhgVar, pt5Var), this.m, this.k, this.l ? 1 : 0);
                }
            };
            this.e0 = r12;
            hlsMediaSource$Factory2 = r12;
        }
        return hlsMediaSource$Factory2.d(l67Var);
    }

    public void f0() {
        this.M = false;
        td4 td4Var = this.d;
        if (td4Var != null) {
            td4Var.V(false);
        }
        td4 td4Var2 = this.e;
        if (td4Var2 != null) {
            td4Var2.V(false);
        }
        if (this.O != null) {
            this.g0.removeCallbacksAndMessages(null);
            this.O.m(false, null);
        }
    }

    public void g0() {
        this.M = true;
        if (this.y && (!this.L || !this.K)) {
            td4 td4Var = this.d;
            if (td4Var != null) {
                td4Var.V(false);
            }
            td4 td4Var2 = this.e;
            if (td4Var2 != null) {
                td4Var2.V(false);
                return;
            }
            return;
        }
        td4 td4Var3 = this.d;
        if (td4Var3 != null) {
            td4Var3.V(true);
        }
        td4 td4Var4 = this.e;
        if (td4Var4 != null) {
            td4Var4.V(true);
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

    public final void j0(ArrayList arrayList, ole oleVar) {
        int i;
        ArrayList arrayList2;
        this.S = arrayList;
        this.T = oleVar;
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
        if (oleVar != null && (arrayList2 = this.S) != null) {
            i = arrayList2.indexOf(oleVar);
        } else {
            i = -1;
        }
        this.l0 = i;
        v0(true, oleVar);
        if (this.k0) {
            this.l0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        jv6 jv6Var = null;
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
        jv6 jv6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            jv6 jv6Var3 = new jv6(e0(0L, uri3, str3));
            if (i == 0) {
                jv6Var = jv6Var3;
            } else {
                jv6Var2 = jv6Var3;
            }
        }
        this.d.o1(jv6Var, true);
        this.d.d();
        this.e.o1(jv6Var2, true);
        this.e.d();
        t0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        t0.remove(Integer.valueOf(this.a));
        td4 td4Var = this.d;
        if (td4Var != null) {
            td4Var.h1();
            this.d = null;
        }
        td4 td4Var2 = this.e;
        if (td4Var2 != null) {
            td4Var2.h1();
            this.e = null;
        }
        if (this.c0) {
            e38.e().n(this, e38.Q4);
        }
    }

    @Override
    public final void n(e6e e6eVar) {
        qq8 qq8Var = this.q0;
        if (qq8Var != null) {
            an.h3(qq8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override
    public final void onRenderedFirstFrame(nl nlVar) {
        this.p0 = -9223372036854775807L;
        this.o0 = -9223372036854775807L;
        ple pleVar = this.N;
        if (pleVar != null) {
            pleVar.onRenderedFirstFrame(nlVar);
        }
    }

    @Override
    public final void onSeekStarted(nl nlVar) {
        ple pleVar = this.N;
        if (pleVar != null) {
            pleVar.onSeekStarted(nlVar);
        }
    }

    public final void p0(long j, boolean z) {
        bha bhaVar;
        td4 td4Var = this.d;
        if (td4Var != null) {
            if (z) {
                bhaVar = bha.d;
            } else {
                bhaVar = bha.c;
            }
            td4Var.q1(bhaVar);
            this.d.l1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        bha bhaVar;
        if (this.d != null) {
            if (runnable != null) {
                this.r0.add(runnable);
            }
            td4 td4Var = this.d;
            if (z) {
                bhaVar = bha.d;
            } else {
                bhaVar = bha.c;
            }
            td4Var.q1(bhaVar);
            this.d.l1(j);
        }
    }

    public final void r0(boolean z) {
        int i;
        if (this.b0 != z) {
            this.b0 = z;
            td4 td4Var = this.d;
            if (td4Var != null) {
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                td4Var.n0(i);
            }
        }
    }

    public final void s0(boolean z) {
        float f;
        td4 td4Var = this.d;
        float f2 = 1.0f;
        if (td4Var != null) {
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            td4Var.R(f);
        }
        td4 td4Var2 = this.e;
        if (td4Var2 != null) {
            if (z) {
                f2 = 0.0f;
            }
            td4Var2.R(f2);
        }
    }

    @Override
    public final void t(nl nlVar, p67 p67Var) {
        cx4 cx4Var;
        int i = p67Var.b;
        if ((i == 0 || i == 2) && (cx4Var = p67Var.c) != null) {
            long j = cx4Var.p;
            if (j != 0 && j != this.n0) {
                this.n0 = j;
                qq8 qq8Var = this.q0;
                if (qq8Var != null) {
                    an.h3(qq8Var);
                }
            }
        }
    }

    public void t0(boolean z) {
        this.M = z;
        if (z && this.y && (!this.L || !this.K)) {
            td4 td4Var = this.d;
            if (td4Var != null) {
                td4Var.V(false);
            }
            td4 td4Var2 = this.e;
            if (td4Var2 != null) {
                td4Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        td4 td4Var3 = this.d;
        if (td4Var3 != null) {
            td4Var3.V(z);
        }
        td4 td4Var4 = this.e;
        if (td4Var4 != null) {
            td4Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            td4 td4Var = this.d;
            if (td4Var != null) {
                float f2 = 1.0f;
                if (f > 1.0f) {
                    f2 = 0.98f;
                }
                td4Var.a(new jw8(f, f2));
            }
        } catch (Exception unused) {
        }
    }

    @Override
    public final void v(nl nlVar, int i) {
        if (i == 1) {
            ple pleVar = this.N;
            if (pleVar != null) {
                pleVar.onSeekFinished(nlVar);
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

    public final void v0(boolean r21, defpackage.ole r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rle.v0(boolean, ole):void");
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        td4 td4Var = this.d;
        if (td4Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            td4Var.i0(new c20(i5, 0, i4, 1, false, 0, true), false);
        }
        td4 td4Var2 = this.e;
        if (td4Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            td4Var2.i0(new c20(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            td4 td4Var = this.d;
            if (td4Var == null) {
                return;
            }
            td4Var.u1(surface);
        }
    }

    public final void y0(SurfaceView surfaceView) {
        SurfaceHolder holder;
        if (this.r != surfaceView) {
            this.r = surfaceView;
            td4 td4Var = this.d;
            if (td4Var == null) {
                return;
            }
            td4Var.B1();
            if (surfaceView == null) {
                holder = null;
            } else {
                holder = surfaceView.getHolder();
            }
            td4Var.Q(holder);
        }
    }

    public final void z() {
        int i;
        int i2;
        bi3 bi3Var;
        int i3;
        HashMap hashMap = new HashMap();
        hashMap.put(ex8.c.a, 144179200);
        uh0 uh0Var = new uh0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        qh3.a(i2, 0, "bufferForPlaybackMs", "0");
        qh3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        qh3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        qh3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        qh3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        qh3.a(0, 0, "backBufferDurationMs", "0");
        qh3 qh3Var = new qh3(uh0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        if (this.d == null) {
            if (this.O != null) {
                bi3Var = new mle(this, a.b);
            } else {
                bi3Var = new bi3(a.b);
            }
            bi3Var.c = true;
            dd4 dd4Var = new dd4(a.b);
            i4h.q(!dd4Var.A);
            dd4Var.c = new th3(bi3Var, (byte) 4);
            dd4Var.d(this.f);
            dd4Var.c(qh3Var);
            dd4Var.b();
            td4 a = dd4Var.a();
            this.d = a;
            List list = this.i0;
            if (list != null) {
                a.r1(list);
            }
            b3b b3bVar = this.j0;
            if (b3bVar != null) {
                this.d.s1(b3bVar);
            }
            this.d.i0(new c20(3, 0, 1, 1, false, 0, true), false);
            ff3 ff3Var = this.d.s;
            ff3Var.getClass();
            ff3Var.f.a(this);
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
                        td4 td4Var = this.d;
                        td4Var.B1();
                        td4Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            td4 td4Var2 = this.d;
            if (this.b0) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            td4Var2.n0(i3);
        }
        if (this.y && this.e == null) {
            dd4 dd4Var2 = new dd4(a.b);
            dd4Var2.d(this.f);
            dd4Var2.c(qh3Var);
            dd4Var2.b();
            td4 a2 = dd4Var2.a();
            this.e = a2;
            a2.i0(new c20(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new r50(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            td4 td4Var = this.d;
            if (td4Var == null) {
                return;
            }
            td4Var.v1(textureView);
        }
    }

    @Override
    public void onRenderedFirstFrame() {
        this.N.onRenderedFirstFrame();
    }

    @Override
    public final void C(t67 t67Var) {
    }

    @Override
    public final void D(t67 t67Var) {
    }

    @Override
    public final void F(cd4 cd4Var) {
    }

    @Override
    public final void H(tq9 tq9Var) {
    }

    @Override
    public final void K(jw8 jw8Var) {
    }

    @Override
    public final void L(vw8 vw8Var) {
    }

    @Override
    public final void M(mt7 mt7Var) {
    }

    @Override
    public final void P(boolean z) {
    }

    @Override
    public final void a(p67 p67Var) {
    }

    @Override
    public final void c(int i) {
    }

    @Override
    public final void d(ww8 ww8Var) {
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
    public final void i(qe3 qe3Var) {
    }

    @Override
    public final void k(boolean z) {
    }

    @Override
    public final void l(c20 c20Var) {
    }

    @Override
    public final void m(rme rmeVar) {
    }

    @Override
    public final void o(cd4 cd4Var) {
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
    public final void y(g93 g93Var) {
    }

    @Override
    public final void E(awd awdVar, int i) {
    }

    @Override
    public final void N(int i, int i2) {
    }

    @Override
    public final void q(int i, boolean z) {
    }

    @Override
    public final void s(int i, l67 l67Var) {
    }

    @Override
    public final void x(td4 td4Var, sl2 sl2Var) {
    }

    @Override
    public final void B(int i, yw8 yw8Var, yw8 yw8Var2) {
    }

    @Override
    public final void j(nl nlVar, int i, long j) {
    }

    public rle() {
        this(true, false);
    }
}
