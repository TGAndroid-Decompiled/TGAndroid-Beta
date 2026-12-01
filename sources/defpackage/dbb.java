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
public final class dbb implements kr7 {
    public long E;
    public z77 F;
    public vjc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public z77 L;
    public TL_bots.botPreviewMedia M;
    public final ebb N;
    public final boolean b;
    public final ddb c;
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

    public dbb(ebb ebbVar, ddb ddbVar) {
        this.N = ebbVar;
        this.c = ddbVar;
        this.b = ddbVar.g;
        File file = ddbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = ddbVar.w;
        this.I = z;
        this.J = z;
        long j = ddbVar.J0;
        if (j != 0) {
            this.K = j;
        } else if (ddbVar.g) {
            this.K = ddbVar.e;
        } else {
            TLRPC.InputPeer inputPeer = ddbVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.K = bh3.m(inputPeer);
            } else {
                this.K = dgc.h(ebbVar.a).n;
            }
        }
    }

    public final void a() {
        ebb ebbVar = this.N;
        int i = ebbVar.a;
        boolean z = this.J;
        ddb ddbVar = this.c;
        if (z) {
            ebbVar.w.b(ddbVar);
            ((ArrayList) ebbVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (ddbVar.D()) {
            MediaController.z().d(this.F);
        }
        ud4.H(i).b(this.e, false);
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
        ebb ebbVar = this.N;
        int i = ebbVar.a;
        or7.f(i).n(this, or7.U1);
        or7.f(i).n(this, or7.V1);
        or7.f(i).n(this, or7.W1);
        or7.f(i).n(this, or7.c2);
        or7.f(i).n(this, or7.a2);
        or7.f(i).n(this, or7.b2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) ebbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) ebbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                ebbVar.d = 0;
            } else {
                ebbVar.d++;
            }
        }
        boolean z2 = this.b;
        ddb ddbVar = this.c;
        if (z2 && (hashMap = (HashMap) ebbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(ddbVar.f));
        }
        if (this.M != null) {
            xab z3 = ebbVar.z(4, -1, this.K, false);
            if (ddbVar != null && ddbVar.g) {
                if (z3 instanceof rab) {
                    ((rab) z3).G(ddbVar.L0, this.M);
                }
                String str = ddbVar.K0;
                TLRPC.InputMedia inputMedia = ddbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = vr0.G;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    rab rabVar = (rab) longSparseArray4.get(j);
                    int i2 = rabVar.c;
                    ArrayList arrayList3 = rabVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(rabVar.E, str)) {
                            rabVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            uab uabVar = rabVar.q;
                            gl.r(uabVar);
                            gl.d3(uabVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = vr0.F;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (vr0Var2 = (vr0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = vr0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        rab rabVar2 = (rab) arrayList4.get(i3);
                        if (rabVar2.c == i && TextUtils.equals(rabVar2.E, str)) {
                            rabVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof rab) {
                    ((rab) z3).I(this.M);
                }
                String str2 = ddbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = vr0.G;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    rab rabVar3 = (rab) longSparseArray2.get(j);
                    int i4 = rabVar3.c;
                    ArrayList arrayList5 = rabVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(rabVar3.E, str2)) {
                            rabVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            uab uabVar2 = rabVar3.q;
                            gl.r(uabVar2);
                            gl.d3(uabVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = vr0.F;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (vr0Var = (vr0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = vr0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        rab rabVar4 = (rab) arrayList6.get(i5);
                        if (rabVar4.c == i && TextUtils.equals(rabVar4.E, str2)) {
                            rabVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        or7.f(i).k(or7.y5, new Object[0]);
        if (ddbVar != null && !ddbVar.h && !this.d) {
            ddbVar.i(false);
            this.d = true;
        }
        or7.e().k(or7.E5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dbb.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        ddb ddbVar = this.c;
        if (ddbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = fg7.s5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((ddbVar.g || (ddbVar.n && ddbVar.t != null)) && !ddbVar.j && ddbVar.o0 == null) {
            c(null);
            return;
        }
        xeb xebVar = this.c.E0;
        if (xebVar != null && xebVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        or7.f(this.N.a).a(this, or7.U1);
        or7.f(this.N.a).a(this, or7.V1);
        or7.f(this.N.a).a(this, or7.W1);
        or7.f(this.N.a).a(this, or7.c2);
        or7.f(this.N.a).a(this, or7.a2);
        or7.f(this.N.a).a(this, or7.b2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = ddb.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new z77(this.N.a, tL_message, null, false, false);
            this.c.s(new cbb(this, (byte) 1));
        } else {
            File w = ddb.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.c(new w1b(this, w, (byte) 16));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            zd4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ebb ebbVar = this.N;
        int i3 = ebbVar.a;
        if (i == or7.a2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = or7.b2;
        int i5 = or7.D5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                or7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.E) >= 1000.0f) {
                    this.y = longValue;
                }
                ud4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == or7.c2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    ddb ddbVar = this.c;
                    ddbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    ddbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    ebbVar.w.d(ddbVar);
                }
                b();
            }
        } else if (i == or7.U1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == or7.V1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                or7.e().k(or7.S4, 1, ue6.M0(2131744096, null));
                b();
            }
        } else if (i == or7.W1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            or7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        ddb ddbVar = this.c;
        ddbVar.getClass();
        ud4 H = ud4.H(this.N.a);
        String str = this.e;
        boolean z = !ddbVar.K;
        long j = 0;
        if (this.s) {
            vjc vjcVar = this.G;
            if (vjcVar != null) {
                j = vjcVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (ddbVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        H.i0(str, false, z, j, i, true);
    }
}
