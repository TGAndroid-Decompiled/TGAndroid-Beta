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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Stories.recorder.StoryUploadingService;
public final class ceb implements uv7 {
    public long H;
    public xa7 I;
    public daf J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final long N;
    public xa7 O;
    public mrb P;
    public final deb Q;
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

    public ceb(deb debVar, kgb kgbVar) {
        this.Q = debVar;
        this.c = kgbVar;
        this.b = kgbVar.g;
        File file = kgbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = kgbVar.w;
        this.L = z;
        this.M = z;
        long j = kgbVar.J0;
        if (j != 0) {
            this.N = j;
        } else if (kgbVar.g) {
            this.N = kgbVar.e;
        } else {
            p5c p5cVar = kgbVar.v0;
            if (p5cVar != null && !(p5cVar instanceof y5c)) {
                this.N = fj3.m(p5cVar);
            } else {
                this.N = b6f.h(debVar.a).n;
            }
        }
    }

    public final void a() {
        deb debVar = this.Q;
        int i = debVar.a;
        boolean z = this.M;
        kgb kgbVar = this.c;
        if (z) {
            debVar.w.b(kgbVar);
            ((ArrayList) debVar.b.f(this.N)).remove(this);
        }
        this.w = true;
        if (kgbVar.D()) {
            MediaController.x().c(this.I);
        }
        og4.I(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        ft0 ft0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        ft0 ft0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        deb debVar = this.Q;
        int i = debVar.a;
        yv7.f(i).n(this, yv7.W1);
        yv7.f(i).n(this, yv7.X1);
        yv7.f(i).n(this, yv7.Y1);
        yv7.f(i).n(this, yv7.e2);
        yv7.f(i).n(this, yv7.c2);
        yv7.f(i).n(this, yv7.d2);
        boolean z = this.M;
        long j = this.N;
        if (!z && (arrayList = (ArrayList) debVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) debVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                debVar.d = 0;
            } else {
                debVar.d++;
            }
        }
        boolean z2 = this.b;
        kgb kgbVar = this.c;
        if (z2 && (hashMap = (HashMap) debVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(kgbVar.f));
        }
        if (this.P != null) {
            wdb z3 = debVar.z(4, -1, this.N, false);
            if (kgbVar != null && kgbVar.g) {
                if (z3 instanceof qdb) {
                    ((qdb) z3).G(kgbVar.L0, this.P);
                }
                String str = kgbVar.K0;
                TLRPC.InputMedia inputMedia = kgbVar.L0;
                mrb mrbVar = this.P;
                LongSparseArray longSparseArray5 = ft0.J;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    qdb qdbVar = (qdb) longSparseArray4.get(j);
                    int i2 = qdbVar.c;
                    ArrayList arrayList3 = qdbVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(qdbVar.E, str)) {
                            qdbVar.G(inputMedia, mrbVar);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            tdb tdbVar = qdbVar.q;
                            nm.r(tdbVar);
                            nm.h3(tdbVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = ft0.I;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (ft0Var2 = (ft0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = ft0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        qdb qdbVar2 = (qdb) arrayList4.get(i3);
                        if (qdbVar2.c == i && TextUtils.equals(qdbVar2.E, str)) {
                            qdbVar2.G(inputMedia, mrbVar);
                        }
                    }
                }
            } else {
                if (z3 instanceof qdb) {
                    ((qdb) z3).I(this.P);
                }
                String str2 = kgbVar.K0;
                mrb mrbVar2 = this.P;
                LongSparseArray longSparseArray7 = ft0.J;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    qdb qdbVar3 = (qdb) longSparseArray2.get(j);
                    int i4 = qdbVar3.c;
                    ArrayList arrayList5 = qdbVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(qdbVar3.E, str2)) {
                            qdbVar3.I(mrbVar2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            tdb tdbVar2 = qdbVar3.q;
                            nm.r(tdbVar2);
                            nm.h3(tdbVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = ft0.I;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (ft0Var = (ft0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = ft0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        qdb qdbVar4 = (qdb) arrayList6.get(i5);
                        if (qdbVar4.c == i && TextUtils.equals(qdbVar4.E, str2)) {
                            qdbVar4.I(mrbVar2);
                        }
                    }
                }
            }
            this.P = null;
        }
        yv7.f(i).k(yv7.E5, new Object[0]);
        if (kgbVar != null && !kgbVar.h && !this.d) {
            kgbVar.i(false);
            this.d = true;
        }
        yv7.e().k(yv7.K5, this.e);
    }

    public final void c(defpackage.p3c r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ceb.c(p3c):void");
    }

    public final void d() {
        kgb kgbVar = this.c;
        boolean z = false;
        if (kgbVar.b0) {
            ?? tLObject = new TLObject();
            TLRPC.Document document = this.c.c0;
            int i = gj7.A5;
            i3c i3cVar = new i3c((byte) 0);
            i3cVar.id = document.id;
            i3cVar.access_hash = document.access_hash;
            i3cVar.file_reference = document.file_reference;
            tLObject.doc = i3cVar;
            c(tLObject);
        } else if ((kgbVar.g || (kgbVar.n && kgbVar.t != null)) && !kgbVar.j && kgbVar.o0 == null) {
            c(null);
            return;
        }
        aib aibVar = this.c.E0;
        if (aibVar != null && aibVar.a == 1) {
            z = true;
        }
        this.K = z;
        yv7.f(this.Q.a).a(this, yv7.W1);
        yv7.f(this.Q.a).a(this, yv7.X1);
        yv7.f(this.Q.a).a(this, yv7.Y1);
        yv7.f(this.Q.a).a(this, yv7.e2);
        yv7.f(this.Q.a).a(this, yv7.c2);
        yv7.f(this.Q.a).a(this, yv7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = kgb.w(this.Q.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.I = new xa7(this.Q.a, tL_message, null, false, false);
            this.c.s(new beb(this, (byte) 1));
        } else {
            File w = kgb.w(this.Q.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new r0b(this, w, (byte) 27));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.Q.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        deb debVar = this.Q;
        int i3 = debVar.a;
        if (i == yv7.c2) {
            if (objArr[0] == this.I) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = yv7.d2;
        int i5 = yv7.J5;
        if (i == i4) {
            if (objArr[0] == this.I) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                yv7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.H) >= 1000.0f) {
                    this.y = longValue;
                }
                og4.I(i3).p(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == yv7.e2) {
            if (objArr[0] == this.I) {
                if (!this.b) {
                    kgb kgbVar = this.c;
                    kgbVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    kgbVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.M = true;
                    this.L = true;
                    debVar.w.d(kgbVar);
                }
                b();
            }
        } else if (i == yv7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((p3c) objArr[1]);
            }
        } else if (i == yv7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                yv7.e().k(yv7.Y4, 1, ki6.M0(2131743902, null));
                b();
            }
        } else if (i == yv7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            yv7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        kgb kgbVar = this.c;
        kgbVar.getClass();
        og4 I = og4.I(this.Q.a);
        String str = this.e;
        boolean z = !kgbVar.K;
        long j = 0;
        if (this.s) {
            daf dafVar = this.J;
            if (dafVar != null) {
                j = dafVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (kgbVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        I.j0(str, false, z, j, i, true);
    }
}
