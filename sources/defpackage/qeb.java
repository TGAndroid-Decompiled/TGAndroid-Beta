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
public final class qeb implements zu7 {
    public long E;
    public pa7 F;
    public gnc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public pa7 L;
    public TL_bots.botPreviewMedia M;
    public final reb N;
    public final boolean b;
    public final pgb c;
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

    public qeb(reb rebVar, pgb pgbVar) {
        this.N = rebVar;
        this.c = pgbVar;
        this.b = pgbVar.g;
        File file = pgbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = pgbVar.w;
        this.I = z;
        this.J = z;
        long j = pgbVar.J0;
        if (j != 0) {
            this.K = j;
        } else if (pgbVar.g) {
            this.K = pgbVar.e;
        } else {
            TLRPC.InputPeer inputPeer = pgbVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.K = gi3.m(inputPeer);
            } else {
                this.K = njc.h(rebVar.a).n;
            }
        }
    }

    public final void a() {
        reb rebVar = this.N;
        int i = rebVar.a;
        boolean z = this.J;
        pgb pgbVar = this.c;
        if (z) {
            rebVar.w.b(pgbVar);
            ((ArrayList) rebVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (pgbVar.D()) {
            MediaController.z().d(this.F);
        }
        hf4.H(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        ss0 ss0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        ss0 ss0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        reb rebVar = this.N;
        int i = rebVar.a;
        dv7.f(i).n(this, dv7.W1);
        dv7.f(i).n(this, dv7.X1);
        dv7.f(i).n(this, dv7.Y1);
        dv7.f(i).n(this, dv7.e2);
        dv7.f(i).n(this, dv7.c2);
        dv7.f(i).n(this, dv7.d2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) rebVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) rebVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                rebVar.d = 0;
            } else {
                rebVar.d++;
            }
        }
        boolean z2 = this.b;
        pgb pgbVar = this.c;
        if (z2 && (hashMap = (HashMap) rebVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(pgbVar.f));
        }
        if (this.M != null) {
            keb z3 = rebVar.z(4, -1, this.K, false);
            if (pgbVar != null && pgbVar.g) {
                if (z3 instanceof eeb) {
                    ((eeb) z3).G(pgbVar.L0, this.M);
                }
                String str = pgbVar.K0;
                TLRPC.InputMedia inputMedia = pgbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = ss0.G;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    eeb eebVar = (eeb) longSparseArray4.get(j);
                    int i2 = eebVar.c;
                    ArrayList arrayList3 = eebVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(eebVar.E, str)) {
                            eebVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            heb hebVar = eebVar.q;
                            bm.r(hebVar);
                            bm.f3(hebVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = ss0.F;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (ss0Var2 = (ss0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = ss0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        eeb eebVar2 = (eeb) arrayList4.get(i3);
                        if (eebVar2.c == i && TextUtils.equals(eebVar2.E, str)) {
                            eebVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof eeb) {
                    ((eeb) z3).I(this.M);
                }
                String str2 = pgbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = ss0.G;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    eeb eebVar3 = (eeb) longSparseArray2.get(j);
                    int i4 = eebVar3.c;
                    ArrayList arrayList5 = eebVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(eebVar3.E, str2)) {
                            eebVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            heb hebVar2 = eebVar3.q;
                            bm.r(hebVar2);
                            bm.f3(hebVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = ss0.F;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (ss0Var = (ss0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = ss0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        eeb eebVar4 = (eeb) arrayList6.get(i5);
                        if (eebVar4.c == i && TextUtils.equals(eebVar4.E, str2)) {
                            eebVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        dv7.f(i).k(dv7.A5, new Object[0]);
        if (pgbVar != null && !pgbVar.h && !this.d) {
            pgbVar.i(false);
            this.d = true;
        }
        dv7.e().k(dv7.G5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qeb.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        pgb pgbVar = this.c;
        if (pgbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = xi7.w5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((pgbVar.g || (pgbVar.n && pgbVar.t != null)) && !pgbVar.j && pgbVar.o0 == null) {
            c(null);
            return;
        }
        iib iibVar = this.c.E0;
        if (iibVar != null && iibVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        dv7.f(this.N.a).a(this, dv7.W1);
        dv7.f(this.N.a).a(this, dv7.X1);
        dv7.f(this.N.a).a(this, dv7.Y1);
        dv7.f(this.N.a).a(this, dv7.e2);
        dv7.f(this.N.a).a(this, dv7.c2);
        dv7.f(this.N.a).a(this, dv7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = pgb.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new pa7(this.N.a, tL_message, null, false, false);
            this.c.s(new peb(this, (byte) 1));
        } else {
            File w = pgb.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new xdb(this, w, (byte) 7));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            mf4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        reb rebVar = this.N;
        int i3 = rebVar.a;
        if (i == dv7.c2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = dv7.d2;
        int i5 = dv7.F5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                dv7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.E) >= 1000.0f) {
                    this.y = longValue;
                }
                hf4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == dv7.e2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    pgb pgbVar = this.c;
                    pgbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    pgbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    rebVar.w.d(pgbVar);
                }
                b();
            }
        } else if (i == dv7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == dv7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                dv7.e().k(dv7.U4, 1, kh6.M0(2131744039, null));
                b();
            }
        } else if (i == dv7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            dv7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        pgb pgbVar = this.c;
        pgbVar.getClass();
        hf4 H = hf4.H(this.N.a);
        String str = this.e;
        boolean z = !pgbVar.K;
        long j = 0;
        if (this.s) {
            gnc gncVar = this.G;
            if (gncVar != null) {
                j = gncVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (pgbVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        H.i0(str, false, z, j, i, true);
    }
}
