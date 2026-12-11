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
public final class leb implements nu7 {
    public long E;
    public ca7 F;
    public wmc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public ca7 L;
    public TL_bots.botPreviewMedia M;
    public final meb N;
    public final boolean b;
    public final kgb c;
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

    public leb(meb mebVar, kgb kgbVar) {
        this.N = mebVar;
        this.c = kgbVar;
        this.b = kgbVar.g;
        File file = kgbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = kgbVar.w;
        this.I = z;
        this.J = z;
        long j = kgbVar.J0;
        if (j != 0) {
            this.K = j;
        } else if (kgbVar.g) {
            this.K = kgbVar.e;
        } else {
            TLRPC.InputPeer inputPeer = kgbVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.K = fi3.m(inputPeer);
            } else {
                this.K = djc.h(mebVar.a).n;
            }
        }
    }

    public final void a() {
        meb mebVar = this.N;
        int i = mebVar.a;
        boolean z = this.J;
        kgb kgbVar = this.c;
        if (z) {
            mebVar.w.b(kgbVar);
            ((ArrayList) mebVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (kgbVar.D()) {
            MediaController.y().c(this.F);
        }
        gf4.H(i).b(this.e, false);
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
        meb mebVar = this.N;
        int i = mebVar.a;
        ru7.f(i).n(this, ru7.W1);
        ru7.f(i).n(this, ru7.X1);
        ru7.f(i).n(this, ru7.Y1);
        ru7.f(i).n(this, ru7.e2);
        ru7.f(i).n(this, ru7.c2);
        ru7.f(i).n(this, ru7.d2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) mebVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) mebVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                mebVar.d = 0;
            } else {
                mebVar.d++;
            }
        }
        boolean z2 = this.b;
        kgb kgbVar = this.c;
        if (z2 && (hashMap = (HashMap) mebVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(kgbVar.f));
        }
        if (this.M != null) {
            feb z3 = mebVar.z(4, -1, this.K, false);
            if (kgbVar != null && kgbVar.g) {
                if (z3 instanceof zdb) {
                    ((zdb) z3).G(kgbVar.L0, this.M);
                }
                String str = kgbVar.K0;
                TLRPC.InputMedia inputMedia = kgbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = ts0.G;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    zdb zdbVar = (zdb) longSparseArray4.get(j);
                    int i2 = zdbVar.c;
                    ArrayList arrayList3 = zdbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(zdbVar.E, str)) {
                            zdbVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            ceb cebVar = zdbVar.q;
                            am.r(cebVar);
                            am.f3(cebVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = ts0.F;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (ts0Var2 = (ts0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = ts0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        zdb zdbVar2 = (zdb) arrayList4.get(i3);
                        if (zdbVar2.c == i && TextUtils.equals(zdbVar2.E, str)) {
                            zdbVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof zdb) {
                    ((zdb) z3).I(this.M);
                }
                String str2 = kgbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = ts0.G;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    zdb zdbVar3 = (zdb) longSparseArray2.get(j);
                    int i4 = zdbVar3.c;
                    ArrayList arrayList5 = zdbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(zdbVar3.E, str2)) {
                            zdbVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            ceb cebVar2 = zdbVar3.q;
                            am.r(cebVar2);
                            am.f3(cebVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = ts0.F;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (ts0Var = (ts0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = ts0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        zdb zdbVar4 = (zdb) arrayList6.get(i5);
                        if (zdbVar4.c == i && TextUtils.equals(zdbVar4.E, str2)) {
                            zdbVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        ru7.f(i).k(ru7.A5, new Object[0]);
        if (kgbVar != null && !kgbVar.h && !this.d) {
            kgbVar.i(false);
            this.d = true;
        }
        ru7.e().k(ru7.G5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.leb.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        kgb kgbVar = this.c;
        if (kgbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = li7.w5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((kgbVar.g || (kgbVar.n && kgbVar.t != null)) && !kgbVar.j && kgbVar.o0 == null) {
            c(null);
            return;
        }
        cib cibVar = this.c.E0;
        if (cibVar != null && cibVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        ru7.f(this.N.a).a(this, ru7.W1);
        ru7.f(this.N.a).a(this, ru7.X1);
        ru7.f(this.N.a).a(this, ru7.Y1);
        ru7.f(this.N.a).a(this, ru7.e2);
        ru7.f(this.N.a).a(this, ru7.c2);
        ru7.f(this.N.a).a(this, ru7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = kgb.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new ca7(this.N.a, tL_message, null, false, false);
            this.c.s(new keb(this, (byte) 1));
        } else {
            File w = kgb.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new sdb(this, w, (byte) 7));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            lf4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        meb mebVar = this.N;
        int i3 = mebVar.a;
        if (i == ru7.c2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = ru7.d2;
        int i5 = ru7.F5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                ru7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.E) >= 1000.0f) {
                    this.y = longValue;
                }
                gf4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == ru7.e2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    kgb kgbVar = this.c;
                    kgbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    kgbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    mebVar.w.d(kgbVar);
                }
                b();
            }
        } else if (i == ru7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == ru7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                ru7.e().k(ru7.U4, 1, jh6.M0(2131744025, null));
                b();
            }
        } else if (i == ru7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            ru7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        kgb kgbVar = this.c;
        kgbVar.getClass();
        gf4 H = gf4.H(this.N.a);
        String str = this.e;
        boolean z = !kgbVar.K;
        long j = 0;
        if (this.s) {
            wmc wmcVar = this.G;
            if (wmcVar != null) {
                j = wmcVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (kgbVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        H.i0(str, false, z, j, i, true);
    }
}
