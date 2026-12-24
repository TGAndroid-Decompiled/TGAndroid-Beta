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
public final class tpb implements f38 {
    public long H;
    public fi7 I;
    public n0d J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final long N;
    public fi7 O;
    public TL_bots.botPreviewMedia P;
    public final upb Q;
    public final boolean b;
    public final bsb c;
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

    public tpb(upb upbVar, bsb bsbVar) {
        this.Q = upbVar;
        this.c = bsbVar;
        this.b = bsbVar.g;
        File file = bsbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = bsbVar.w;
        this.L = z;
        this.M = z;
        long j = bsbVar.J0;
        if (j != 0) {
            this.N = j;
        } else if (bsbVar.g) {
            this.N = bsbVar.e;
        } else {
            TLRPC.InputPeer inputPeer = bsbVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.N = km3.m(inputPeer);
            } else {
                this.N = hwc.h(upbVar.a).n;
            }
        }
    }

    public final void a() {
        upb upbVar = this.Q;
        int i = upbVar.a;
        boolean z = this.M;
        bsb bsbVar = this.c;
        if (z) {
            upbVar.w.b(bsbVar);
            ((ArrayList) upbVar.b.f(this.N)).remove(this);
        }
        this.w = true;
        if (bsbVar.D()) {
            MediaController.x().c(this.I);
        }
        ok4.I(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        hu0 hu0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        hu0 hu0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        upb upbVar = this.Q;
        int i = upbVar.a;
        j38.f(i).n(this, j38.W1);
        j38.f(i).n(this, j38.X1);
        j38.f(i).n(this, j38.Y1);
        j38.f(i).n(this, j38.e2);
        j38.f(i).n(this, j38.c2);
        j38.f(i).n(this, j38.d2);
        boolean z = this.M;
        long j = this.N;
        if (!z && (arrayList = (ArrayList) upbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) upbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                upbVar.d = 0;
            } else {
                upbVar.d++;
            }
        }
        boolean z2 = this.b;
        bsb bsbVar = this.c;
        if (z2 && (hashMap = (HashMap) upbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(bsbVar.f));
        }
        if (this.P != null) {
            mpb z3 = upbVar.z(4, -1, this.N, false);
            if (bsbVar != null && bsbVar.g) {
                if (z3 instanceof gpb) {
                    ((gpb) z3).G(bsbVar.L0, this.P);
                }
                String str = bsbVar.K0;
                TLRPC.InputMedia inputMedia = bsbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.P;
                LongSparseArray longSparseArray5 = hu0.J;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    gpb gpbVar = (gpb) longSparseArray4.get(j);
                    int i2 = gpbVar.c;
                    ArrayList arrayList3 = gpbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(gpbVar.E, str)) {
                            gpbVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            jpb jpbVar = gpbVar.q;
                            cn.r(jpbVar);
                            cn.g3(jpbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = hu0.I;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (hu0Var2 = (hu0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = hu0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        gpb gpbVar2 = (gpb) arrayList4.get(i3);
                        if (gpbVar2.c == i && TextUtils.equals(gpbVar2.E, str)) {
                            gpbVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof gpb) {
                    ((gpb) z3).I(this.P);
                }
                String str2 = bsbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.P;
                LongSparseArray longSparseArray7 = hu0.J;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    gpb gpbVar3 = (gpb) longSparseArray2.get(j);
                    int i4 = gpbVar3.c;
                    ArrayList arrayList5 = gpbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(gpbVar3.E, str2)) {
                            gpbVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            jpb jpbVar2 = gpbVar3.q;
                            cn.r(jpbVar2);
                            cn.g3(jpbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = hu0.I;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (hu0Var = (hu0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = hu0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        gpb gpbVar4 = (gpb) arrayList6.get(i5);
                        if (gpbVar4.c == i && TextUtils.equals(gpbVar4.E, str2)) {
                            gpbVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.P = null;
        }
        j38.f(i).k(j38.E5, new Object[0]);
        if (bsbVar != null && !bsbVar.h && !this.d) {
            bsbVar.i(false);
            this.d = true;
        }
        j38.e().k(j38.K5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tpb.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        bsb bsbVar = this.c;
        if (bsbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = pq7.A5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((bsbVar.g || (bsbVar.n && bsbVar.t != null)) && !bsbVar.j && bsbVar.o0 == null) {
            c(null);
            return;
        }
        utb utbVar = this.c.E0;
        if (utbVar != null && utbVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.K = z;
        j38.f(this.Q.a).a(this, j38.W1);
        j38.f(this.Q.a).a(this, j38.X1);
        j38.f(this.Q.a).a(this, j38.Y1);
        j38.f(this.Q.a).a(this, j38.e2);
        j38.f(this.Q.a).a(this, j38.c2);
        j38.f(this.Q.a).a(this, j38.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = bsb.w(this.Q.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.I = new fi7(this.Q.a, tL_message, null, false, false);
            this.c.s(new spb(this, (byte) 1));
        } else {
            File w = bsb.w(this.Q.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new rpb(this, w, (byte) 2));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.Q.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            tk4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        upb upbVar = this.Q;
        int i3 = upbVar.a;
        if (i == j38.c2) {
            if (objArr[0] == this.I) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = j38.d2;
        int i5 = j38.J5;
        if (i == i4) {
            if (objArr[0] == this.I) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                j38.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.H) >= 1000.0f) {
                    this.y = longValue;
                }
                ok4.I(i3).p(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == j38.e2) {
            if (objArr[0] == this.I) {
                if (!this.b) {
                    bsb bsbVar = this.c;
                    bsbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    bsbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.M = true;
                    this.L = true;
                    upbVar.w.d(bsbVar);
                }
                b();
            }
        } else if (i == j38.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == j38.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                j38.e().k(j38.Y4, 1, xo6.M0(2131743899, null));
                b();
            }
        } else if (i == j38.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            j38.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        bsb bsbVar = this.c;
        bsbVar.getClass();
        ok4 I = ok4.I(this.Q.a);
        String str = this.e;
        boolean z = !bsbVar.K;
        long j = 0;
        if (this.s) {
            n0d n0dVar = this.J;
            if (n0dVar != null) {
                j = n0dVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (bsbVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        I.j0(str, false, z, j, i, true);
    }
}
