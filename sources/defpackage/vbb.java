package defpackage;

import android.content.Intent;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.Stories.recorder.StoryUploadingService;
public final class vbb implements zr7 {
    public long E;
    public s87 F;
    public okc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public s87 L;
    public TL_bots.botPreviewMedia M;
    public final wbb N;
    public final boolean b;
    public final vdb c;
    public boolean d;
    public String e;
    public final String f;
    public float h;
    public float n;
    public float r;
    public boolean s;
    public boolean w;
    public int x;
    public long y = -1;
    public final long a = Utilities.b.nextLong();

    public vbb(wbb wbbVar, vdb vdbVar) {
        this.N = wbbVar;
        this.c = vdbVar;
        this.b = vdbVar.g;
        File file = vdbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = vdbVar.w;
        this.I = z;
        this.J = z;
        long j = vdbVar.J0;
        if (j != 0) {
            this.K = j;
        } else if (vdbVar.g) {
            this.K = vdbVar.e;
        } else {
            TLRPC.InputPeer inputPeer = vdbVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.K = uh3.m(inputPeer);
            } else {
                this.K = xgc.h(wbbVar.a).n;
            }
        }
    }

    public final void a() {
        wbb wbbVar = this.N;
        int i = wbbVar.a;
        boolean z = this.J;
        vdb vdbVar = this.c;
        if (z) {
            wbbVar.w.b(vdbVar);
            ((ArrayList) wbbVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (vdbVar.D()) {
            MediaController.y().d(this.F);
        }
        pe4.H(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        hs0 hs0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        hs0 hs0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        wbb wbbVar = this.N;
        int i = wbbVar.a;
        ds7.f(i).n(this, ds7.U1);
        ds7.f(i).n(this, ds7.V1);
        ds7.f(i).n(this, ds7.W1);
        ds7.f(i).n(this, ds7.c2);
        ds7.f(i).n(this, ds7.a2);
        ds7.f(i).n(this, ds7.b2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) wbbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) wbbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                wbbVar.d = 0;
            } else {
                wbbVar.d++;
            }
        }
        boolean z2 = this.b;
        vdb vdbVar = this.c;
        if (z2 && (hashMap = (HashMap) wbbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(vdbVar.f));
        }
        if (this.M != null) {
            pbb z3 = wbbVar.z(4, -1, this.K, false);
            if (vdbVar != null && vdbVar.g) {
                if (z3 instanceof jbb) {
                    ((jbb) z3).G(vdbVar.L0, this.M);
                }
                String str = vdbVar.K0;
                TLRPC.InputMedia inputMedia = vdbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = hs0.G;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    jbb jbbVar = (jbb) longSparseArray4.get(j);
                    int i2 = jbbVar.c;
                    ArrayList arrayList3 = jbbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(jbbVar.E, str)) {
                            jbbVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            mbb mbbVar = jbbVar.q;
                            ol.r(mbbVar);
                            ol.d3(mbbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = hs0.F;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (hs0Var2 = (hs0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = hs0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        jbb jbbVar2 = (jbb) arrayList4.get(i3);
                        if (jbbVar2.c == i && TextUtils.equals(jbbVar2.E, str)) {
                            jbbVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof jbb) {
                    ((jbb) z3).I(this.M);
                }
                String str2 = vdbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = hs0.G;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    jbb jbbVar3 = (jbb) longSparseArray2.get(j);
                    int i4 = jbbVar3.c;
                    ArrayList arrayList5 = jbbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(jbbVar3.E, str2)) {
                            jbbVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            mbb mbbVar2 = jbbVar3.q;
                            ol.r(mbbVar2);
                            ol.d3(mbbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = hs0.F;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (hs0Var = (hs0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = hs0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        jbb jbbVar4 = (jbb) arrayList6.get(i5);
                        if (jbbVar4.c == i && TextUtils.equals(jbbVar4.E, str2)) {
                            jbbVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        ds7.f(i).k(ds7.y5, new Object[0]);
        if (vdbVar != null && !vdbVar.h && !this.d) {
            vdbVar.i(false);
            this.d = true;
        }
        ds7.e().k(ds7.E5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vbb.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        vdb vdbVar = this.c;
        if (vdbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = yg7.s5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((vdbVar.g || (vdbVar.n && vdbVar.t != null)) && !vdbVar.j && vdbVar.o0 == null) {
            c(null);
            return;
        }
        pfb pfbVar = this.c.E0;
        if (pfbVar != null && pfbVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        ds7.f(this.N.a).a(this, ds7.U1);
        ds7.f(this.N.a).a(this, ds7.V1);
        ds7.f(this.N.a).a(this, ds7.W1);
        ds7.f(this.N.a).a(this, ds7.c2);
        ds7.f(this.N.a).a(this, ds7.a2);
        ds7.f(this.N.a).a(this, ds7.b2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = vdb.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new s87(this.N.a, tL_message, null, false, false);
            this.c.s(new ubb(this, (byte) 1));
        } else {
            File w = vdb.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.c(new o2b(this, w, (byte) 16));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            ue4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wbb wbbVar = this.N;
        int i3 = wbbVar.a;
        if (i == ds7.a2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = ds7.b2;
        int i5 = ds7.D5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                ds7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.E) >= 1000.0f) {
                    this.y = longValue;
                }
                pe4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == ds7.c2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    vdb vdbVar = this.c;
                    vdbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    vdbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    wbbVar.w.d(vdbVar);
                }
                b();
            }
        } else if (i == ds7.U1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == ds7.V1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                ds7.e().k(ds7.S4, 1, of6.M0(2131744092, null));
                b();
            }
        } else if (i == ds7.W1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            ds7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        vdb vdbVar = this.c;
        vdbVar.getClass();
        pe4 H = pe4.H(this.N.a);
        String str = this.e;
        boolean z = !vdbVar.K;
        long j = 0;
        if (this.s) {
            okc okcVar = this.G;
            if (okcVar != null) {
                j = okcVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (vdbVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        H.i0(str, false, z, j, i, true);
    }
}
