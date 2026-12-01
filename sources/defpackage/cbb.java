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
public final class cbb implements jr7 {
    public long E;
    public a87 F;
    public sjc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public a87 L;
    public TL_bots.botPreviewMedia M;
    public final dbb N;
    public final boolean b;
    public final cdb c;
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

    public cbb(dbb dbbVar, cdb cdbVar) {
        this.N = dbbVar;
        this.c = cdbVar;
        this.b = cdbVar.g;
        File file = cdbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = cdbVar.w;
        this.I = z;
        this.J = z;
        long j = cdbVar.J0;
        if (j != 0) {
            this.K = j;
        } else if (cdbVar.g) {
            this.K = cdbVar.e;
        } else {
            TLRPC.InputPeer inputPeer = cdbVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.K = bh3.m(inputPeer);
            } else {
                this.K = bgc.h(dbbVar.a).n;
            }
        }
    }

    public final void a() {
        dbb dbbVar = this.N;
        int i = dbbVar.a;
        boolean z = this.J;
        cdb cdbVar = this.c;
        if (z) {
            dbbVar.w.b(cdbVar);
            ((ArrayList) dbbVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (cdbVar.D()) {
            MediaController.z().d(this.F);
        }
        vd4.H(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        vr0 vr0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        vr0 vr0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        dbb dbbVar = this.N;
        int i = dbbVar.a;
        nr7.f(i).n(this, nr7.U1);
        nr7.f(i).n(this, nr7.V1);
        nr7.f(i).n(this, nr7.W1);
        nr7.f(i).n(this, nr7.c2);
        nr7.f(i).n(this, nr7.a2);
        nr7.f(i).n(this, nr7.b2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) dbbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) dbbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                dbbVar.d = 0;
            } else {
                dbbVar.d++;
            }
        }
        boolean z2 = this.b;
        cdb cdbVar = this.c;
        if (z2 && (hashMap = (HashMap) dbbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(cdbVar.f));
        }
        if (this.M != null) {
            wab z3 = dbbVar.z(4, -1, this.K, false);
            if (cdbVar != null && cdbVar.g) {
                if (z3 instanceof qab) {
                    ((qab) z3).G(cdbVar.L0, this.M);
                }
                String str = cdbVar.K0;
                TLRPC.InputMedia inputMedia = cdbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = vr0.G;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    qab qabVar = (qab) longSparseArray4.get(j);
                    int i2 = qabVar.c;
                    ArrayList arrayList3 = qabVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(qabVar.E, str)) {
                            qabVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            tab tabVar = qabVar.q;
                            gl.r(tabVar);
                            gl.d3(tabVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = vr0.F;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (vr0Var2 = (vr0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = vr0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        qab qabVar2 = (qab) arrayList4.get(i3);
                        if (qabVar2.c == i && TextUtils.equals(qabVar2.E, str)) {
                            qabVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof qab) {
                    ((qab) z3).I(this.M);
                }
                String str2 = cdbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = vr0.G;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    qab qabVar3 = (qab) longSparseArray2.get(j);
                    int i4 = qabVar3.c;
                    ArrayList arrayList5 = qabVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(qabVar3.E, str2)) {
                            qabVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            tab tabVar2 = qabVar3.q;
                            gl.r(tabVar2);
                            gl.d3(tabVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = vr0.F;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (vr0Var = (vr0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = vr0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        qab qabVar4 = (qab) arrayList6.get(i5);
                        if (qabVar4.c == i && TextUtils.equals(qabVar4.E, str2)) {
                            qabVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        nr7.f(i).k(nr7.y5, new Object[0]);
        if (cdbVar != null && !cdbVar.h && !this.d) {
            cdbVar.i(false);
            this.d = true;
        }
        nr7.e().k(nr7.E5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cbb.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        cdb cdbVar = this.c;
        if (cdbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = fg7.s5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((cdbVar.g || (cdbVar.n && cdbVar.t != null)) && !cdbVar.j && cdbVar.o0 == null) {
            c(null);
            return;
        }
        web webVar = this.c.E0;
        if (webVar != null && webVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        nr7.f(this.N.a).a(this, nr7.U1);
        nr7.f(this.N.a).a(this, nr7.V1);
        nr7.f(this.N.a).a(this, nr7.W1);
        nr7.f(this.N.a).a(this, nr7.c2);
        nr7.f(this.N.a).a(this, nr7.a2);
        nr7.f(this.N.a).a(this, nr7.b2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = cdb.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new a87(this.N.a, tL_message, null, false, false);
            this.c.s(new bbb(this, (byte) 1));
        } else {
            File w = cdb.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.c(new y1b(this, w, (byte) 15));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            ae4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dbb dbbVar = this.N;
        int i3 = dbbVar.a;
        if (i == nr7.a2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = nr7.b2;
        int i5 = nr7.D5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                nr7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.E) >= 1000.0f) {
                    this.y = longValue;
                }
                vd4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == nr7.c2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    cdb cdbVar = this.c;
                    cdbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    cdbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    dbbVar.w.d(cdbVar);
                }
                b();
            }
        } else if (i == nr7.U1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == nr7.V1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                nr7.e().k(nr7.S4, 1, ve6.M0(2131744098, null));
                b();
            }
        } else if (i == nr7.W1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            nr7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        cdb cdbVar = this.c;
        cdbVar.getClass();
        vd4 H = vd4.H(this.N.a);
        String str = this.e;
        boolean z = !cdbVar.K;
        long j = 0;
        if (this.s) {
            sjc sjcVar = this.G;
            if (sjcVar != null) {
                j = sjcVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (cdbVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        H.i0(str, false, z, j, i, true);
    }
}
