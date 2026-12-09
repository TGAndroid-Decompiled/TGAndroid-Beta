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
public class doc implements co8, vnc, pk, zu7 {
    public static int m0;
    public static final HashSet n0 = new HashSet();
    public static HashMap o0;
    public boolean E;
    public boolean F;
    public Uri G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boc K;
    public xnc L;
    public int M;
    public boolean N;
    public ArrayList O;
    public aoc P;
    public coc Q;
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
    public er3 b;
    public o49 b0;
    public boolean c;
    public final Handler c0;
    public b94 d;
    public final boolean d0;
    public b94 e;
    public boolean e0;
    public final vf3 f;
    public int f0;
    public boolean g0;
    public final ExtendedDefaultDataSourceFactory h;
    public long h0;
    public long i0;
    public long j0;
    public th8 k0;
    public final ArrayList l0;
    public TextureView n;
    public SurfaceView r;
    public Surface s;
    public boolean w;
    public boolean x;
    public boolean y;

    public doc(boolean z, boolean z2) {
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
        vf3 vf3Var = new vf3(a.b, new kjf((byte) 13));
        this.f = vf3Var;
        if (z2) {
            qf3 qf3Var = vf3Var.f;
            qf3Var.getClass();
            pf3 pf3Var = new pf3(qf3Var);
            pf3Var.I.add(1);
            vf3Var.m(new qf3(pf3Var));
        }
        this.M = 1;
        this.Y = z;
        if (z) {
            dv7.e().a(this, dv7.M4);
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
                        mf4.g(e, true);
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
            if (!xi7.e1().getBoolean("unsupport_".concat(concat), false)) {
                int codecCount = MediaCodecList.getCodecCount();
                for (int i = 0; i < codecCount; i++) {
                    MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                    if (!codecInfoAt.isEncoder() && ss6.i(codecInfoAt, concat)) {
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

    public static coc O(ArrayList arrayList) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ArrayList arrayList2 = ((aoc) obj).d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    coc cocVar = (coc) obj2;
                    if (cocVar.b()) {
                        return cocVar;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static ArrayList X(int i, TLRPC.Document document, ArrayList arrayList, int i2, boolean z) {
        aoc aocVar;
        String str;
        ArrayList arrayList2 = new ArrayList();
        if (document != null) {
            arrayList2.add(document);
        }
        if (!xi7.s1(i).n4.d3.f && arrayList != null) {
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
                    mf4.g(e, true);
                }
            }
            i3++;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            try {
                TLRPC.Document document3 = (TLRPC.Document) arrayList2.get(i4);
                if (!"application/x-mpegurl".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboard".equalsIgnoreCase(document3.mime_type) && !"application/x-tgstoryboardmap".equalsIgnoreCase(document3.mime_type)) {
                    coc d = coc.d(i, document3, (TLRPC.Document) longSparseArray.get(document3.id), i2, z);
                    if (d.i > 0 && d.j > 0) {
                        if (document3 == document) {
                            d.b = true;
                        }
                        arrayList3.add(d);
                    }
                }
            } catch (Exception e2) {
                mf4.g(e2, true);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
            coc cocVar = (coc) arrayList3.get(i5);
            String str2 = cocVar.m;
            if (str2 == null || ((!"av1".equals(str2) && !"av01".equals(cocVar.m) && !"hevc".equals(cocVar.m) && !"h265".equals(cocVar.m) && !"vp9".equals(cocVar.m)) || C0(cocVar.m))) {
                arrayList4.add(cocVar);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (arrayList4.isEmpty()) {
            arrayList5.addAll(arrayList3);
        } else {
            arrayList5.addAll(arrayList4);
        }
        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
            ((coc) arrayList5.get(i6)).e(z);
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList5.get(i7);
            i7++;
            coc cocVar2 = (coc) obj;
            if (cocVar2.b) {
                arrayList6.add(new aoc(cocVar2));
            } else {
                int size2 = arrayList6.size();
                int i8 = 0;
                while (true) {
                    if (i8 < size2) {
                        Object obj2 = arrayList6.get(i8);
                        i8++;
                        aocVar = (aoc) obj2;
                        if (!aocVar.a && aocVar.b == cocVar2.i && aocVar.c == cocVar2.j) {
                            break;
                        }
                    } else {
                        aocVar = null;
                        break;
                    }
                }
                if (aocVar != null && !bna.M0) {
                    aocVar.d.add(cocVar2);
                } else {
                    arrayList6.add(new aoc(cocVar2));
                }
            }
        }
        return arrayList6;
    }

    public static coc a0(ArrayList arrayList) {
        int i;
        int i2;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ArrayList arrayList2 = ((aoc) obj).d;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                coc cocVar = (coc) obj2;
                if (cocVar.b && cocVar.b()) {
                    return cocVar;
                }
            }
        }
        int size3 = arrayList.size();
        coc cocVar2 = null;
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            ArrayList arrayList3 = ((aoc) obj3).d;
            int size4 = arrayList3.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList3.get(i6);
                i6++;
                coc cocVar3 = (coc) obj4;
                if (!cocVar3.b && C0(cocVar3.m) && (cocVar2 == null || (i = cocVar3.i * cocVar3.j) > (i2 = cocVar2.i * cocVar2.j) || (i == i2 && cocVar3.l < cocVar2.l))) {
                    cocVar2 = cocVar3;
                }
            }
        }
        if (cocVar2 == null) {
            int size5 = arrayList.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList.get(i7);
                i7++;
                ArrayList arrayList4 = ((aoc) obj5).d;
                int size6 = arrayList4.size();
                int i8 = 0;
                while (i8 < size6) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    coc cocVar4 = (coc) obj6;
                    if (cocVar2 == null || cocVar2.i * cocVar2.j > cocVar4.i * cocVar4.j || cocVar4.l < cocVar2.l) {
                        cocVar2 = cocVar4;
                    }
                }
            }
        }
        return cocVar2;
    }

    public static coc b0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ArrayList arrayList2 = ((aoc) obj).d;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                coc cocVar = (coc) obj2;
                if (cocVar.b()) {
                    return cocVar;
                }
            }
        }
        int size3 = arrayList.size();
        coc cocVar2 = null;
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            ArrayList arrayList3 = ((aoc) obj3).d;
            int size4 = arrayList3.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                coc cocVar3 = (coc) obj4;
                if (!cocVar3.b && (cocVar2 == null || cocVar2.i * cocVar2.j > cocVar3.i * cocVar3.j || cocVar3.l < cocVar2.l)) {
                    if (cocVar3.i <= 900 && cocVar3.j <= 900) {
                        cocVar2 = cocVar3;
                    }
                }
            }
        }
        if (cocVar2 == null) {
            int size5 = arrayList.size();
            int i5 = 0;
            while (i5 < size5) {
                Object obj5 = arrayList.get(i5);
                i5++;
                ArrayList arrayList4 = ((aoc) obj5).d;
                int size6 = arrayList4.size();
                int i6 = 0;
                while (i6 < size6) {
                    Object obj6 = arrayList4.get(i6);
                    i6++;
                    coc cocVar4 = (coc) obj6;
                    if (cocVar2 == null || cocVar2.i * cocVar2.j > cocVar4.i * cocVar4.j || cocVar4.l < cocVar2.l) {
                        cocVar2 = cocVar4;
                    }
                }
            }
        }
        return cocVar2;
    }

    public static void m0(pa7 pa7Var, boolean z) {
        if (pa7Var == null) {
            return;
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("media_saved_pos", 0);
        sharedPreferences.edit().putBoolean(pa7.B0(pa7Var.k) + "_" + pa7Var.f1() + "loop", z).apply();
    }

    public static void n0(aoc aocVar, pa7 pa7Var) {
        String str;
        if (pa7Var == null) {
            return;
        }
        long B0 = pa7.B0(pa7Var.k);
        int f1 = pa7Var.f1();
        SharedPreferences.Editor edit = a.b.getSharedPreferences("media_saved_pos", 0).edit();
        if (aocVar == null) {
            edit.remove(B0 + "_" + f1 + "q2");
        } else {
            String str2 = B0 + "_" + f1 + "q2";
            StringBuilder sb = new StringBuilder();
            sb.append(aocVar.b);
            sb.append("x");
            sb.append(aocVar.c);
            if (aocVar.a) {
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
        b94 b94Var = this.d;
        if (b94Var != null) {
            b94Var.R(f);
        }
        b94 b94Var2 = this.e;
        if (b94Var2 != null) {
            b94Var2.R(f);
        }
    }

    public final void B0(er3 er3Var) {
        this.b = er3Var;
        b94 b94Var = this.d;
        if (er3Var != null) {
            b94Var.s0 = new og2(er3Var, (byte) 7);
        } else {
            b94Var.s0 = null;
        }
    }

    @Override
    public final void F(n84 n84Var) {
        bm.f3(new rjc(this, n84Var, (byte) 10));
    }

    @Override
    public final void H(int r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.doc.H(int, boolean):void");
    }

    public final void I() {
        int i;
        int i2;
        ye3 ye3Var;
        int i3;
        HashMap hashMap = new HashMap();
        hashMap.put(jo8.c.a, 144179200);
        kg0 kg0Var = new kg0();
        if (this.c) {
            i2 = 1000;
            i = 1000;
        } else {
            i = 2000;
            i2 = 100;
        }
        oe3.a(i2, 0, "bufferForPlaybackMs", "0");
        oe3.a(i, 0, "bufferForPlaybackAfterRebufferMs", "0");
        oe3.a(50000, i2, "minBufferMs", "bufferForPlaybackMs");
        oe3.a(50000, i, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        oe3.a(50000, 50000, "maxBufferMs", "minBufferMs");
        oe3.a(0, 0, "backBufferDurationMs", "0");
        oe3 oe3Var = new oe3(kg0Var, 50000, 50000, 50000, 50000, i2, i2, i, i, false, hashMap);
        if (this.d == null) {
            if (this.L != null) {
                ye3Var = new ync(this, a.b);
            } else {
                ye3Var = new ye3(a.b);
            }
            ye3Var.c = true;
            o84 o84Var = new o84(a.b);
            p5f.p(!o84Var.A);
            o84Var.c = new re3(ye3Var, (byte) 3);
            vf3 vf3Var = this.f;
            p5f.p(!o84Var.A);
            vf3Var.getClass();
            o84Var.e = new re3(vf3Var, (byte) 2);
            o84Var.b(oe3Var);
            p5f.p(!o84Var.A);
            o84Var.C = false;
            b94 a = o84Var.a();
            this.d = a;
            a.i0(new y00(3, 0, 1, 1, false, 0, true), false);
            nc3 nc3Var = this.d.s;
            nc3Var.getClass();
            nc3Var.f.a(this);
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
                        b94 b94Var = this.d;
                        b94Var.y1();
                        b94Var.Q(surfaceView.getHolder());
                    }
                }
            }
            this.d.V(this.x);
            b94 b94Var2 = this.d;
            if (this.X) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            b94Var2.n0(i3);
        }
        if (this.y && this.e == null) {
            o84 o84Var2 = new o84(a.b);
            vf3 vf3Var2 = this.f;
            p5f.p(!o84Var2.A);
            vf3Var2.getClass();
            o84Var2.e = new re3(vf3Var2, (byte) 2);
            o84Var2.b(oe3Var);
            p5f.p(!o84Var2.A);
            o84Var2.C = false;
            b94 a2 = o84Var2.a();
            this.e = a2;
            a2.i0(new y00(2, 0, 1, 1, false, 0, true), false);
            this.e.m.a(new j40(this, (byte) 4));
            this.e.V(this.x);
        }
    }

    public final long N() {
        b94 b94Var = this.d;
        if (b94Var != null) {
            if (this.w) {
                return b94Var.b0();
            }
            return b94Var.getDuration();
        }
        return 0L;
    }

    public final oj2 Q(String str, String str2, String str3) {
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
            mj2 mj2Var = new mj2(str5, this.S, concat);
            mj2Var.e = str2;
            mj2Var.f = str3;
            return new oj2(new nj2(mj2Var));
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.O;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ArrayList arrayList3 = ((aoc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                coc cocVar = (coc) obj2;
                StringBuilder sb = new StringBuilder("/mtproto_");
                int i3 = size;
                sb.append(cocVar.c);
                String sb2 = sb.toString();
                TLRPC.Document document = cocVar.g;
                if (document != null) {
                    str4 = document.mime_type;
                } else {
                    str4 = null;
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = "video/mp4";
                }
                mj2 mj2Var2 = new mj2(str4, cocVar.d, sb2);
                mj2Var2.e = str2;
                mj2Var2.f = str3;
                int i4 = cocVar.i;
                int i5 = cocVar.j;
                mj2Var2.a = i4;
                mj2Var2.b = i5;
                arrayList.add(new nj2(mj2Var2));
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
        coc cocVar;
        TLRPC.Document document;
        b94 b94Var = this.d;
        if (b94Var != null) {
            if (!this.g0 && (cocVar = this.Q) != null && (document = cocVar.g) != null) {
                return document;
            }
            b94Var.y1();
            ur4 ur4Var = b94Var.S;
            if (ur4Var == null) {
                j = 0;
            } else {
                j = ur4Var.p;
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
                    ArrayList arrayList2 = ((aoc) obj).d;
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = arrayList2.get(i2);
                        i2++;
                        coc cocVar2 = (coc) obj2;
                        if (cocVar2.c == j) {
                            return cocVar2.g;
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
        b94 b94Var = this.d;
        if (b94Var != null) {
            return b94Var.k();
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
                                if (((coc) obj).c == document.id) {
                                    return i2;
                                }
                            }
                        }
                    }
                    b94 b94Var = this.d;
                    b94Var.y1();
                    ur4 ur4Var = b94Var.S;
                    if (ur4Var != null) {
                        for (int i4 = 0; i4 < Y(); i4++) {
                            aoc Z = Z(i4);
                            if (!Z.a && ur4Var.A == Z.b && ur4Var.B == Z.c && ur4Var.k == ((int) Math.floor(((coc) Z.d.get(0)).l * 8.0d))) {
                                return i4;
                            }
                        }
                    }
                }
                return -1;
            } catch (Exception e) {
                mf4.g(e, true);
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
        b94 b94Var = this.d;
        if (b94Var != null) {
            return b94Var.getDuration();
        }
        return 0L;
    }

    public final ogb V(ogb ogbVar) {
        ogb ogbVar2 = ogbVar;
        if (ogbVar == null) {
            ogbVar2 = new Object();
        }
        try {
            b94 b94Var = this.d;
            b94Var.y1();
            MediaFormat mediaFormat = ((ms6) b94Var.g[0]).e0;
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("hdr-static-info");
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.get() == 0) {
                byteBuffer.getShort(17);
                byteBuffer.getShort(19);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (mediaFormat.containsKey("color-transfer")) {
                    ogbVar2.b = mediaFormat.getInteger("color-transfer");
                }
                if (mediaFormat.containsKey("color-standard")) {
                    ogbVar2.a = mediaFormat.getInteger("color-standard");
                }
                if (mediaFormat.containsKey("color-range")) {
                    mediaFormat.getInteger("color-range");
                }
            }
        } catch (Exception unused) {
        }
        return ogbVar2;
    }

    public final aoc W(Boolean bool) {
        aoc aocVar = null;
        for (int i = 0; i < Y(); i++) {
            aoc Z = Z(i);
            if (Z.a == bool.booleanValue() && (aocVar == null || aocVar.b * aocVar.c < Z.b * Z.c)) {
                aocVar = Z;
            }
        }
        return aocVar;
    }

    public final int Y() {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final aoc Z(int i) {
        ArrayList arrayList = this.O;
        if (arrayList == null) {
            return W(Boolean.FALSE);
        }
        if (i >= 0 && i < arrayList.size()) {
            return (aoc) this.O.get(i);
        }
        return W(Boolean.FALSE);
    }

    @Override
    public final void b(zoc zocVar) {
        if (!Objects.equals(zocVar, zoc.d)) {
            this.K.onVideoSizeChanged(zocVar.a, zocVar.b, 0, zocVar.c);
        }
    }

    public final boolean c0() {
        if (!this.y || !this.J) {
            b94 b94Var = this.d;
            if (b94Var != null && b94Var.s()) {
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
            ArrayList arrayList3 = ((aoc) obj).d;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                coc cocVar = (coc) obj2;
                long j = cocVar.c;
                Uri uri = cocVar.d;
                ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
                extendedDefaultDataSourceFactory.putDocumentUri(j, uri);
                extendedDefaultDataSourceFactory.putDocumentUri(cocVar.e, cocVar.f);
                if (cocVar.f != null) {
                    this.R.add(cocVar);
                    StringBuilder sb2 = new StringBuilder("#EXT-X-STREAM-INF:BANDWIDTH=");
                    sb2.append((int) Math.floor(cocVar.l * 8.0d));
                    sb2.append(",RESOLUTION=");
                    sb2.append(cocVar.i);
                    sb2.append("x");
                    sb2.append(cocVar.j);
                    String str2 = cocVar.m;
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
                        js8.z(",MIME=\"", str, "\"", sb2);
                    }
                    if (cocVar.b() && cocVar.c()) {
                        sb2.append(",CACHED=\"true\"");
                    }
                    sb2.append(",DOCID=\"");
                    sb2.append(cocVar.c);
                    sb2.append("\",ACCOUNT=\"");
                    sb2.append(cocVar.a);
                    sb2.append("\"\n");
                    if (cocVar.c()) {
                        sb2.append(cocVar.f);
                        sb2.append("\n\n");
                    } else {
                        sb2.append("mtproto:");
                        sb2.append(cocVar.e);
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
        if (i == dv7.M4 && ((doc) objArr[0]) != this && c0() && !this.E) {
            f0();
        }
    }

    public final ai0 e0(long j, Uri uri, String str) {
        boolean z;
        ry6 ry6Var;
        ty6 ty6Var;
        au3 au3Var;
        au3 au3Var2;
        qy6 qy6Var;
        final ExtendedDefaultDataSourceFactory extendedDefaultDataSourceFactory = this.h;
        my6 my6Var = new my6();
        py6 py6Var = new py6();
        List list = Collections.EMPTY_LIST;
        au5 au5Var = cu5.b;
        mh9 mh9Var = mh9.e;
        ry6 ry6Var2 = new ry6();
        uy6 uy6Var = uy6.d;
        if (py6Var.b != null && py6Var.a == null) {
            z = false;
        } else {
            z = true;
        }
        p5f.p(z);
        if (uri != null) {
            if (py6Var.a != null) {
                qy6Var = new qy6(py6Var);
            } else {
                qy6Var = null;
            }
            ry6Var = ry6Var2;
            ty6Var = new ty6(uri, null, qy6Var, null, list, null, mh9Var, -9223372036854775807L);
        } else {
            ry6Var = ry6Var2;
            ty6Var = null;
        }
        yy6 yy6Var = new yy6("", new ny6(my6Var), ty6Var, new sy6(ry6Var), gz6.M, uy6Var);
        if (j != 0) {
            q12 q12Var = new q12(this, j, (byte) 15);
            p68 p68Var = new p68(new nd3(), (byte) 22);
            Object obj = new Object();
            egf egfVar = new egf((byte) 17);
            yy6Var.b.getClass();
            yy6Var.b.getClass();
            qy6 qy6Var2 = yy6Var.b.c;
            if (qy6Var2 == null) {
                au3Var2 = au3.u;
            } else {
                synchronized (obj) {
                    if (!qy6Var2.equals(null)) {
                        au3Var = j37.A(qy6Var2);
                    } else {
                        au3Var = null;
                    }
                    au3Var.getClass();
                }
                au3Var2 = au3Var;
            }
            return new p49(yy6Var, q12Var, p68Var, au3Var2, egfVar, 1048576, null);
        }
        str.getClass();
        if (!str.equals("hls")) {
            if (!str.equals("dash")) {
                o49 o49Var = this.b0;
                if (o49Var == null) {
                    o49Var = new o49(extendedDefaultDataSourceFactory, new nd3());
                    this.b0 = o49Var;
                }
                return o49Var.d(yy6Var);
            }
            DashMediaSource$Factory dashMediaSource$Factory = this.Z;
            DashMediaSource$Factory dashMediaSource$Factory2 = dashMediaSource$Factory;
            if (dashMediaSource$Factory == null) {
                ?? r1 = new m57(extendedDefaultDataSourceFactory) {
                    public final jj2 a;
                    public final o93 b;
                    public final j37 c;
                    public final um7 d;
                    public final egf e;
                    public final short f;
                    public final int g;

                    {
                        jj2 jj2Var = new jj2(extendedDefaultDataSourceFactory);
                        this.a = jj2Var;
                        this.b = extendedDefaultDataSourceFactory;
                        this.c = new j37();
                        this.e = new egf((byte) 17);
                        this.f = (short) 30000;
                        this.g = 5000000;
                        this.d = new um7((byte) 17);
                        ((w41) jj2Var.c).b = true;
                    }

                    @Override
                    public final m57 a() {
                        ((w41) this.a.c).b = true;
                        return this;
                    }

                    @Override
                    public final m57 b() {
                        Object obj2 = this.a.c;
                        return this;
                    }

                    @Override
                    public final m57 c(zrf zrfVar) {
                        ((w41) this.a.c).c = zrfVar;
                        return this;
                    }

                    @Override
                    public final ai0 d(yy6 yy6Var2) {
                        d68 d68Var;
                        yy6Var2.b.getClass();
                        d68 k83Var = new k83();
                        List list2 = yy6Var2.b.e;
                        if (!list2.isEmpty()) {
                            d68Var = new i37(k83Var, list2, false, (byte) 26);
                        } else {
                            d68Var = k83Var;
                        }
                        return new r83(yy6Var2, this.b, d68Var, this.a, this.d, this.c.J(yy6Var2), this.e, this.f, this.g);
                    }
                };
                this.Z = r1;
                dashMediaSource$Factory2 = r1;
            }
            return dashMediaSource$Factory2.d(yy6Var);
        }
        HlsMediaSource$Factory hlsMediaSource$Factory = this.a0;
        HlsMediaSource$Factory hlsMediaSource$Factory2 = hlsMediaSource$Factory;
        if (hlsMediaSource$Factory == null) {
            ?? r12 = new m57(extendedDefaultDataSourceFactory) {
                public final xu9 a;
                public sd3 b;
                public zrf c;
                public final j37 i = new j37();
                public final edf f = new edf((byte) 17);
                public final mc3 g = wd3.N;
                public final egf j = new egf((byte) 17);
                public final um7 h = new um7((byte) 17);
                public final boolean l = true;
                public final long m = -9223372036854775807L;
                public final boolean k = true;
                public byte e = 3;
                public boolean d = true;

                {
                    this.a = new xu9(extendedDefaultDataSourceFactory, (byte) 23);
                }

                @Override
                public final m57 a() {
                    this.d = true;
                    return this;
                }

                @Override
                public final m57 b() {
                    this.e = (byte) 3;
                    return this;
                }

                @Override
                public final m57 c(zrf zrfVar) {
                    this.c = zrfVar;
                    return this;
                }

                @Override
                public final tm5 d(yy6 yy6Var2) {
                    yy6Var2.b.getClass();
                    sd3 sd3Var = this.b;
                    sd3 sd3Var2 = sd3Var;
                    if (sd3Var == null) {
                        ?? obj2 = new Object();
                        obj2.c = new zrf((byte) 17);
                        obj2.b = (byte) 3;
                        this.b = obj2;
                        sd3Var2 = obj2;
                    }
                    sd3 sd3Var3 = sd3Var2;
                    zrf zrfVar = this.c;
                    if (zrfVar != null) {
                        sd3Var3.c = zrfVar;
                    }
                    sd3Var3.a = this.d;
                    sd3Var3.b = this.e;
                    List list2 = yy6Var2.b.e;
                    boolean isEmpty = list2.isEmpty();
                    an5 an5Var = this.f;
                    if (!isEmpty) {
                        an5Var = new jj2(an5Var, list2, (byte) 28);
                    }
                    au3 J = this.i.J(yy6Var2);
                    this.g.getClass();
                    xu9 xu9Var = this.a;
                    egf egfVar2 = this.j;
                    return new tm5(yy6Var2, xu9Var, sd3Var3, this.h, J, egfVar2, new wd3(xu9Var, egfVar2, an5Var), this.m, this.k, this.l ? 1 : 0);
                }
            };
            this.a0 = r12;
            hlsMediaSource$Factory2 = r12;
        }
        return hlsMediaSource$Factory2.d(yy6Var);
    }

    public void f0() {
        this.J = false;
        b94 b94Var = this.d;
        if (b94Var != null) {
            b94Var.V(false);
        }
        b94 b94Var2 = this.e;
        if (b94Var2 != null) {
            b94Var2.V(false);
        }
        if (this.L != null) {
            this.c0.removeCallbacksAndMessages(null);
            this.L.r(false, null);
        }
    }

    public void g0() {
        this.J = true;
        if (this.y && (!this.I || !this.H)) {
            b94 b94Var = this.d;
            if (b94Var != null) {
                b94Var.V(false);
            }
            b94 b94Var2 = this.e;
            if (b94Var2 != null) {
                b94Var2.V(false);
                return;
            }
            return;
        }
        b94 b94Var3 = this.d;
        if (b94Var3 != null) {
            b94Var3.V(true);
        }
        b94 b94Var4 = this.e;
        if (b94Var4 != null) {
            b94Var4.V(true);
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

    public final void j0(ArrayList arrayList, aoc aocVar) {
        int i;
        ArrayList arrayList2;
        this.O = arrayList;
        this.P = aocVar;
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
        if (aocVar != null && (arrayList2 = this.O) != null) {
            i = arrayList2.indexOf(aocVar);
        } else {
            i = -1;
        }
        this.f0 = i;
        v0(true, aocVar);
        if (this.e0) {
            this.f0 = -1;
        }
    }

    public final void k0(Uri uri, String str, Uri uri2, String str2) {
        Uri uri3;
        String str3;
        ao6 ao6Var = null;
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
        ao6 ao6Var2 = null;
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                uri3 = uri;
                str3 = str;
            } else {
                uri3 = uri2;
                str3 = str2;
            }
            ao6 ao6Var3 = new ao6(e0(0L, uri3, str3));
            if (i == 0) {
                ao6Var = ao6Var3;
            } else {
                ao6Var2 = ao6Var3;
            }
        }
        this.d.n1(ao6Var, true);
        this.d.a();
        this.e.n1(ao6Var2, true);
        this.e.a();
        n0.add(Integer.valueOf(this.a));
    }

    public final void l0() {
        n0.remove(Integer.valueOf(this.a));
        b94 b94Var = this.d;
        if (b94Var != null) {
            b94Var.g1();
            this.d = null;
        }
        b94 b94Var2 = this.e;
        if (b94Var2 != null) {
            b94Var2.g1();
            this.e = null;
        }
        if (this.Y) {
            dv7.e().n(this, dv7.M4);
        }
    }

    @Override
    public final void m(oac oacVar) {
        th8 th8Var = this.k0;
        if (th8Var != null) {
            bm.f3(th8Var);
        }
    }

    public void o0(long j) {
        p0(j, false);
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
        this.j0 = -9223372036854775807L;
        this.i0 = -9223372036854775807L;
        boc bocVar = this.K;
        if (bocVar != null) {
            bocVar.onRenderedFirstFrame(okVar);
        }
    }

    @Override
    public final void onSeekStarted(ok okVar) {
        boc bocVar = this.K;
        if (bocVar != null) {
            bocVar.onSeekStarted(okVar);
        }
    }

    public final void p0(long j, boolean z) {
        x6a x6aVar;
        b94 b94Var = this.d;
        if (b94Var != null) {
            if (z) {
                x6aVar = x6a.d;
            } else {
                x6aVar = x6a.c;
            }
            b94Var.p1(x6aVar);
            this.d.k1(j);
        }
    }

    public final void q0(long j, boolean z, Runnable runnable) {
        x6a x6aVar;
        if (this.d != null) {
            if (runnable != null) {
                this.l0.add(runnable);
            }
            b94 b94Var = this.d;
            if (z) {
                x6aVar = x6a.d;
            } else {
                x6aVar = x6a.c;
            }
            b94Var.p1(x6aVar);
            this.d.k1(j);
        }
    }

    public final void r0(boolean z) {
        int i;
        if (this.X != z) {
            this.X = z;
            b94 b94Var = this.d;
            if (b94Var != null) {
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                b94Var.n0(i);
            }
        }
    }

    public final void s0(boolean z) {
        float f;
        b94 b94Var = this.d;
        float f2 = 1.0f;
        if (b94Var != null) {
            if (z) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            b94Var.R(f);
        }
        b94 b94Var2 = this.e;
        if (b94Var2 != null) {
            if (z) {
                f2 = 0.0f;
            }
            b94Var2.R(f2);
        }
    }

    public void t0(boolean z) {
        this.J = z;
        if (z && this.y && (!this.I || !this.H)) {
            b94 b94Var = this.d;
            if (b94Var != null) {
                b94Var.V(false);
            }
            b94 b94Var2 = this.e;
            if (b94Var2 != null) {
                b94Var2.V(false);
                return;
            }
            return;
        }
        this.x = z;
        b94 b94Var3 = this.d;
        if (b94Var3 != null) {
            b94Var3.V(z);
        }
        b94 b94Var4 = this.e;
        if (b94Var4 != null) {
            b94Var4.V(z);
        }
    }

    public void u0(float f) {
        try {
            b94 b94Var = this.d;
            if (b94Var != null) {
                float f2 = 1.0f;
                if (f > 1.0f) {
                    f2 = 0.98f;
                }
                b94Var.c(new pn8(f, f2));
            }
        } catch (Exception unused) {
        }
    }

    public final void v0(boolean r21, defpackage.aoc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.doc.v0(boolean, aoc):void");
    }

    @Override
    public final void w(ok okVar, cz6 cz6Var) {
        ur4 ur4Var;
        int i = cz6Var.b;
        if ((i == 0 || i == 2) && (ur4Var = cz6Var.c) != null) {
            long j = ur4Var.p;
            if (j != 0 && j != this.h0) {
                this.h0 = j;
                th8 th8Var = this.k0;
                if (th8Var != null) {
                    bm.f3(th8Var);
                }
            }
        }
    }

    public final void w0(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        b94 b94Var = this.d;
        if (b94Var != null) {
            if (i == 0) {
                i4 = 2;
                i5 = 1;
            } else {
                i4 = 1;
                i5 = 3;
            }
            b94Var.i0(new y00(i5, 0, i4, 1, false, 0, true), false);
        }
        b94 b94Var2 = this.e;
        if (b94Var2 != null) {
            if (i == 0) {
                i3 = 2;
                i2 = 1;
            } else {
                i2 = 2;
                i3 = 1;
            }
            b94Var2.i0(new y00(i2, 0, i3, 1, false, 0, true), true);
        }
    }

    public final void x0(Surface surface) {
        if (this.s != surface) {
            this.s = surface;
            b94 b94Var = this.d;
            if (b94Var == null) {
                return;
            }
            b94Var.r1(surface);
        }
    }

    @Override
    public final void y(ok okVar, int i) {
        if (i == 1) {
            boc bocVar = this.K;
            if (bocVar != null) {
                bocVar.onSeekFinished(okVar);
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
            b94 b94Var = this.d;
            if (b94Var == null) {
                return;
            }
            b94Var.y1();
            if (surfaceView == null) {
                holder = null;
            } else {
                holder = surfaceView.getHolder();
            }
            b94Var.Q(holder);
        }
    }

    @Override
    public final void z(rac racVar) {
        th8 th8Var = this.k0;
        if (th8Var != null) {
            bm.f3(th8Var);
        }
    }

    public final void z0(TextureView textureView) {
        if (this.n != textureView) {
            this.n = textureView;
            b94 b94Var = this.d;
            if (b94Var == null) {
                return;
            }
            b94Var.s1(textureView);
        }
    }

    @Override
    public void onRenderedFirstFrame() {
        this.K.onRenderedFirstFrame();
    }

    @Override
    public final void B(gz6 gz6Var) {
    }

    @Override
    public final void C(gz6 gz6Var) {
    }

    @Override
    public final void E(n84 n84Var) {
    }

    @Override
    public final void G(mh9 mh9Var) {
    }

    @Override
    public final void J(pn8 pn8Var) {
    }

    @Override
    public final void K(ao8 ao8Var) {
    }

    @Override
    public final void L(xl7 xl7Var) {
    }

    @Override
    public final void P(boolean z) {
    }

    @Override
    public final void a(cz6 cz6Var) {
    }

    @Override
    public final void c(int i) {
    }

    @Override
    public final void d(int i) {
    }

    @Override
    public final void e(bo8 bo8Var) {
    }

    @Override
    public final void f(boolean z) {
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
    public final void j(yb3 yb3Var) {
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
    public final void s(zoc zocVar) {
    }

    @Override
    public final void t(int i) {
    }

    @Override
    public final void u(n84 n84Var) {
    }

    @Override
    public final void v(boolean z) {
    }

    @Override
    public final void x(w63 w63Var) {
    }

    @Override
    public final void D(o0c o0cVar, int i) {
    }

    @Override
    public final void M(int i, int i2) {
    }

    @Override
    public final void k(b94 b94Var, i37 i37Var) {
    }

    @Override
    public final void p(int i, boolean z) {
    }

    @Override
    public final void r(int i, yy6 yy6Var) {
    }

    @Override
    public final void A(int i, do8 do8Var, do8 do8Var2) {
    }

    @Override
    public final void n(ok okVar, int i, long j) {
    }

    public doc() {
        this(true, false);
    }
}
