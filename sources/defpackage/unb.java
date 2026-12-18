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
public final class unb implements r18 {
    public long H;
    public ug7 I;
    public byc J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final long N;
    public ug7 O;
    public TL_bots.botPreviewMedia P;
    public final vnb Q;
    public final boolean b;
    public final aqb c;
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

    public unb(vnb vnbVar, aqb aqbVar) {
        this.Q = vnbVar;
        this.c = aqbVar;
        this.b = aqbVar.g;
        File file = aqbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = aqbVar.w;
        this.L = z;
        this.M = z;
        long j = aqbVar.J0;
        if (j != 0) {
            this.N = j;
        } else if (aqbVar.g) {
            this.N = aqbVar.e;
        } else {
            TLRPC.InputPeer inputPeer = aqbVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.N = gl3.m(inputPeer);
            } else {
                this.N = ztc.h(vnbVar.a).n;
            }
        }
    }

    public final void a() {
        vnb vnbVar = this.Q;
        int i = vnbVar.a;
        boolean z = this.M;
        aqb aqbVar = this.c;
        if (z) {
            vnbVar.w.b(aqbVar);
            ((ArrayList) vnbVar.b.f(this.N)).remove(this);
        }
        this.w = true;
        if (aqbVar.D()) {
            MediaController.x().c(this.I);
        }
        kj4.H(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        ht0 ht0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        ht0 ht0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        vnb vnbVar = this.Q;
        int i = vnbVar.a;
        v18.f(i).n(this, v18.W1);
        v18.f(i).n(this, v18.X1);
        v18.f(i).n(this, v18.Y1);
        v18.f(i).n(this, v18.e2);
        v18.f(i).n(this, v18.c2);
        v18.f(i).n(this, v18.d2);
        boolean z = this.M;
        long j = this.N;
        if (!z && (arrayList = (ArrayList) vnbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) vnbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                vnbVar.d = 0;
            } else {
                vnbVar.d++;
            }
        }
        boolean z2 = this.b;
        aqb aqbVar = this.c;
        if (z2 && (hashMap = (HashMap) vnbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(aqbVar.f));
        }
        if (this.P != null) {
            onb z3 = vnbVar.z(4, -1, this.N, false);
            if (aqbVar != null && aqbVar.g) {
                if (z3 instanceof inb) {
                    ((inb) z3).G(aqbVar.L0, this.P);
                }
                String str = aqbVar.K0;
                TLRPC.InputMedia inputMedia = aqbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.P;
                LongSparseArray longSparseArray5 = ht0.J;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    inb inbVar = (inb) longSparseArray4.get(j);
                    int i2 = inbVar.c;
                    ArrayList arrayList3 = inbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(inbVar.E, str)) {
                            inbVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            lnb lnbVar = inbVar.q;
                            cm.r(lnbVar);
                            cm.f3(lnbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = ht0.I;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (ht0Var2 = (ht0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = ht0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        inb inbVar2 = (inb) arrayList4.get(i3);
                        if (inbVar2.c == i && TextUtils.equals(inbVar2.E, str)) {
                            inbVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof inb) {
                    ((inb) z3).I(this.P);
                }
                String str2 = aqbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.P;
                LongSparseArray longSparseArray7 = ht0.J;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    inb inbVar3 = (inb) longSparseArray2.get(j);
                    int i4 = inbVar3.c;
                    ArrayList arrayList5 = inbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(inbVar3.E, str2)) {
                            inbVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            lnb lnbVar2 = inbVar3.q;
                            cm.r(lnbVar2);
                            cm.f3(lnbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = ht0.I;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (ht0Var = (ht0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = ht0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        inb inbVar4 = (inb) arrayList6.get(i5);
                        if (inbVar4.c == i && TextUtils.equals(inbVar4.E, str2)) {
                            inbVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.P = null;
        }
        v18.f(i).k(v18.A5, new Object[0]);
        if (aqbVar != null && !aqbVar.h && !this.d) {
            aqbVar.i(false);
            this.d = true;
        }
        v18.e().k(v18.G5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.unb.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        aqb aqbVar = this.c;
        if (aqbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = ep7.z5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((aqbVar.g || (aqbVar.n && aqbVar.t != null)) && !aqbVar.j && aqbVar.o0 == null) {
            c(null);
            return;
        }
        srb srbVar = this.c.E0;
        if (srbVar != null && srbVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.K = z;
        v18.f(this.Q.a).a(this, v18.W1);
        v18.f(this.Q.a).a(this, v18.X1);
        v18.f(this.Q.a).a(this, v18.Y1);
        v18.f(this.Q.a).a(this, v18.e2);
        v18.f(this.Q.a).a(this, v18.c2);
        v18.f(this.Q.a).a(this, v18.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = aqb.w(this.Q.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.I = new ug7(this.Q.a, tL_message, null, false, false);
            this.c.s(new tnb(this, (byte) 1));
        } else {
            File w = aqb.w(this.Q.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new gab(this, w, (byte) 23));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.Q.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vnb vnbVar = this.Q;
        int i3 = vnbVar.a;
        if (i == v18.c2) {
            if (objArr[0] == this.I) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = v18.d2;
        int i5 = v18.F5;
        if (i == i4) {
            if (objArr[0] == this.I) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                v18.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.H) >= 1000.0f) {
                    this.y = longValue;
                }
                kj4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == v18.e2) {
            if (objArr[0] == this.I) {
                if (!this.b) {
                    aqb aqbVar = this.c;
                    aqbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    aqbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.M = true;
                    this.L = true;
                    vnbVar.w.d(aqbVar);
                }
                b();
            }
        } else if (i == v18.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == v18.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                v18.e().k(v18.U4, 1, on6.M0(2131743973, null));
                b();
            }
        } else if (i == v18.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            v18.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        aqb aqbVar = this.c;
        aqbVar.getClass();
        kj4 H = kj4.H(this.Q.a);
        String str = this.e;
        boolean z = !aqbVar.K;
        long j = 0;
        if (this.s) {
            byc bycVar = this.J;
            if (bycVar != null) {
                j = bycVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (aqbVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        H.i0(str, false, z, j, i, true);
    }
}
