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
public final class s8b implements ss7 {
    public long H;
    public z77 I;
    public bmf J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final long N;
    public z77 O;
    public wmb P;
    public final t8b Q;
    public final boolean b;
    public final bbb c;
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

    public s8b(t8b t8bVar, bbb bbbVar) {
        this.Q = t8bVar;
        this.c = bbbVar;
        this.b = bbbVar.g;
        File file = bbbVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = bbbVar.w;
        this.L = z;
        this.M = z;
        long j = bbbVar.J0;
        if (j != 0) {
            this.N = j;
        } else if (bbbVar.g) {
            this.N = bbbVar.e;
        } else {
            h4c h4cVar = bbbVar.v0;
            if (h4cVar != null && !(h4cVar instanceof q4c)) {
                this.N = nth.m(h4cVar);
            } else {
                this.N = zhf.h(t8bVar.a).n;
            }
        }
    }

    public final void a() {
        t8b t8bVar = this.Q;
        int i = t8bVar.a;
        boolean z = this.M;
        bbb bbbVar = this.c;
        if (z) {
            t8bVar.w.b(bbbVar);
            ((ArrayList) t8bVar.b.f(this.N)).remove(this);
        }
        this.w = true;
        if (bbbVar.D()) {
            MediaController.x().c(this.I);
        }
        le4.I(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        us0 us0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        us0 us0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        t8b t8bVar = this.Q;
        int i = t8bVar.a;
        ws7.f(i).n(this, ws7.W1);
        ws7.f(i).n(this, ws7.X1);
        ws7.f(i).n(this, ws7.Y1);
        ws7.f(i).n(this, ws7.e2);
        ws7.f(i).n(this, ws7.c2);
        ws7.f(i).n(this, ws7.d2);
        boolean z = this.M;
        long j = this.N;
        if (!z && (arrayList = (ArrayList) t8bVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) t8bVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                t8bVar.d = 0;
            } else {
                t8bVar.d++;
            }
        }
        boolean z2 = this.b;
        bbb bbbVar = this.c;
        if (z2 && (hashMap = (HashMap) t8bVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(bbbVar.f));
        }
        if (this.P != null) {
            l8b z3 = t8bVar.z(4, -1, this.N, false);
            if (bbbVar != null && bbbVar.g) {
                if (z3 instanceof f8b) {
                    ((f8b) z3).G(bbbVar.L0, this.P);
                }
                String str = bbbVar.K0;
                v2c v2cVar = bbbVar.L0;
                wmb wmbVar = this.P;
                LongSparseArray longSparseArray5 = us0.J;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    f8b f8bVar = (f8b) longSparseArray4.get(j);
                    int i2 = f8bVar.c;
                    ArrayList arrayList3 = f8bVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(f8bVar.E, str)) {
                            f8bVar.G(v2cVar, wmbVar);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            i8b i8bVar = f8bVar.q;
                            pm.r(i8bVar);
                            pm.h3(i8bVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = us0.I;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (us0Var2 = (us0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = us0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        f8b f8bVar2 = (f8b) arrayList4.get(i3);
                        if (f8bVar2.c == i && TextUtils.equals(f8bVar2.E, str)) {
                            f8bVar2.G(v2cVar, wmbVar);
                        }
                    }
                }
            } else {
                if (z3 instanceof f8b) {
                    ((f8b) z3).I(this.P);
                }
                String str2 = bbbVar.K0;
                wmb wmbVar2 = this.P;
                LongSparseArray longSparseArray7 = us0.J;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    f8b f8bVar3 = (f8b) longSparseArray2.get(j);
                    int i4 = f8bVar3.c;
                    ArrayList arrayList5 = f8bVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(f8bVar3.E, str2)) {
                            f8bVar3.I(wmbVar2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            i8b i8bVar2 = f8bVar3.q;
                            pm.r(i8bVar2);
                            pm.h3(i8bVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = us0.I;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (us0Var = (us0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = us0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        f8b f8bVar4 = (f8b) arrayList6.get(i5);
                        if (f8bVar4.c == i && TextUtils.equals(f8bVar4.E, str2)) {
                            f8bVar4.I(wmbVar2);
                        }
                    }
                }
            }
            this.P = null;
        }
        ws7.f(i).k(ws7.E5, new Object[0]);
        if (bbbVar != null && !bbbVar.h && !this.d) {
            bbbVar.i(false);
            this.d = true;
        }
        ws7.e().k(ws7.K5, this.e);
    }

    public final void c(defpackage.k1c r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s8b.c(k1c):void");
    }

    public final void d() {
        bbb bbbVar = this.c;
        boolean z = false;
        if (bbbVar.b0) {
            ?? tLObject = new TLObject();
            TLRPC.Document document = this.c.c0;
            int i = gg7.A5;
            d1c d1cVar = new d1c((byte) 0);
            d1cVar.id = document.id;
            d1cVar.access_hash = document.access_hash;
            d1cVar.file_reference = document.file_reference;
            tLObject.doc = d1cVar;
            c(tLObject);
        } else if ((bbbVar.g || (bbbVar.n && bbbVar.t != null)) && !bbbVar.j && bbbVar.o0 == null) {
            c(null);
            return;
        }
        rcb rcbVar = this.c.E0;
        if (rcbVar != null && rcbVar.a == 1) {
            z = true;
        }
        this.K = z;
        ws7.f(this.Q.a).a(this, ws7.W1);
        ws7.f(this.Q.a).a(this, ws7.X1);
        ws7.f(this.Q.a).a(this, ws7.Y1);
        ws7.f(this.Q.a).a(this, ws7.e2);
        ws7.f(this.Q.a).a(this, ws7.c2);
        ws7.f(this.Q.a).a(this, ws7.d2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            fac facVar = new fac();
            facVar.id = 1;
            String absolutePath = bbb.w(this.Q.a, "mp4").getAbsolutePath();
            facVar.attachPath = absolutePath;
            this.e = absolutePath;
            this.I = new z77(this.Q.a, facVar, null, false, false);
            this.c.s(new r8b(this, (byte) 1));
        } else {
            File w = bbb.w(this.Q.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.b(new q8b(this, w, (byte) 2));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.Q.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        t8b t8bVar = this.Q;
        int i3 = t8bVar.a;
        if (i == ws7.c2) {
            if (objArr[0] == this.I) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = ws7.d2;
        int i5 = ws7.J5;
        if (i == i4) {
            if (objArr[0] == this.I) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                ws7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.H) >= 1000.0f) {
                    this.y = longValue;
                }
                le4.I(i3).p(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == ws7.e2) {
            if (objArr[0] == this.I) {
                if (!this.b) {
                    bbb bbbVar = this.c;
                    bbbVar.w = true;
                    ?? tLObject = new TLObject();
                    bbbVar.x = tLObject;
                    tLObject.code = 400;
                    tLObject.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.M = true;
                    this.L = true;
                    t8bVar.w.d(bbbVar);
                }
                b();
            }
        } else if (i == ws7.W1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((k1c) objArr[1]);
            }
        } else if (i == ws7.X1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                ws7.e().k(ws7.Y4, 1, rf6.M0(2131743866, null));
                b();
            }
        } else if (i == ws7.Y1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            ws7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        bbb bbbVar = this.c;
        bbbVar.getClass();
        le4 I = le4.I(this.Q.a);
        String str = this.e;
        boolean z = !bbbVar.K;
        long j = 0;
        if (this.s) {
            bmf bmfVar = this.J;
            if (bmfVar != null) {
                j = bmfVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (bbbVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        I.j0(str, false, z, j, i, true);
    }
}
