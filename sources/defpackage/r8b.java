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
public final class r8b implements ap7 {
    public long E;
    public y57 F;
    public fhc G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final long K;
    public y57 L;
    public TL_bots.botPreviewMedia M;
    public final s8b N;
    public final boolean b;
    public final rab c;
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

    public r8b(s8b s8bVar, rab rabVar) {
        this.N = s8bVar;
        this.c = rabVar;
        this.b = rabVar.g;
        File file = rabVar.N0;
        if (file != null) {
            this.f = file.getAbsolutePath();
        }
        boolean z = rabVar.w;
        this.I = z;
        this.J = z;
        long j = rabVar.J0;
        if (j != 0) {
            this.K = j;
        } else if (rabVar.g) {
            this.K = rabVar.e;
        } else {
            TLRPC.InputPeer inputPeer = rabVar.v0;
            if (inputPeer != null && !(inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                this.K = fg3.m(inputPeer);
            } else {
                this.K = pdc.h(s8bVar.a).n;
            }
        }
    }

    public final void a() {
        s8b s8bVar = this.N;
        int i = s8bVar.a;
        boolean z = this.J;
        rab rabVar = this.c;
        if (z) {
            s8bVar.w.b(rabVar);
            ((ArrayList) s8bVar.b.f(this.K)).remove(this);
        }
        this.w = true;
        if (rabVar.D()) {
            MediaController.z().d(this.F);
        }
        tc4.H(i).b(this.e, false);
        if (this.x >= 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.x, true);
        }
        b();
    }

    public final void b() {
        LongSparseArray longSparseArray;
        kr0 kr0Var;
        LongSparseArray longSparseArray2;
        LongSparseArray longSparseArray3;
        kr0 kr0Var2;
        LongSparseArray longSparseArray4;
        HashMap hashMap;
        ArrayList arrayList;
        s8b s8bVar = this.N;
        int i = s8bVar.a;
        ep7.f(i).n(this, ep7.U1);
        ep7.f(i).n(this, ep7.V1);
        ep7.f(i).n(this, ep7.W1);
        ep7.f(i).n(this, ep7.c2);
        ep7.f(i).n(this, ep7.a2);
        ep7.f(i).n(this, ep7.b2);
        boolean z = this.J;
        long j = this.K;
        if (!z && (arrayList = (ArrayList) s8bVar.b.f(j)) != null) {
            arrayList.remove(this);
        }
        ArrayList arrayList2 = (ArrayList) s8bVar.c.f(j);
        if (arrayList2 != null) {
            arrayList2.remove(this);
            if (arrayList2.isEmpty()) {
                s8bVar.d = 0;
            } else {
                s8bVar.d++;
            }
        }
        boolean z2 = this.b;
        rab rabVar = this.c;
        if (z2 && (hashMap = (HashMap) s8bVar.e.f(j)) != null) {
            hashMap.remove(Integer.valueOf(rabVar.f));
        }
        if (this.M != null) {
            l8b z3 = s8bVar.z(4, -1, this.K, false);
            if (rabVar != null && rabVar.g) {
                if (z3 instanceof f8b) {
                    ((f8b) z3).G(rabVar.L0, this.M);
                }
                String str = rabVar.K0;
                TLRPC.InputMedia inputMedia = rabVar.L0;
                TL_bots.botPreviewMedia botpreviewmedia = this.M;
                LongSparseArray longSparseArray5 = kr0.G;
                if (longSparseArray5 != null && (longSparseArray4 = (LongSparseArray) longSparseArray5.get(i)) != null) {
                    f8b f8bVar = (f8b) longSparseArray4.get(j);
                    int i2 = f8bVar.c;
                    ArrayList arrayList3 = f8bVar.G;
                    if (i2 == i) {
                        if (TextUtils.equals(f8bVar.E, str)) {
                            f8bVar.G(inputMedia, botpreviewmedia);
                        } else if (!TextUtils.isEmpty(str) && !arrayList3.contains(str)) {
                            arrayList3.add(str);
                            i8b i8bVar = f8bVar.q;
                            gl.r(i8bVar);
                            gl.d3(i8bVar);
                        }
                    }
                }
                LongSparseArray longSparseArray6 = kr0.F;
                if (longSparseArray6 != null && (longSparseArray3 = (LongSparseArray) longSparseArray6.get(i)) != null && (kr0Var2 = (kr0) longSparseArray3.get(j)) != null) {
                    ArrayList arrayList4 = kr0Var2.f;
                    for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                        f8b f8bVar2 = (f8b) arrayList4.get(i3);
                        if (f8bVar2.c == i && TextUtils.equals(f8bVar2.E, str)) {
                            f8bVar2.G(inputMedia, botpreviewmedia);
                        }
                    }
                }
            } else {
                if (z3 instanceof f8b) {
                    ((f8b) z3).I(this.M);
                }
                String str2 = rabVar.K0;
                TL_bots.botPreviewMedia botpreviewmedia2 = this.M;
                LongSparseArray longSparseArray7 = kr0.G;
                if (longSparseArray7 != null && (longSparseArray2 = (LongSparseArray) longSparseArray7.get(i)) != null) {
                    f8b f8bVar3 = (f8b) longSparseArray2.get(j);
                    int i4 = f8bVar3.c;
                    ArrayList arrayList5 = f8bVar3.G;
                    if (i4 == i) {
                        if (TextUtils.equals(f8bVar3.E, str2)) {
                            f8bVar3.I(botpreviewmedia2);
                        } else if (!TextUtils.isEmpty(str2) && !arrayList5.contains(str2)) {
                            arrayList5.add(str2);
                            i8b i8bVar2 = f8bVar3.q;
                            gl.r(i8bVar2);
                            gl.d3(i8bVar2);
                        }
                    }
                }
                LongSparseArray longSparseArray8 = kr0.F;
                if (longSparseArray8 != null && (longSparseArray = (LongSparseArray) longSparseArray8.get(i)) != null && (kr0Var = (kr0) longSparseArray.get(j)) != null) {
                    ArrayList arrayList6 = kr0Var.f;
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        f8b f8bVar4 = (f8b) arrayList6.get(i5);
                        if (f8bVar4.c == i && TextUtils.equals(f8bVar4.E, str2)) {
                            f8bVar4.I(botpreviewmedia2);
                        }
                    }
                }
            }
            this.M = null;
        }
        ep7.f(i).k(ep7.y5, new Object[0]);
        if (rabVar != null && !rabVar.h && !this.d) {
            rabVar.i(false);
            this.d = true;
        }
        ep7.e().k(ep7.E5, this.e);
    }

    public final void c(org.telegram.tgnet.TLRPC.InputFile r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r8b.c(org.telegram.tgnet.TLRPC$InputFile):void");
    }

    public final void d() {
        boolean z;
        rab rabVar = this.c;
        if (rabVar.b0) {
            TLRPC.TL_inputFileStoryDocument tL_inputFileStoryDocument = new TLRPC.TL_inputFileStoryDocument();
            TLRPC.Document document = this.c.c0;
            int i = ce7.s5;
            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
            tL_inputDocument.id = document.id;
            tL_inputDocument.access_hash = document.access_hash;
            tL_inputDocument.file_reference = document.file_reference;
            tL_inputFileStoryDocument.doc = tL_inputDocument;
            c(tL_inputFileStoryDocument);
        } else if ((rabVar.g || (rabVar.n && rabVar.t != null)) && !rabVar.j && rabVar.o0 == null) {
            c(null);
            return;
        }
        mcb mcbVar = this.c.E0;
        if (mcbVar != null && mcbVar.a == 1) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        ep7.f(this.N.a).a(this, ep7.U1);
        ep7.f(this.N.a).a(this, ep7.V1);
        ep7.f(this.N.a).a(this, ep7.W1);
        ep7.f(this.N.a).a(this, ep7.c2);
        ep7.f(this.N.a).a(this, ep7.a2);
        ep7.f(this.N.a).a(this, ep7.b2);
        boolean D = this.c.D();
        this.s = D;
        if (D) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.id = 1;
            String absolutePath = rab.w(this.N.a, "mp4").getAbsolutePath();
            tL_message.attachPath = absolutePath;
            this.e = absolutePath;
            this.F = new y57(this.N.a, tL_message, null, false, false);
            this.c.s(new q8b(this, (byte) 1));
        } else {
            File w = rab.w(this.N.a, "jpg");
            this.e = w.getAbsolutePath();
            Utilities.i.c(new h0b(this, w, (byte) 14));
        }
        Intent intent = new Intent(a.b, StoryUploadingService.class);
        intent.putExtra("path", this.e);
        intent.putExtra("currentAccount", this.N.a);
        try {
            a.b.startService(intent);
        } catch (Throwable th) {
            yc4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s8b s8bVar = this.N;
        int i3 = s8bVar.a;
        if (i == ep7.a2) {
            if (objArr[0] == this.F) {
                this.e = (String) objArr[1];
                e();
                return;
            }
            return;
        }
        int i4 = ep7.b2;
        int i5 = ep7.D5;
        if (i == i4) {
            if (objArr[0] == this.F) {
                String str = (String) objArr[1];
                long longValue = ((Long) objArr[2]).longValue();
                long longValue2 = ((Long) objArr[3]).longValue();
                float floatValue = ((Float) objArr[4]).floatValue();
                this.n = floatValue;
                this.h = (this.r * 0.7f) + (floatValue * 0.3f);
                ep7.f(i3).k(i5, this.e, Float.valueOf(this.h));
                if (this.y < 0 && this.n * ((float) this.E) >= 1000.0f) {
                    this.y = longValue;
                }
                tc4.H(i3).o(str, false, Math.max(1L, longValue), longValue2, Float.valueOf(this.n));
                if (longValue2 > 0 && this.y < 0) {
                    this.y = longValue2;
                }
            }
        } else if (i == ep7.c2) {
            if (objArr[0] == this.F) {
                if (!this.b) {
                    rab rabVar = this.c;
                    rabVar.w = true;
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    rabVar.x = tL_error;
                    tL_error.code = 400;
                    tL_error.text = "FILE_PREPARE_FAILED";
                    this.d = true;
                    this.J = true;
                    this.I = true;
                    s8bVar.w.d(rabVar);
                }
                b();
            }
        } else if (i == ep7.U1) {
            String str2 = (String) objArr[0];
            String str3 = this.e;
            if (str3 != null && str2.equals(str3)) {
                c((TLRPC.InputFile) objArr[1]);
            }
        } else if (i == ep7.V1) {
            String str4 = (String) objArr[0];
            String str5 = this.e;
            if (str5 != null && str4.equals(str5)) {
                ep7.e().k(ep7.S4, 1, sc6.M0(2131744098, null));
                b();
            }
        } else if (i == ep7.W1 && ((String) objArr[0]).equals(this.e)) {
            float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
            this.r = min;
            this.h = (min * 0.7f) + (this.n * 0.3f);
            ep7.f(i3).k(i5, this.e, Float.valueOf(this.h));
        }
    }

    public final void e() {
        int i;
        rab rabVar = this.c;
        rabVar.getClass();
        tc4 H = tc4.H(this.N.a);
        String str = this.e;
        boolean z = !rabVar.K;
        long j = 0;
        if (this.s) {
            fhc fhcVar = this.G;
            if (fhcVar != null) {
                j = fhcVar.q;
            }
            j = Math.max(1, (int) j);
        }
        if (rabVar.K) {
            i = 33554432;
        } else {
            i = 16777216;
        }
        H.h0(str, false, z, j, i, true);
    }
}
