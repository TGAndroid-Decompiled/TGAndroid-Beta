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
public final class ldb implements nt7 {
    public long E;
    public e97 F;
    public emc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public e97 L;
    public TL_bots.botPreviewMedia M;
    public final mdb N;
    public final boolean b;
    public final lfb c;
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

    public ldb(mdb mdbVar, lfb lfbVar) {
        this.N = mdbVar;
        this.c = lfbVar;
        this.b = lfbVar.g;
        File file = lfbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = lfbVar.w;
        this.I = z;
        this.J = z;
        long j = lfbVar.J0;
        if (j != 0) {
            this.K = j;
        } else if (lfbVar.g) {
            this.K = lfbVar.e;
        } else {
            TLRPC.InputPeer inputPeer = lfbVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.K = uh3.m(inputPeer);
            } else {
                this.K = nic.h(mdbVar.a).n;
            }
        }
    }

    public final void a() {
        mdb mdbVar = this.N;
        int i = mdbVar.a;
        boolean z = this.J;
        lfb lfbVar = this.c;
        if (z) {
            mdbVar.w.b(lfbVar);
            ((ArrayList) mdbVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (lfbVar.D()) {
            MediaController.z().d(this.F);
        }
        ze4.H(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        is0 is0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        is0 is0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        mdb mdbVar = this.N;
        int i = mdbVar.a;
        rt7.f(i).n(this, rt7.W1);
        rt7.f(i).n(this, rt7.X1);
        rt7.f(i).n(this, rt7.Y1);
        rt7.f(i).n(this, rt7.e2);
        rt7.f(i).n(this, rt7.c2);
        rt7.f(i).n(this, rt7.d2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) mdbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) mdbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                mdbVar.d = 0;
            } else {
                mdbVar.d++;
            }
        }
        boolean z2 = this.b;
        lfb lfbVar = this.c;
        if (z2 && (hashMap = (HashMap) mdbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(lfbVar.f));
        }
        if (this.M != null) {
            fdb z3 = mdbVar.z(4, -1, this.K, false);
            if (lfbVar != null && lfbVar.g) {
                if (z3 instanceof zcb) {
                    ((zcb) z3).G(lfbVar.L0, this.M);
                }
                String str = lfbVar.K0;
                TLRPC.InputMedia inputMedia = lfbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = is0.G;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    zcb zcbVar = (zcb) longSparseArray4.get(j);
                    int i2 = zcbVar.c;
                    ArrayList arrayList3 = zcbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(zcbVar.E, str)) {
                            zcbVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            cdb cdbVar = zcbVar.q;
                            pl.r(cdbVar);
                            pl.e3(cdbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = is0.F;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (is0Var2 = (is0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = is0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        zcb zcbVar2 = (zcb) arrayList4.get(i3);
                        if (zcbVar2.c == i && TextUtils.equals(zcbVar2.E, str)) {
                            zcbVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof zcb) {
                    ((zcb) z3).I(this.M);
                }
                String str2 = lfbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = is0.G;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    zcb zcbVar3 = (zcb) longSparseArray2.get(j);
                    int i4 = zcbVar3.c;
                    ArrayList arrayList5 = zcbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(zcbVar3.E, str2)) {
                            zcbVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            cdb cdbVar2 = zcbVar3.q;
                            pl.r(cdbVar2);
                            pl.e3(cdbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = is0.F;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (is0Var = (is0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = is0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        zcb zcbVar4 = (zcb) arrayList6.get(i5);
                        if (zcbVar4.c == i && TextUtils.equals(zcbVar4.E, str2)) {
                            zcbVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        rt7.f(i).k(rt7.A5, new Object[0]);
        if (lfbVar != null && !lfbVar.h && !this.d) {
            lfbVar.i(false);
            this.d = true;
        }
        rt7.e().k(rt7.G5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ldb.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        lfb lfbVar = this.c;
        if (lfbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = kh7.u5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((lfbVar.g || (lfbVar.n && lfbVar.t != null)) && !lfbVar.j && lfbVar.o0 == null) {
            c(null);
            return;
        }
        dhb dhbVar = this.c.E0;
        if (dhbVar != null && dhbVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        rt7.f(this.N.a).a(this, rt7.W1);
        rt7.f(this.N.a).a(this, rt7.X1);
        rt7.f(this.N.a).a(this, rt7.Y1);
        rt7.f(this.N.a).a(this, rt7.e2);
        rt7.f(this.N.a).a(this, rt7.c2);
        rt7.f(this.N.a).a(this, rt7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = lfb.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new e97(this.N.a, tL_message, null, false, false);
            this.c.s(new kdb(this, (byte) 1));
        } else {
            File w = lfb.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new pza(this, w, (byte) 27));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            ef4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mdb mdbVar = this.N;
        int i3 = mdbVar.a;
        if (i == rt7.c2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = rt7.d2;
        int i5 = rt7.F5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                rt7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.E) >= 1000.0f) {
                    this.y = longValue;
                }
                ze4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == rt7.e2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    lfb lfbVar = this.c;
                    lfbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    lfbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    mdbVar.w.d(lfbVar);
                }
                b();
            }
        } else if (i == rt7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == rt7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                rt7.e().k(rt7.U4, 1, ag6.M0(2131744047, null));
                b();
            }
        } else if (i == rt7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            rt7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        lfb lfbVar = this.c;
        lfbVar.getClass();
        ze4 H = ze4.H(this.N.a);
        String str = this.e;
        boolean z = !lfbVar.K;
        long j = 0;
        if (this.s) {
            emc emcVar = this.G;
            if (emcVar != null) {
                j = emcVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (lfbVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        H.i0(str, false, z, j, i, true);
    }
}
