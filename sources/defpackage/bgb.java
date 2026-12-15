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
public final class bgb implements ov7 {
    public long E;
    public bb7 F;
    public zoc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public bb7 L;
    public TL_bots.botPreviewMedia M;
    public final cgb N;
    public final boolean b;
    public final gib c;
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

    public bgb(cgb cgbVar, gib gibVar) {
        this.N = cgbVar;
        this.c = gibVar;
        this.b = gibVar.g;
        File file = gibVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = gibVar.w;
        this.I = z;
        this.J = z;
        long j = gibVar.J0;
        if (j != 0) {
            this.K = j;
        } else if (gibVar.g) {
            this.K = gibVar.e;
        } else {
            TLRPC.InputPeer inputPeer = gibVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.K = si3.m(inputPeer);
            } else {
                this.K = glc.h(cgbVar.a).n;
            }
        }
    }

    public final void a() {
        cgb cgbVar = this.N;
        int i = cgbVar.a;
        boolean z = this.J;
        gib gibVar = this.c;
        if (z) {
            cgbVar.w.b(gibVar);
            ((ArrayList) cgbVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (gibVar.D()) {
            MediaController.y().c(this.F);
        }
        xf4.H(i).b(this.e, false);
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
        cgb cgbVar = this.N;
        int i = cgbVar.a;
        sv7.f(i).n(this, sv7.W1);
        sv7.f(i).n(this, sv7.X1);
        sv7.f(i).n(this, sv7.Y1);
        sv7.f(i).n(this, sv7.e2);
        sv7.f(i).n(this, sv7.c2);
        sv7.f(i).n(this, sv7.d2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) cgbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) cgbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                cgbVar.d = 0;
            } else {
                cgbVar.d++;
            }
        }
        boolean z2 = this.b;
        gib gibVar = this.c;
        if (z2 && (hashMap = (HashMap) cgbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(gibVar.f));
        }
        if (this.M != null) {
            vfb z3 = cgbVar.z(4, -1, this.K, false);
            if (gibVar != null && gibVar.g) {
                if (z3 instanceof pfb) {
                    ((pfb) z3).G(gibVar.L0, this.M);
                }
                String str = gibVar.K0;
                TLRPC.InputMedia inputMedia = gibVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = ts0.G;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    pfb pfbVar = (pfb) longSparseArray4.get(j);
                    int i2 = pfbVar.c;
                    ArrayList arrayList3 = pfbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(pfbVar.E, str)) {
                            pfbVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            sfb sfbVar = pfbVar.q;
                            bm.r(sfbVar);
                            bm.f3(sfbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = ts0.F;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (ts0Var2 = (ts0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = ts0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        pfb pfbVar2 = (pfb) arrayList4.get(i3);
                        if (pfbVar2.c == i && TextUtils.equals(pfbVar2.E, str)) {
                            pfbVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof pfb) {
                    ((pfb) z3).I(this.M);
                }
                String str2 = gibVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = ts0.G;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    pfb pfbVar3 = (pfb) longSparseArray2.get(j);
                    int i4 = pfbVar3.c;
                    ArrayList arrayList5 = pfbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(pfbVar3.E, str2)) {
                            pfbVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            sfb sfbVar2 = pfbVar3.q;
                            bm.r(sfbVar2);
                            bm.f3(sfbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = ts0.F;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (ts0Var = (ts0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = ts0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        pfb pfbVar4 = (pfb) arrayList6.get(i5);
                        if (pfbVar4.c == i && TextUtils.equals(pfbVar4.E, str2)) {
                            pfbVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        sv7.f(i).k(sv7.A5, new Object[0]);
        if (gibVar != null && !gibVar.h && !this.d) {
            gibVar.i(false);
            this.d = true;
        }
        sv7.e().k(sv7.G5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bgb.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        gib gibVar = this.c;
        if (gibVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = mj7.w5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((gibVar.g || (gibVar.n && gibVar.t != null)) && !gibVar.j && gibVar.o0 == null) {
            c(null);
            return;
        }
        zjb zjbVar = this.c.E0;
        if (zjbVar != null && zjbVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        sv7.f(this.N.a).a(this, sv7.W1);
        sv7.f(this.N.a).a(this, sv7.X1);
        sv7.f(this.N.a).a(this, sv7.Y1);
        sv7.f(this.N.a).a(this, sv7.e2);
        sv7.f(this.N.a).a(this, sv7.c2);
        sv7.f(this.N.a).a(this, sv7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = gib.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new bb7(this.N.a, tL_message, null, false, false);
            this.c.s(new agb(this, (byte) 1));
        } else {
            File w = gib.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new teb(this, w, (byte) 8));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            cg4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cgb cgbVar = this.N;
        int i3 = cgbVar.a;
        if (i == sv7.c2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = sv7.d2;
        int i5 = sv7.F5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                sv7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.E) >= 1000.0f) {
                    this.y = longValue;
                }
                xf4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == sv7.e2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    gib gibVar = this.c;
                    gibVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    gibVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    cgbVar.w.d(gibVar);
                }
                b();
            }
        } else if (i == sv7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == sv7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                sv7.e().k(sv7.U4, 1, ii6.M0(2131744009, null));
                b();
            }
        } else if (i == sv7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            sv7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        gib gibVar = this.c;
        gibVar.getClass();
        xf4 H = xf4.H(this.N.a);
        String str = this.e;
        boolean z = !gibVar.K;
        long j = 0;
        if (this.s) {
            zoc zocVar = this.G;
            if (zocVar != null) {
                j = zocVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (gibVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        H.i0(str, false, z, j, i, true);
    }
}
