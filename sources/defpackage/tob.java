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
public final class tob implements r28 {
    public long H;
    public qh7 I;
    public bzc J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final long N;
    public qh7 O;
    public TL_bots.botPreviewMedia P;
    public final uob Q;
    public final boolean b;
    public final crb c;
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

    public tob(uob uobVar, crb crbVar) {
        this.Q = uobVar;
        this.c = crbVar;
        this.b = crbVar.g;
        File file = crbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = crbVar.w;
        this.L = z;
        this.M = z;
        long j = crbVar.J0;
        if (j != 0) {
            this.N = j;
        } else if (crbVar.g) {
            this.N = crbVar.e;
        } else {
            TLRPC.InputPeer inputPeer = crbVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.N = im3.m(inputPeer);
            } else {
                this.N = yuc.h(uobVar.a).n;
            }
        }
    }

    public final void a() {
        uob uobVar = this.Q;
        int i = uobVar.a;
        boolean z = this.M;
        crb crbVar = this.c;
        if (z) {
            uobVar.w.b(crbVar);
            ((ArrayList) uobVar.b.f(this.N)).remove(this);
        }
        this.w = true;
        if (crbVar.D()) {
            MediaController.x().c(this.I);
        }
        mk4.I(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        gu0 gu0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        gu0 gu0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        uob uobVar = this.Q;
        int i = uobVar.a;
        v28.f(i).n(this, v28.W1);
        v28.f(i).n(this, v28.X1);
        v28.f(i).n(this, v28.Y1);
        v28.f(i).n(this, v28.e2);
        v28.f(i).n(this, v28.c2);
        v28.f(i).n(this, v28.d2);
        boolean z = this.M;
        long j = this.N;
        if (!z && (arrayList = (ArrayList) uobVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) uobVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                uobVar.d = 0;
            } else {
                uobVar.d++;
            }
        }
        boolean z2 = this.b;
        crb crbVar = this.c;
        if (z2 && (hashMap = (HashMap) uobVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(crbVar.f));
        }
        if (this.P != null) {
            nob z3 = uobVar.z(4, -1, this.N, false);
            if (crbVar != null && crbVar.g) {
                if (z3 instanceof hob) {
                    ((hob) z3).G(crbVar.L0, this.P);
                }
                String str = crbVar.K0;
                TLRPC.InputMedia inputMedia = crbVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.P;
                LongSparseArray longSparseArray5 = gu0.J;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    hob hobVar = (hob) longSparseArray4.get(j);
                    int i2 = hobVar.c;
                    ArrayList arrayList3 = hobVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(hobVar.E, str)) {
                            hobVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            kob kobVar = hobVar.q;
                            cn.r(kobVar);
                            cn.g3(kobVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = gu0.I;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (gu0Var2 = (gu0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = gu0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        hob hobVar2 = (hob) arrayList4.get(i3);
                        if (hobVar2.c == i && TextUtils.equals(hobVar2.E, str)) {
                            hobVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof hob) {
                    ((hob) z3).I(this.P);
                }
                String str2 = crbVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.P;
                LongSparseArray longSparseArray7 = gu0.J;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    hob hobVar3 = (hob) longSparseArray2.get(j);
                    int i4 = hobVar3.c;
                    ArrayList arrayList5 = hobVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(hobVar3.E, str2)) {
                            hobVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            kob kobVar2 = hobVar3.q;
                            cn.r(kobVar2);
                            cn.g3(kobVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = gu0.I;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (gu0Var = (gu0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = gu0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        hob hobVar4 = (hob) arrayList6.get(i5);
                        if (hobVar4.c == i && TextUtils.equals(hobVar4.E, str2)) {
                            hobVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.P = null;
        }
        v28.f(i).k(v28.E5, new Object[0]);
        if (crbVar != null && !crbVar.h && !this.d) {
            crbVar.i(false);
            this.d = true;
        }
        v28.e().k(v28.K5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tob.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        crb crbVar = this.c;
        if (crbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = cq7.A5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((crbVar.g || (crbVar.n && crbVar.t != null)) && !crbVar.j && crbVar.o0 == null) {
            c(null);
            return;
        }
        wsb wsbVar = this.c.E0;
        if (wsbVar != null && wsbVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.K = z;
        v28.f(this.Q.a).a(this, v28.W1);
        v28.f(this.Q.a).a(this, v28.X1);
        v28.f(this.Q.a).a(this, v28.Y1);
        v28.f(this.Q.a).a(this, v28.e2);
        v28.f(this.Q.a).a(this, v28.c2);
        v28.f(this.Q.a).a(this, v28.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = crb.w(this.Q.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.I = new qh7(this.Q.a, tL_message, null, false, false);
            this.c.s(new sob(this, (byte) 1));
        } else {
            File w = crb.w(this.Q.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new xab(this, w, (byte) 28));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.Q.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            rk4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uob uobVar = this.Q;
        int i3 = uobVar.a;
        if (i == v28.c2) {
            if (objArr[0] == this.I) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = v28.d2;
        int i5 = v28.J5;
        if (i == i4) {
            if (objArr[0] == this.I) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                v28.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.H) >= 1000.0f) {
                    this.y = longValue;
                }
                mk4.I(i3).p(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == v28.e2) {
            if (objArr[0] == this.I) {
                if (!this.b) {
                    crb crbVar = this.c;
                    crbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    crbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.M = true;
                    this.L = true;
                    uobVar.w.d(crbVar);
                }
                b();
            }
        } else if (i == v28.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == v28.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                v28.e().k(v28.Y4, 1, uo6.M0(2131743902, null));
                b();
            }
        } else if (i == v28.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            v28.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        crb crbVar = this.c;
        crbVar.getClass();
        mk4 I = mk4.I(this.Q.a);
        String str = this.e;
        boolean z = !crbVar.K;
        long j = 0;
        if (this.s) {
            bzc bzcVar = this.J;
            if (bzcVar != null) {
                j = bzcVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (crbVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        I.j0(str, false, z, j, i, true);
    }
}
