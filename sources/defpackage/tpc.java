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
public class tpc implements vo8, lpc, pk, nv7 {
    public static int m0;
    public static final HashSet n0 = new HashSet();
    public static HashMap o0;
    public boolean E;
    public boolean F;
    public Uri G;
    public boolean H;
    public boolean I;
    public boolean J;
    public rpc K;
    public npc L;
    public int M;
    public boolean N;
    public ArrayList O;
    public qpc P;
    public spc Q;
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
    public tr3 b;
    public i59 b0;
    public boolean c;
    public final Handler c0;
    public q94 d;
    public final boolean d0;
    public q94 e;
    public boolean e0;
    public final hg3 f;
    public int f0;
    public boolean g0;
    public final ExtendedDefaultDataSourceFactory h;
    public long h0;
    public long i0;
    public long j0;
    public oi8 k0;
    public final ArrayList l0;
    public TextureView n;
    public SurfaceView r;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public tpc(boolean z, boolean z2) {
        int i = m0;
        m0 = i + 1;
        this.a = i;
        this.c0 = new Handler(Looper.getMainLooper());
        this.e0 = false;
        this.f0 = -1;
        this.i0 = -9223372036854775807L;
        this.j0 = -9223372036854775807L;
        this.l0 = new ArrayList();
        this.d0 = z2;
        this.h = new ExtendedDefaultDataSourceFactory(a.b, "Mozilla/5.0 (X11; Linux x86_64; rv:10.0) Gecko/20150101 Firefox/47.0 (Chrome)");
        hg3 hg3Var = new hg3(a.b, new elf((byte) 13));
        this.f = hg3Var;
        if (z2) {
            cg3 cg3Var = hg3Var.f;
            cg3Var.getClass();
            bg3 bg3Var = new bg3(cg3Var);
            bg3Var.I.add(1);
            hg3Var.m(new cg3(bg3Var));
        }
        this.M = 1;
        this.Y = z;
        if (z) {
            rv7.e().a(this, rv7.M4);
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
                        bg4.g(e, true);
                        return false;
                    }
            }
        }
        if (concat != null) {
            HashMap hashMap = o0;
            if (hashMap == null) {
                hashMap = new HashMap();
                o0 = hashMap;
            }
            Boolean bool = (Boolean) hashMap.get(concat);
            if (bool != null) {
                return bool.booleanValue();
            }
            if (!lj7.e1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && ot6.i(codecInfoAt, concat)) {
                        for (String str2 : codecInfoAt.getSupportedTypes()) {
                            if (str2.equalsIgnoreCase(concat)) {
                                o0.put(concat, Boolean.TRUE);
                                return true;
                            }
                        }
                        continue;
                    }
                }
                o0.put(concat, Boolean.FALSE);
                return false;
            }
        }
        return false;
    }

    public static spc O(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ArrayList arrayList2 = ((qpc) obj).d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    spc spcVar = (spc) obj2;
                    if (spcVar.b()) {
                        return spcVar;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        qpc qpcVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!lj7.s1(i).n4.b3.f && arrayList != null) {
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
                    bg4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    spc d = spc.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                bg4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            spc spcVar = (spc) arrayList3.get(i5);
            String str2 = spcVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(spcVar.m) && !"hevc".equals(spcVar.m) && !"h265".equals(spcVar.m) && !"vp9".equals(spcVar.m)) || C0(spcVar.m))) {
                arrayList4.add(spcVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((spc) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            spc spcVar2 = (spc) obj;
            if (spcVar2.b) {
                arrayList6.add(new qpc(spcVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 < size2) {
                        Object obj2 = arrayList6.get(i8);
                        i8++;
                        qpcVar = (qpc) obj2;
                        if (!qpcVar.a && qpcVar.b == spcVar2.i && qpcVar.c == spcVar2.j) {
                            break;
                        }
                    } else {
                        qpcVar = null;
                        break;
                    }
                }
                if (qpcVar != null && !goa.N0) {
                    qpcVar.d.add(spcVar2);
                } else {
                    arrayList6.add(new qpc(spcVar2));
                }
            }
        }
        return arrayList6;
    }

    public static spc a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((qpc) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                spc spcVar = (spc) obj2;
                if (spcVar.b && spcVar.b()) {
                    return spcVar;
                }
            }
        }
        int size3 = arrayList.size();
        spc spcVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((qpc) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                spc spcVar3 = (spc) obj4;
                if (!spcVar3.b && C0(spcVar3.m) && (spcVar2 == null || (i = spcVar3.i * spcVar3.j) > (i2 = spcVar2.i * spcVar2.j) || (i == i2 && spcVar3.l < spcVar2.l))) {
                    spcVar2 = spcVar3;
                }
            }
        }
        if (spcVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((qpc) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    spc spcVar4 = (spc) obj6;
                    if (spcVar2 == null || spcVar2.i * spcVar2.j > spcVar4.i * spcVar4.j || spcVar4.l < spcVar2.l) {
                        spcVar2 = spcVar4;
                    }
                }
            }
        }
        return spcVar2;
    }

    public static spc b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((qpc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                spc spcVar = (spc) obj2;
                if (spcVar.b()) {
                    return spcVar;
                }
            }
        }
        int size3 = arrayList.size();
        spc spcVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((qpc) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                spc spcVar3 = (spc) obj4;
                if (!spcVar3.b && (spcVar2 == null || spcVar2.i * spcVar2.j > spcVar3.i * spcVar3.j || spcVar3.l < spcVar2.l)) {
                    if (spcVar3.i <= 900 && spcVar3.j <= 900) {
                        spcVar2 = spcVar3;
                    }
                }
            }
        }
        if (spcVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((qpc) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    spc spcVar4 = (spc) obj6;
                    if (spcVar2 == null || spcVar2.i * spcVar2.j > spcVar4.i * spcVar4.j || spcVar4.l < spcVar2.l) {
                        spcVar2 = spcVar4;
                    }
                }
            }
        }
        return spcVar2;
    }

    public static void m0(ab7 ab7Var, boolean z) {
        if (ab7Var == null) {
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("media_saved_pos", 0);
        sharedPreferences.edit().putBoolean(ab7.B0(ab7Var.k) + "_" + ab7Var.f1() + "loop", z).apply();
    }

    public static void n0(qpc qpcVar, ab7 ab7Var) {
        String str;
        if (ab7Var == null) {
            return;
        }
        long B0 = ab7.B0(ab7Var.k);
        int f1 = ab7Var.f1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (qpcVar == null) {
            edit.remove(B0 + "_" + f1 + "q2");
        } else {
            String str2 = B0 + "_" + f1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(qpcVar.b);
            sb.append("x");
            sb.append(qpcVar.c);
            if (qpcVar.a) {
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
        q94 q94Var = this.d;
        if (q94Var != null) {
            q94Var.R(f);
        }
        q94 q94Var2 = this.e;
        if (q94Var2 != null) {
            q94Var2.R(f);
        }
    }

    public final void B0(tr3 tr3Var) {
        this.b = tr3Var;
        q94 q94Var = this.d;
        if (tr3Var != null) {
            q94Var.s0 = new wg2(tr3Var, (byte) 7);
        } else {
            q94Var.s0 = null;
        }
    }

    @Override
    public final void F(c94 c94Var) {
        bm.f3(new hlc(this, c94Var, (byte) 10));
    }

    @Override
    public final void H(int r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tpc.H(int, boolean):void");
    }

    public final void I() {
        int i;
        int i2;
        kf3 kf3Var;
        int i3;
        HashMap hashMap = new HashMap();
        hashMap.put(cp8.c.a, 144179200);
        lg0 lg0Var = new lg0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        af3.a(i2, 0, "bufferForPlaybackMs", "0");
        af3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        af3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        af3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        af3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        af3.a(0, 0, "backBufferDurationMs", "0");
        af3 af3Var = new af3(lg0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        if (this.d == null) {
            if (this.L != null) {
                kf3Var = new opc(this, a.b);
            } else {
                kf3Var = new kf3(a.b);
            }
            kf3Var.c = true;
            d94 d94Var = new d94(a.b);
            k7f.p(!d94Var.A);
            d94Var.c = new df3(kf3Var, (byte) 3);
            hg3 hg3Var = this.f;
            k7f.p(!d94Var.A);
            hg3Var.getClass();
            d94Var.e = new df3(hg3Var, (byte) 2);
            d94Var.b(af3Var);
            k7f.p(!d94Var.A);
            d94Var.C = false;
            q94 a = d94Var.a();
            this.d = a;
            a.i0(new y00(3, 0, 1, 1, false, 0, true), false);
            zc3 zc3Var = this.d.s;
            zc3Var.getClass();
            zc3Var.f.a(this);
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
                        q94 q94Var = this.d;
                        q94Var.y1();
                        q94Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            q94 q94Var2 = this.d;
            if (this.X) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            q94Var2.n0(i3);
        }
        if (this.y && this.e == null) {
            d94 d94Var2 = new d94(a.b);
            hg3 hg3Var2 = this.f;
            k7f.p(!d94Var2.A);
            hg3Var2.getClass();
            d94Var2.e = new df3(hg3Var2, (byte) 2);
            d94Var2.b(af3Var);
            k7f.p(!d94Var2.A);
            d94Var2.C = false;
            q94 a2 = d94Var2.a();
            this.e = a2;
            a2.i0(new y00(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new j40(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final long N() {
        q94 q94Var = this.d;
        if (q94Var != null) {
            if (this.w) {
                return q94Var.b0();
            }
            return q94Var.getDuration();
        }
        return 0L;
    }

    public final ak2 Q(String str, String str2, String str3) {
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
            yj2 yj2Var = new yj2(str5, this.S, concat);
            yj2Var.e = str2;
            yj2Var.f = str3;
            return new ak2(new zj2(yj2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((qpc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                spc spcVar = (spc) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(spcVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = spcVar.g;
                if (document != null) {
                    str4 = document.mime_type;
                } else {
                    str4 = null;
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                yj2 yj2Var2 = new yj2(str4, spcVar.d, sb2);
                yj2Var2.e = str2;
                yj2Var2.f = str3;
                int i4 = spcVar.i;
                int i5 = spcVar.j;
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
        spc spcVar;
        TLRPC.Document document;
        q94 q94Var = this.d;
        if (q94Var != null) {
            if (!this.g0 && (spcVar = this.Q) != null && (document = spcVar.g) != null) {
                return document;
            }
            q94Var.y1();
            hs4 hs4Var = q94Var.S;
            if (hs4Var == null) {
                j = 0;
            } else {
                j = hs4Var.p;
            }
            if (j == 0 && this.g0) {
                j = this.h0;
            }
            if (j != 0 && (arrayList = this.O) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ArrayList arrayList2 = ((qpc) obj).d;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        spc spcVar2 = (spc) obj2;
                        if (spcVar2.c == j) {
                            return spcVar2.g;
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
        long j = this.j0;
        if (j != -9223372036854775807L) {
            return j;
        }
        q94 q94Var = this.d;
        if (q94Var != null) {
            return q94Var.n();
        }
        return 0L;
    }

    public final int T() {
        TLRPC.Document document;
        if (this.f0 == -1) {
            try {
                if (this.e0) {
                    for (int i = 0; i < Y(); i++) {
                        if (Z(i).a) {
                            return i;
                        }
                    }
                }
                if (this.d != null) {
                    if (this.g0) {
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
                                if (((spc) obj).c == document.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    q94 q94Var = this.d;
                    q94Var.y1();
                    hs4 hs4Var = q94Var.S;
                    if (hs4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            qpc Z = Z(i4);
                            if (!Z.a && hs4Var.A == Z.b && hs4Var.B == Z.c && hs4Var.k == ((int) Math.floor(((spc) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                bg4.g(e, true);
                return -1;
            }
        }
        return this.f0;
    }

    public final long U() {
        long j = this.i0;
        if (j != -9223372036854775807L) {
            return j;
        }
        q94 q94Var = this.d;
        if (q94Var != null) {
            return q94Var.getDuration();
        }
        return 0L;
    }

    public final cib V(cib cibVar) {
        cib cibVar2 = cibVar;
        if (cibVar == null) {
            cibVar2 = new Object();
        }
        try {
            q94 q94Var = this.d;
            q94Var.y1();
            MediaFormat mediaFormat = ((jt6) q94Var.g[0]).e0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    cibVar2.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    cibVar2.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return cibVar2;
    }

    public final qpc W(Boolean bool) {
        qpc qpcVar = null;
        for (int i = 0; i < Y(); i++) {
            qpc Z = Z(i);
            if (Z.a == bool.booleanValue() && (qpcVar == null || qpcVar.b * qpcVar.c < Z.b * Z.c)) {
                qpcVar = Z;
            }
        }
        return qpcVar;
    }

    public final int Y() {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final qpc Z(int i) {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return W(Boolean.FALSE);
        }
        if (i >= 0 && i < arrayList.size()) {
            return (qpc) this.O.get(i);
        }
        return W(Boolean.FALSE);
    }

    @Override
    public final void b(qqc qqcVar) {
        if (!Objects.equals(qqcVar, qqc.d)) {
            this.K.onVideoSizeChanged(qqcVar.a, qqcVar.b, 0, qqcVar.c);
        }
    }

    public final boolean c0() {
        if (!this.y || !this.J) {
            q94 q94Var = this.d;
            if (q94Var != null && q94Var.s()) {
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
            ArrayList arrayList3 = ((qpc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                spc spcVar = (spc) obj2;
                long j = spcVar.c;
                Uri uri = spcVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(spcVar.e, spcVar.f);
                if (spcVar.f != null) {
                    this.R.add(spcVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(spcVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(spcVar.i);
                    sb2.append("x");
                    sb2.append(spcVar.j);
                    String str2 = spcVar.m;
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
                        ct8.A(",MIME=\"", str, "\"", sb2);
                    }
                    if (spcVar.b() && spcVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(spcVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(spcVar.a);
                    sb2.append("\"\n");
                    if (spcVar.c()) {
                        sb2.append(spcVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(spcVar.e);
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
        if (i == rv7.M4 && ((tpc) objArr[0]) != this && c0() && !this.E) {
            f0();
        }
    }

    public final bi0 e0(long j, Uri uri, String str) {
        boolean z;
        dz6 dz6Var;
        fz6 fz6Var;
        ou3 ou3Var;
        ou3 ou3Var2;
        cz6 cz6Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        yy6 yy6Var = new yy6();
        bz6 bz6Var = new bz6();
        List list = Collections.EMPTY_LIST;
        wu5 wu5Var = yu5.b;
        ii9 ii9Var = ii9.e;
        dz6 dz6Var2 = new dz6();
        gz6 gz6Var = gz6.d;
        if (bz6Var.b != null && bz6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        k7f.p(z);
        if (uri != null) {
            if (bz6Var.a != null) {
                cz6Var = new cz6(bz6Var);
            } else {
                cz6Var = null;
            }
            dz6Var = dz6Var2;
            fz6Var = new fz6(uri, null, cz6Var, null, list, null, ii9Var, -9223372036854775807L);
        } else {
            dz6Var = dz6Var2;
            fz6Var = null;
        }
        kz6 kz6Var = new kz6("", new zy6(yy6Var), fz6Var, new ez6(dz6Var), sz6.M, gz6Var);
        if (j != 0) {
            m12 m12Var = new m12(this, j, (byte) 15);
            x78 x78Var = new x78(new zd3(), (byte) 21);
            Object obj = new Object();
            yhf yhfVar = new yhf((byte) 17);
            kz6Var.b.getClass();
            kz6Var.b.getClass();
            cz6 cz6Var2 = kz6Var.b.c;
            if (cz6Var2 == null) {
                ou3Var2 = ou3.u;
            } else {
                synchronized (obj) {
                    if (!cz6Var2.equals(null)) {
                        ou3Var = v37.x(cz6Var2);
                    } else {
                        ou3Var = null;
                    }
                    ou3Var.getClass();
                }
                ou3Var2 = ou3Var;
            }
            return new j59(kz6Var, m12Var, x78Var, ou3Var2, yhfVar, 1048576, null);
        }
        str.getClass();
        if (!str.equals("hls")) {
            if (!str.equals("dash")) {
                i59 i59Var = this.b0;
                if (i59Var == null) {
                    i59Var = new i59(extendedDefaultDataSourceFactory, new zd3());
                    this.b0 = i59Var;
                }
                return i59Var.d(kz6Var);
            }
            DashMediaSource$Factory dashMediaSource$Factory = this.Z;
            DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
            if (dashMediaSource$Factory == null) {
                ?? r1 = new y57(extendedDefaultDataSourceFactory) {
                    public final vj2 a;
                    public final aa3 b;
                    public final v37 c;
                    public final hn7 d;
                    public final yhf e;
                    public final short f;
                    public final int g;

                    {
                        vj2 vj2Var = new vj2(extendedDefaultDataSourceFactory);
                        this.a = vj2Var;
                        this.b = extendedDefaultDataSourceFactory;
                        this.c = new v37();
                        this.e = new yhf((byte) 17);
                        this.f = (short) 30000;
                        this.g = 5000000;
                        this.d = new hn7((byte) 17);
                        ((w41) vj2Var.c).b = true;
                    }

                    @Override
                    public final y57 a() {
                        ((w41) this.a.c).b = true;
                        return this;
                    }

                    @Override
                    public final y57 b() {
                        Object obj2 = this.a.c;
                        return this;
                    }

                    @Override
                    public final y57 c(utf utfVar) {
                        ((w41) this.a.c).c = utfVar;
                        return this;
                    }

                    @Override
                    public final bi0 d(kz6 kz6Var2) {
                        w68 w68Var;
                        kz6Var2.b.getClass();
                        w68 w83Var = new w83();
                        List list2 = kz6Var2.b.e;
                        if (!list2.isEmpty()) {
                            w68Var = new u37(w83Var, list2, false, (byte) 26);
                        } else {
                            w68Var = w83Var;
                        }
                        return new d93(kz6Var2, this.b, w68Var, this.a, this.d, this.c.G(kz6Var2), this.e, this.f, this.g);
                    }
                };
                this.Z = r1;
                dashMediaSource$Factory2 = r1;
            }
            return dashMediaSource$Factory2.d(kz6Var);
        }
        HlsMediaSource$Factory hlsMediaSource$Factory = this.a0;
        HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
        if (hlsMediaSource$Factory == null) {
            ?? r12 = new y57(extendedDefaultDataSourceFactory) {
                public final xi9 a;
                public ee3 b;
                public utf c;
                public final v37 i = new v37();
                public final yef f = new yef((byte) 17);
                public final yc3 g = ie3.N;
                public final yhf j = new yhf((byte) 17);
                public final hn7 h = new hn7((byte) 17);
                public final boolean l = true;
                public final long m = -9223372036854775807L;
                public final boolean k = true;
                public byte e = 3;
                public boolean d = true;

                {
                    this.a = new xi9(extendedDefaultDataSourceFactory);
                }

                @Override
                public final y57 a() {
                    this.d = true;
                    return this;
                }

                @Override
                public final y57 b() {
                    this.e = (byte) 3;
                    return this;
                }

                @Override
                public final y57 c(utf utfVar) {
                    this.c = utfVar;
                    return this;
                }

                @Override
                public final pn5 d(kz6 kz6Var2) {
                    kz6Var2.b.getClass();
                    ee3 ee3Var = this.b;
                    ee3 ee3Var2 = ee3Var;
                    if (ee3Var == null) {
                        ?? obj2 = new Object();
                        obj2.c = new utf((byte) 17);
                        obj2.b = (byte) 3;
                        this.b = obj2;
                        ee3Var2 = obj2;
                    }
                    ee3 ee3Var3 = ee3Var2;
                    utf utfVar = this.c;
                    if (utfVar != null) {
                        ee3Var3.c = utfVar;
                    }
                    ee3Var3.a = this.d;
                    ee3Var3.b = this.e;
                    List list2 = kz6Var2.b.e;
                    boolean isEmpty = list2.isEmpty();
                    wn5 wn5Var = this.f;
                    if (!isEmpty) {
                        wn5Var = new vj2(wn5Var, list2, (byte) 28);
                    }
                    ou3 G = this.i.G(kz6Var2);
                    this.g.getClass();
                    xi9 xi9Var = this.a;
                    yhf yhfVar2 = this.j;
                    return new pn5(kz6Var2, xi9Var, ee3Var3, this.h, G, yhfVar2, new ie3(xi9Var, yhfVar2, wn5Var), this.m, this.k, this.l ? 1 : 0);
                }
            };
            this.a0 = r12;
            hlsMediaSource$Factory2 = r12;
        }
        return hlsMediaSource$Factory2.d(kz6Var);
    }

    public void f0() {
        this.J = false;
        q94 q94Var = this.d;
        if (q94Var != null) {
            q94Var.V(false);
        }
        q94 q94Var2 = this.e;
        if (q94Var2 != null) {
            q94Var2.V(false);
        }
        if (this.L != null) {
            this.c0.removeCallbacksAndMessages(null);
            this.L.v(false, null);
        }
    }

    public void g0() {
        this.J = true;
        if (this.y && (!this.I || !this.H)) {
            q94 q94Var = this.d;
            if (q94Var != null) {
                q94Var.V(false);
            }
            q94 q94Var2 = this.e;
            if (q94Var2 != null) {
                q94Var2.V(false);
                return;
            }
            return;
        }
        q94 q94Var3 = this.d;
        if (q94Var3 != null) {
            q94Var3.V(true);
        }
        q94 q94Var4 = this.e;
        if (q94Var4 != null) {
            q94Var4.V(true);
        }
    }

    public final void h0(long j, Uri uri, String str) {
        String str2 = null;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.h0 = 0L;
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

    public final void j0(ArrayList arrayList, qpc qpcVar) {
        int i;
        ArrayList arrayList2;
        this.O = arrayList;
        this.P = qpcVar;
        this.Q = null;
        this.h0 = 0L;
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
        if (qpcVar != null && (arrayList2 = this.O) != null) {
            i = arrayList2.indexOf(qpcVar);
        } else {
            i = -1;
        }
        this.f0 = i;
        v0(true, qpcVar);
        if (this.e0) {
            this.f0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        xo6 xo6Var = null;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.h0 = 0L;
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
        xo6 xo6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            xo6 xo6Var3 = new xo6(e0(0L, uri3, str3));
            if (i == 0) {
                xo6Var = xo6Var3;
            } else {
                xo6Var2 = xo6Var3;
            }
        }
        this.d.n1(xo6Var, true);
        this.d.a();
        this.e.n1(xo6Var2, true);
        this.e.a();
        n0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        n0.remove(Integer.valueOf(this.a));
        q94 q94Var = this.d;
        if (q94Var != null) {
            q94Var.g1();
            this.d = null;
        }
        q94 q94Var2 = this.e;
        if (q94Var2 != null) {
            q94Var2.g1();
            this.e = null;
        }
        if (this.Y) {
            rv7.e().n(this, rv7.M4);
        }
    }

    @Override
    public final void m(icc iccVar) {
        oi8 oi8Var = this.k0;
        if (oi8Var != null) {
            bm.f3(oi8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
        this.j0 = -9223372036854775807L;
        this.i0 = -9223372036854775807L;
        rpc rpcVar = this.K;
        if (rpcVar != null) {
            rpcVar.onRenderedFirstFrame(okVar);
        }
    }

    @Override
    public final void onSeekStarted(ok okVar) {
        rpc rpcVar = this.K;
        if (rpcVar != null) {
            rpcVar.onSeekStarted(okVar);
        }
    }

    public final void p0(long j, boolean z) {
        y7a y7aVar;
        q94 q94Var = this.d;
        if (q94Var != null) {
            if (z) {
                y7aVar = y7a.d;
            } else {
                y7aVar = y7a.c;
            }
            q94Var.p1(y7aVar);
            this.d.k1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        y7a y7aVar;
        if (this.d != null) {
            if (runnable != null) {
                this.l0.add(runnable);
            }
            q94 q94Var = this.d;
            if (z) {
                y7aVar = y7a.d;
            } else {
                y7aVar = y7a.c;
            }
            q94Var.p1(y7aVar);
            this.d.k1(j);
        }
    }

    public final void r0(boolean z) {
        int i;
        if (this.X != z) {
            this.X = z;
            q94 q94Var = this.d;
            if (q94Var != null) {
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                q94Var.n0(i);
            }
        }
    }

    public final void s0(boolean z) {
        float f;
        q94 q94Var = this.d;
        float f2 = 1.0f;
        if (q94Var != null) {
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            q94Var.R(f);
        }
        q94 q94Var2 = this.e;
        if (q94Var2 != null) {
            if (z) {
                f2 = 0.0f;
            }
            q94Var2.R(f2);
        }
    }

    public void t0(boolean z) {
        this.J = z;
        if (z && this.y && (!this.I || !this.H)) {
            q94 q94Var = this.d;
            if (q94Var != null) {
                q94Var.V(false);
            }
            q94 q94Var2 = this.e;
            if (q94Var2 != null) {
                q94Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        q94 q94Var3 = this.d;
        if (q94Var3 != null) {
            q94Var3.V(z);
        }
        q94 q94Var4 = this.e;
        if (q94Var4 != null) {
            q94Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            q94 q94Var = this.d;
            if (q94Var != null) {
                float f2 = 1.0f;
                if (f > 1.0f) {
                    f2 = 0.98f;
                }
                q94Var.b(new io8(f, f2));
            }
        } catch (Exception unused) {
        }
    }

    public final void v0(boolean r21, defpackage.qpc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tpc.v0(boolean, qpc):void");
    }

    @Override
    public final void w(ok okVar, oz6 oz6Var) {
        hs4 hs4Var;
        int i = oz6Var.b;
        if ((i == 0 || i == 2) && (hs4Var = oz6Var.c) != null) {
            long j = hs4Var.p;
            if (j != 0 && j != this.h0) {
                this.h0 = j;
                oi8 oi8Var = this.k0;
                if (oi8Var != null) {
                    bm.f3(oi8Var);
                }
            }
        }
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        q94 q94Var = this.d;
        if (q94Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            q94Var.i0(new y00(i5, 0, i4, 1, false, 0, true), false);
        }
        q94 q94Var2 = this.e;
        if (q94Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            q94Var2.i0(new y00(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            q94 q94Var = this.d;
            if (q94Var == null) {
                return;
            }
            q94Var.r1(surface);
        }
    }

    @Override
    public final void y(ok okVar, int i) {
        if (i == 1) {
            rpc rpcVar = this.K;
            if (rpcVar != null) {
                rpcVar.onSeekFinished(okVar);
            }
            ArrayList arrayList = this.l0;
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
            q94 q94Var = this.d;
            if (q94Var == null) {
                return;
            }
            q94Var.y1();
            if (surfaceView == null) {
                holder = null;
            } else {
                holder = surfaceView.getHolder();
            }
            q94Var.Q(holder);
        }
    }

    @Override
    public final void z(lcc lccVar) {
        oi8 oi8Var = this.k0;
        if (oi8Var != null) {
            bm.f3(oi8Var);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            q94 q94Var = this.d;
            if (q94Var == null) {
                return;
            }
            q94Var.s1(textureView);
        }
    }

    @Override
    public void onRenderedFirstFrame() {
        this.K.onRenderedFirstFrame();
    }

    @Override
    public final void B(sz6 sz6Var) {
    }

    @Override
    public final void C(sz6 sz6Var) {
    }

    @Override
    public final void E(c94 c94Var) {
    }

    @Override
    public final void G(ii9 ii9Var) {
    }

    @Override
    public final void J(io8 io8Var) {
    }

    @Override
    public final void K(to8 to8Var) {
    }

    @Override
    public final void L(km7 km7Var) {
    }

    @Override
    public final void P(boolean z) {
    }

    @Override
    public final void a(oz6 oz6Var) {
    }

    @Override
    public final void c(int i) {
    }

    @Override
    public final void d(uo8 uo8Var) {
    }

    @Override
    public final void e(int i) {
    }

    @Override
    public final void f(boolean z) {
    }

    @Override
    public final void g(int i) {
    }

    @Override
    public final void h(int i) {
    }

    @Override
    public final void i(kc3 kc3Var) {
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void l(y00 y00Var) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void q(float f) {
    }

    @Override
    public final void s(qqc qqcVar) {
    }

    @Override
    public final void t(int i) {
    }

    @Override
    public final void u(c94 c94Var) {
    }

    @Override
    public final void v(boolean z) {
    }

    @Override
    public final void x(i73 i73Var) {
    }

    @Override
    public final void D(h2c h2cVar, int i) {
    }

    @Override
    public final void M(int i, int i2) {
    }

    @Override
    public final void k(q94 q94Var, u37 u37Var) {
    }

    @Override
    public final void p(int i, boolean z) {
    }

    @Override
    public final void r(int i, kz6 kz6Var) {
    }

    @Override
    public final void A(int i, wo8 wo8Var, wo8 wo8Var2) {
    }

    @Override
    public final void n(ok okVar, int i, long j) {
    }

    public tpc() {
        this(true, false);
    }
}
