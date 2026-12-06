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
public final class udb implements ut7 {
    public long E;
    public k97 F;
    public lmc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public k97 L;
    public TL_bots.botPreviewMedia M;
    public final vdb N;
    public final boolean b;
    public final ufb c;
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

    public udb(vdb vdbVar, ufb ufbVar) {
        this.N = vdbVar;
        this.c = ufbVar;
        this.b = ufbVar.g;
        File file = ufbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = ufbVar.w;
        this.I = z;
        this.J = z;
        long j = ufbVar.J0;
        if (j != 0) {
            this.K = j;
        } else if (ufbVar.g) {
            this.K = ufbVar.e;
        } else {
            TLRPC.InputPeer inputPeer = ufbVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.K = ai3.m(inputPeer);
            } else {
                this.K = uic.h(vdbVar.a).n;
            }
        }
    }

    public final void a() {
        vdb vdbVar = this.N;
        int i = vdbVar.a;
        boolean z = this.J;
        ufb ufbVar = this.c;
        if (z) {
            vdbVar.w.b(ufbVar);
            ((ArrayList) vdbVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (ufbVar.D()) {
            MediaController.z().d(this.F);
        }
        df4.H(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        ns0 ns0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        ns0 ns0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        vdb vdbVar = this.N;
        int i = vdbVar.a;
        yt7.f(i).n(this, yt7.W1);
        yt7.f(i).n(this, yt7.X1);
        yt7.f(i).n(this, yt7.Y1);
        yt7.f(i).n(this, yt7.e2);
        yt7.f(i).n(this, yt7.c2);
        yt7.f(i).n(this, yt7.d2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) vdbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) vdbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                vdbVar.d = 0;
            } else {
                vdbVar.d++;
            }
        }
        boolean z2 = this.b;
        ufb ufbVar = this.c;
        if (z2 && (hashMap = (HashMap) vdbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(ufbVar.f));
        }
        if (this.M != null) {
            odb z3 = vdbVar.z(4, -1, this.K, false);
            if (ufbVar != null && ufbVar.g) {
                if (z3 instanceof idb) {
                    ((idb) z3).G(ufbVar.L0, this.M);
                }
                String str = ufbVar.K0;
                TLRPC.InputMedia inputMedia = ufbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = ns0.G;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    idb idbVar = (idb) longSparseArray4.get(j);
                    int i2 = idbVar.c;
                    ArrayList arrayList3 = idbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(idbVar.E, str)) {
                            idbVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            ldb ldbVar = idbVar.q;
                            ul.r(ldbVar);
                            ul.e3(ldbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = ns0.F;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (ns0Var2 = (ns0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = ns0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        idb idbVar2 = (idb) arrayList4.get(i3);
                        if (idbVar2.c == i && TextUtils.equals(idbVar2.E, str)) {
                            idbVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof idb) {
                    ((idb) z3).I(this.M);
                }
                String str2 = ufbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = ns0.G;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    idb idbVar3 = (idb) longSparseArray2.get(j);
                    int i4 = idbVar3.c;
                    ArrayList arrayList5 = idbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(idbVar3.E, str2)) {
                            idbVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            ldb ldbVar2 = idbVar3.q;
                            ul.r(ldbVar2);
                            ul.e3(ldbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = ns0.F;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (ns0Var = (ns0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = ns0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        idb idbVar4 = (idb) arrayList6.get(i5);
                        if (idbVar4.c == i && TextUtils.equals(idbVar4.E, str2)) {
                            idbVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        yt7.f(i).k(yt7.A5, new Object[0]);
        if (ufbVar != null && !ufbVar.h && !this.d) {
            ufbVar.i(false);
            this.d = true;
        }
        yt7.e().k(yt7.G5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.udb.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        ufb ufbVar = this.c;
        if (ufbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = qh7.w5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((ufbVar.g || (ufbVar.n && ufbVar.t != null)) && !ufbVar.j && ufbVar.o0 == null) {
            c(null);
            return;
        }
        mhb mhbVar = this.c.E0;
        if (mhbVar != null && mhbVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        yt7.f(this.N.a).a(this, yt7.W1);
        yt7.f(this.N.a).a(this, yt7.X1);
        yt7.f(this.N.a).a(this, yt7.Y1);
        yt7.f(this.N.a).a(this, yt7.e2);
        yt7.f(this.N.a).a(this, yt7.c2);
        yt7.f(this.N.a).a(this, yt7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = ufb.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new k97(this.N.a, tL_message, null, false, false);
            this.c.s(new tdb(this, (byte) 1));
        } else {
            File w = ufb.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new yza(this, w, (byte) 27));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            if4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vdb vdbVar = this.N;
        int i3 = vdbVar.a;
        if (i == yt7.c2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = yt7.d2;
        int i5 = yt7.F5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                yt7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.E) >= 1000.0f) {
                    this.y = longValue;
                }
                df4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == yt7.e2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    ufb ufbVar = this.c;
                    ufbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    ufbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    vdbVar.w.d(ufbVar);
                }
                b();
            }
        } else if (i == yt7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == yt7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                yt7.e().k(yt7.U4, 1, fg6.M0(2131744048, null));
                b();
            }
        } else if (i == yt7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            yt7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        ufb ufbVar = this.c;
        ufbVar.getClass();
        df4 H = df4.H(this.N.a);
        String str = this.e;
        boolean z = !ufbVar.K;
        long j = 0;
        if (this.s) {
            lmc lmcVar = this.G;
            if (lmcVar != null) {
                j = lmcVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (ufbVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        H.i0(str, false, z, j, i, true);
    }
}
