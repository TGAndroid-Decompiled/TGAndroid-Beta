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
import org.telegram.ui.Stories.recorder.StoryUploadingService;
public final class mpb implements a38 {
    public long H;
    public vh7 I;
    public sje J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final long N;
    public vh7 O;
    public q1c P;
    public final npb Q;
    public final boolean b;
    public final urb c;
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

    public mpb(npb npbVar, urb urbVar) {
        this.Q = npbVar;
        this.c = urbVar;
        this.b = urbVar.g;
        File file = urbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = urbVar.w;
        this.L = z;
        this.M = z;
        long j = urbVar.J0;
        if (j != 0) {
            this.N = j;
        } else if (urbVar.g) {
            this.N = urbVar.e;
        } else {
            TLRPC.InputPeer inputPeer = urbVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.N = dm3.m(inputPeer);
            } else {
                this.N = mfe.h(npbVar.a).n;
            }
        }
    }

    public final void a() {
        npb npbVar = this.Q;
        int i = npbVar.a;
        boolean z = this.M;
        urb urbVar = this.c;
        if (z) {
            npbVar.w.b(urbVar);
            ((ArrayList) npbVar.b.f(this.N)).remove(this);
        }
        this.w = true;
        if (urbVar.D()) {
            MediaController.x().c(this.I);
        }
        hk4.I(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        cu0 cu0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        cu0 cu0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        npb npbVar = this.Q;
        int i = npbVar.a;
        e38.f(i).n(this, e38.W1);
        e38.f(i).n(this, e38.X1);
        e38.f(i).n(this, e38.Y1);
        e38.f(i).n(this, e38.e2);
        e38.f(i).n(this, e38.c2);
        e38.f(i).n(this, e38.d2);
        boolean z = this.M;
        long j = this.N;
        if (!z && (arrayList = (ArrayList) npbVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) npbVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                npbVar.d = 0;
            } else {
                npbVar.d++;
            }
        }
        boolean z2 = this.b;
        urb urbVar = this.c;
        if (z2 && (hashMap = (HashMap) npbVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(urbVar.f));
        }
        if (this.P != null) {
            fpb z3 = npbVar.z(4, -1, this.N, false);
            if (urbVar != null && urbVar.g) {
                if (z3 instanceof zob) {
                    ((zob) z3).G(urbVar.L0, this.P);
                }
                String str = urbVar.K0;
                TLRPC.InputMedia inputMedia = urbVar.L0;
                q1c q1cVar = this.P;
                LongSparseArray longSparseArray5 = cu0.J;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    zob zobVar = (zob) longSparseArray4.get(j);
                    int i2 = zobVar.c;
                    ArrayList arrayList3 = zobVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(zobVar.E, str)) {
                            zobVar.G(inputMedia, q1cVar);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            cpb cpbVar = zobVar.q;
                            an.r(cpbVar);
                            an.h3(cpbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = cu0.I;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (cu0Var2 = (cu0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = cu0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        zob zobVar2 = (zob) arrayList4.get(i3);
                        if (zobVar2.c == i && TextUtils.equals(zobVar2.E, str)) {
                            zobVar2.G(inputMedia, q1cVar);
                        }
                    }
                }
            } else {
                if (z3 instanceof zob) {
                    ((zob) z3).I(this.P);
                }
                String str2 = urbVar.K0;
                q1c q1cVar2 = this.P;
                LongSparseArray longSparseArray7 = cu0.J;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    zob zobVar3 = (zob) longSparseArray2.get(j);
                    int i4 = zobVar3.c;
                    ArrayList arrayList5 = zobVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(zobVar3.E, str2)) {
                            zobVar3.I(q1cVar2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            cpb cpbVar2 = zobVar3.q;
                            an.r(cpbVar2);
                            an.h3(cpbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = cu0.I;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (cu0Var = (cu0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = cu0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        zob zobVar4 = (zob) arrayList6.get(i5);
                        if (zobVar4.c == i && TextUtils.equals(zobVar4.E, str2)) {
                            zobVar4.I(q1cVar2);
                        }
                    }
                }
            }
            this.P = null;
        }
        e38.f(i).k(e38.E5, new Object[0]);
        if (urbVar != null && !urbVar.h && !this.d) {
            urbVar.i(false);
            this.d = true;
        }
        e38.e().k(e38.K5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mpb.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        urb urbVar = this.c;
        if (urbVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = kq7.A5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((urbVar.g || (urbVar.n && urbVar.t != null)) && !urbVar.j && urbVar.o0 == null) {
            c(null);
            return;
        }
        ntb ntbVar = this.c.E0;
        if (ntbVar != null && ntbVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.K = z;
        e38.f(this.Q.a).a(this, e38.W1);
        e38.f(this.Q.a).a(this, e38.X1);
        e38.f(this.Q.a).a(this, e38.Y1);
        e38.f(this.Q.a).a(this, e38.e2);
        e38.f(this.Q.a).a(this, e38.c2);
        e38.f(this.Q.a).a(this, e38.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = urb.w(this.Q.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.I = new vh7(this.Q.a, tL_message, null, false, false);
            this.c.s(new kpb(this, (byte) 1));
        } else {
            File w = urb.w(this.Q.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new lpb(this, w, (byte) 0));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.Q.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        npb npbVar = this.Q;
        int i3 = npbVar.a;
        if (i == e38.c2) {
            if (objArr[0] == this.I) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = e38.d2;
        int i5 = e38.J5;
        if (i == i4) {
            if (objArr[0] == this.I) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                e38.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.H) >= 1000.0f) {
                    this.y = longValue;
                }
                hk4.I(i3).p(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == e38.e2) {
            if (objArr[0] == this.I) {
                if (!this.b) {
                    urb urbVar = this.c;
                    urbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    urbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.M = true;
                    this.L = true;
                    npbVar.w.d(urbVar);
                }
                b();
            }
        } else if (i == e38.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == e38.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                e38.e().k(e38.Y4, 1, qo6.M0(2131743902, null));
                b();
            }
        } else if (i == e38.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            e38.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        urb urbVar = this.c;
        urbVar.getClass();
        hk4 I = hk4.I(this.Q.a);
        String str = this.e;
        boolean z = !urbVar.K;
        long j = 0;
        if (this.s) {
            sje sjeVar = this.J;
            if (sjeVar != null) {
                j = sjeVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (urbVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        I.j0(str, false, z, j, i, true);
    }
}
