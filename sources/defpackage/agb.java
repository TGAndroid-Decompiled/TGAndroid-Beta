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
public final class agb implements nv7 {
    public long E;
    public ab7 F;
    public xoc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public ab7 L;
    public TL_bots.botPreviewMedia M;
    public final bgb N;
    public final boolean b;
    public final dib c;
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

    public agb(bgb bgbVar, dib dibVar) {
        this.N = bgbVar;
        this.c = dibVar;
        this.b = dibVar.g;
        File file = dibVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = dibVar.w;
        this.I = z;
        this.J = z;
        long j = dibVar.J0;
        if (j != 0) {
            this.K = j;
        } else if (dibVar.g) {
            this.K = dibVar.e;
        } else {
            TLRPC.InputPeer inputPeer = dibVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.K = si3.m(inputPeer);
            } else {
                this.K = dlc.h(bgbVar.a).n;
            }
        }
    }

    public final void a() {
        bgb bgbVar = this.N;
        int i = bgbVar.a;
        boolean z = this.J;
        dib dibVar = this.c;
        if (z) {
            bgbVar.w.b(dibVar);
            ((ArrayList) bgbVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (dibVar.D()) {
            MediaController.y().c(this.F);
        }
        wf4.H(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        ts0 ts0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        ts0 ts0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        bgb bgbVar = this.N;
        int i = bgbVar.a;
        rv7.f(i).n(this, rv7.W1);
        rv7.f(i).n(this, rv7.X1);
        rv7.f(i).n(this, rv7.Y1);
        rv7.f(i).n(this, rv7.e2);
        rv7.f(i).n(this, rv7.c2);
        rv7.f(i).n(this, rv7.d2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) bgbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) bgbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                bgbVar.d = 0;
            } else {
                bgbVar.d++;
            }
        }
        boolean z2 = this.b;
        dib dibVar = this.c;
        if (z2 && (hashMap = (HashMap) bgbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(dibVar.f));
        }
        if (this.M != null) {
            ufb z3 = bgbVar.z(4, -1, this.K, false);
            if (dibVar != null && dibVar.g) {
                if (z3 instanceof ofb) {
                    ((ofb) z3).G(dibVar.L0, this.M);
                }
                String str = dibVar.K0;
                TLRPC.InputMedia inputMedia = dibVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = ts0.G;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    ofb ofbVar = (ofb) longSparseArray4.get(j);
                    int i2 = ofbVar.c;
                    ArrayList arrayList3 = ofbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(ofbVar.E, str)) {
                            ofbVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            rfb rfbVar = ofbVar.q;
                            bm.r(rfbVar);
                            bm.f3(rfbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = ts0.F;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (ts0Var2 = (ts0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = ts0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        ofb ofbVar2 = (ofb) arrayList4.get(i3);
                        if (ofbVar2.c == i && TextUtils.equals(ofbVar2.E, str)) {
                            ofbVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof ofb) {
                    ((ofb) z3).I(this.M);
                }
                String str2 = dibVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = ts0.G;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    ofb ofbVar3 = (ofb) longSparseArray2.get(j);
                    int i4 = ofbVar3.c;
                    ArrayList arrayList5 = ofbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(ofbVar3.E, str2)) {
                            ofbVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            rfb rfbVar2 = ofbVar3.q;
                            bm.r(rfbVar2);
                            bm.f3(rfbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = ts0.F;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (ts0Var = (ts0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = ts0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        ofb ofbVar4 = (ofb) arrayList6.get(i5);
                        if (ofbVar4.c == i && TextUtils.equals(ofbVar4.E, str2)) {
                            ofbVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        rv7.f(i).k(rv7.A5, new Object[0]);
        if (dibVar != null && !dibVar.h && !this.d) {
            dibVar.i(false);
            this.d = true;
        }
        rv7.e().k(rv7.G5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.agb.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        dib dibVar = this.c;
        if (dibVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = lj7.w5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((dibVar.g || (dibVar.n && dibVar.t != null)) && !dibVar.j && dibVar.o0 == null) {
            c(null);
            return;
        }
        wjb wjbVar = this.c.E0;
        if (wjbVar != null && wjbVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        rv7.f(this.N.a).a(this, rv7.W1);
        rv7.f(this.N.a).a(this, rv7.X1);
        rv7.f(this.N.a).a(this, rv7.Y1);
        rv7.f(this.N.a).a(this, rv7.e2);
        rv7.f(this.N.a).a(this, rv7.c2);
        rv7.f(this.N.a).a(this, rv7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = dib.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new ab7(this.N.a, tL_message, null, false, false);
            this.c.s(new zfb(this, (byte) 1));
        } else {
            File w = dib.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new seb(this, w, (byte) 8));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            bg4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bgb bgbVar = this.N;
        int i3 = bgbVar.a;
        if (i == rv7.c2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = rv7.d2;
        int i5 = rv7.F5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                rv7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.E) >= 1000.0f) {
                    this.y = longValue;
                }
                wf4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == rv7.e2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    dib dibVar = this.c;
                    dibVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    dibVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    bgbVar.w.d(dibVar);
                }
                b();
            }
        } else if (i == rv7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == rv7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                rv7.e().k(rv7.U4, 1, hi6.M0(2131744009, null));
                b();
            }
        } else if (i == rv7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            rv7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        dib dibVar = this.c;
        dibVar.getClass();
        wf4 H = wf4.H(this.N.a);
        String str = this.e;
        boolean z = !dibVar.K;
        long j = 0;
        if (this.s) {
            xoc xocVar = this.G;
            if (xocVar != null) {
                j = xocVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (dibVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        H.i0(str, false, z, j, i, true);
    }
}
