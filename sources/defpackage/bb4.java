package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.media.metrics.LogSessionId;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.support.v4.media.session.c;
import android.text.Editable;
import android.util.Log;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
public final class bb4 implements rs5, tc9, du4, mq9, uc9, t95, if9, ui6, xv9, zzc {
    public final byte a;
    public Object b;
    public Object c;

    public bb4(byte b) {
        this.a = b;
        switch (b) {
            case 17:
                this.b = new AtomicInteger();
                this.c = new AtomicInteger();
                return;
            default:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                return;
        }
    }

    public static bb4 n(int i, boolean z, byte[] bArr, byte[] bArr2) {
        int i2;
        byte[] byteArray;
        bb4 bb4Var = new bb4((byte) 14, false);
        if (bArr != null && bArr.length != 0) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return bb4Var;
                }
                SerializedData serializedData = new SerializedData();
                serializedData.writeBytes(bArr2, 0, 16);
                serializedData.writeBytes(bArr, i2, 36);
                byte[] byteArray2 = serializedData.toByteArray();
                Pattern pattern = Utilities.a;
                byte[] o = Utilities.o(byteArray2.length, byteArray2);
                serializedData.cleanup();
                SerializedData serializedData2 = new SerializedData();
                serializedData2.writeBytes(bArr, i2 + 40, 36);
                serializedData2.writeBytes(bArr2, 0, 16);
                byte[] o2 = Utilities.o(byteArray.length, serializedData2.toByteArray());
                serializedData2.cleanup();
                SerializedData serializedData3 = new SerializedData();
                serializedData3.writeBytes(o, 0, 8);
                serializedData3.writeBytes(o2, 8, 16);
                serializedData3.writeBytes(o, 24, 8);
                bb4Var.b = serializedData3.toByteArray();
                serializedData3.cleanup();
                SerializedData serializedData4 = new SerializedData();
                serializedData4.writeBytes(o2, 0, 8);
                serializedData4.writeBytes(o, 8, 16);
                serializedData4.writeBytes(o2, 24, 8);
                bb4Var.c = serializedData4.toByteArray();
                serializedData4.cleanup();
                return bb4Var;
            }
            SerializedData serializedData5 = new SerializedData();
            serializedData5.writeBytes(bArr2);
            serializedData5.writeBytes(bArr, i2, 32);
            byte[] n = Utilities.n(serializedData5.toByteArray());
            serializedData5.cleanup();
            SerializedData serializedData6 = new SerializedData();
            serializedData6.writeBytes(bArr, i2 + 32, 16);
            serializedData6.writeBytes(bArr2);
            serializedData6.writeBytes(bArr, i2 + 48, 16);
            byte[] n2 = Utilities.n(serializedData6.toByteArray());
            serializedData6.cleanup();
            SerializedData serializedData7 = new SerializedData();
            serializedData7.writeBytes(bArr, i2 + 64, 32);
            serializedData7.writeBytes(bArr2);
            byte[] n3 = Utilities.n(serializedData7.toByteArray());
            serializedData7.cleanup();
            SerializedData serializedData8 = new SerializedData();
            serializedData8.writeBytes(bArr2);
            serializedData8.writeBytes(bArr, i2 + 96, 32);
            byte[] n4 = Utilities.n(serializedData8.toByteArray());
            serializedData8.cleanup();
            SerializedData serializedData9 = new SerializedData();
            serializedData9.writeBytes(n, 0, 8);
            serializedData9.writeBytes(n2, 8, 12);
            serializedData9.writeBytes(n3, 4, 12);
            bb4Var.b = serializedData9.toByteArray();
            serializedData9.cleanup();
            SerializedData serializedData10 = new SerializedData();
            serializedData10.writeBytes(n, 8, 12);
            serializedData10.writeBytes(n2, 0, 8);
            serializedData10.writeBytes(n3, 16, 4);
            serializedData10.writeBytes(n4, 0, 8);
            bb4Var.c = serializedData10.toByteArray();
            serializedData10.cleanup();
            return bb4Var;
        }
        bb4Var.c = null;
        bb4Var.b = null;
        return bb4Var;
    }

    public final void A() {
        kl2 kl2Var = (kl2) this.b;
        kl2Var.getClass();
        try {
            pcf pcfVar = (pcf) kl2Var.a;
            pcfVar.V(pcfVar.R(), 1);
            ((jb5) this.c).c.remove(kl2Var);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    @Override
    public final void A0() {
        sr8 sr8Var = (sr8) this.c;
        if (sr8Var.w0 != null) {
            sr8Var.n0(null, true);
        }
        sr8Var.P0.setViewHidden(true);
    }

    public final void B(int i) {
        kl2 kl2Var = (kl2) this.b;
        kl2Var.getClass();
        try {
            pcf pcfVar = (pcf) kl2Var.a;
            Parcel R = pcfVar.R();
            R.writeInt(i);
            pcfVar.V(R, 11);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void C(double d) {
        kl2 kl2Var = (kl2) this.b;
        kl2Var.getClass();
        try {
            pcf pcfVar = (pcf) kl2Var.a;
            Parcel R = pcfVar.R();
            R.writeDouble(d);
            pcfVar.V(R, 5);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    @Override
    public final void D() {
        ((hp8) this.b).run();
    }

    @Override
    public final void E() {
        wb wbVar = ((sr8) this.c).B0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override
    public final void F(yv9 yv9Var, int i, int i2) {
        k4c F0;
        cv9 cv9Var = (cv9) this.b;
        if (!((dv9) this.c).d && i != i2 && (F0 = cv9Var.F0()) != null) {
            if (!F0.w() || F0.W != cv9Var.X0()) {
                yv9Var.post(new h11(this, yv9Var, i2, F0, cv9Var, i));
            }
        }
    }

    @Override
    public final void F1(yv9 yv9Var) {
        ((cv9) this.b).q();
    }

    @Override
    public final void G() {
        sr8 sr8Var = (sr8) this.c;
        if (sr8Var.O0) {
            sr8Var.O0 = false;
            return;
        }
        sr8Var.X0.b(1);
        sr8Var.s((v21) v21.a.get(0));
    }

    public final void H(int i) {
        kl2 kl2Var = (kl2) this.b;
        kl2Var.getClass();
        try {
            pcf pcfVar = (pcf) kl2Var.a;
            Parcel R = pcfVar.R();
            R.writeInt(i);
            pcfVar.V(R, 9);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void I(x67 x67Var) {
        if (x67Var != null) {
            if (!((Set) this.c).remove(x67Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(x67Var);
                return;
            } finally {
                x67Var.f(null);
            }
        }
        nn6.k("callback must not be null");
    }

    @Override
    public final void K(jf9 jf9Var) {
        cm.E2(jf9Var);
        ((Runnable) this.c).run();
    }

    @Override
    public final void L() {
        ((vq9) this.b).e((wq9) this.c);
    }

    @Override
    public final boolean N(yv9 yv9Var) {
        return false;
    }

    @Override
    public final boolean N1(boolean z) {
        return false;
    }

    @Override
    public final boolean P() {
        boolean z;
        sr8 sr8Var = (sr8) this.c;
        if (sr8Var.w0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            sr8Var.n0(null, true);
        }
        return z;
    }

    @Override
    public final void Z0(CharSequence charSequence) {
        ((cv9) this.b).N0(charSequence);
    }

    @Override
    public final void a(yv9 yv9Var) {
        ((cv9) this.b).a(yv9Var);
    }

    public final void b() {
        this.b = null;
        this.c = null;
    }

    @Override
    public final void c() {
        ((vq9) this.b).c();
    }

    @Override
    public final java.lang.Object d(defpackage.eu4 r8, defpackage.v03 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb4.d(eu4, v03):java.lang.Object");
    }

    public final ny e(j04 j04Var, Looper looper, my myVar, ly lyVar) {
        if (j04.d(j04Var.a)) {
            return new dpa((fpa) this.c, j04Var.d);
        }
        ke3 ke3Var = (ke3) this.b;
        g57 g57Var = j04Var.a;
        Context context = ke3Var.a;
        String a = xnf.a(context, g57Var);
        if (a != null && ns7.k(a)) {
            b57 b57Var = g57Var.b;
            b57Var.getClass();
            if (b57Var.h != -9223372036854775807L) {
                lu4 lu4Var = ke3Var.e;
                if (lu4Var == null) {
                    lu4Var = new lu4(context, ke3Var.c, (byte) 6);
                    ke3Var.e = lu4Var;
                }
                return new lx5((Context) lu4Var.b, j04Var, myVar, (kb3) lu4Var.c, lyVar.b);
            }
        }
        gc4 gc4Var = ke3Var.f;
        if (gc4Var == null) {
            gc4Var = new gc4(context, ke3Var.b, ke3Var.d);
            ke3Var.f = gc4Var;
        }
        Context context2 = gc4Var.a;
        j04Var.getClass();
        uf3 uf3Var = new uf3();
        synchronized (uf3Var) {
        }
        uf3Var.b();
        zg3 zg3Var = new zg3(context2, uf3Var);
        zg3Var.d = true;
        f63 f63Var = gc4Var.b;
        int i = lyVar.a;
        vh3 vh3Var = gc4Var.c;
        LogSessionId logSessionId = gc4Var.d;
        ug3 ug3Var = (ug3) gc4Var.e.get();
        ?? obj = new Object();
        obj.c = context2;
        obj.d = j04Var;
        p97 p97Var = new p97(f63Var, (byte) 15);
        obj.e = p97Var;
        obj.g = zg3Var;
        ai3 ai3Var = vh3Var.a;
        fi3 fi3Var = new fi3(context2);
        fi3Var.m(ai3Var);
        ec4 ec4Var = new ec4(context2, new ic4(j04Var, p97Var, i, myVar, logSessionId));
        nif.q(!ec4Var.A);
        ec4Var.d = new xg3(zg3Var, (byte) 2);
        ec4Var.d(fi3Var);
        ec4Var.c(ug3Var);
        nif.q(!ec4Var.A);
        looper.getClass();
        ec4Var.i = looper;
        nif.q(!ec4Var.A);
        ec4Var.v = Integer.MAX_VALUE;
        nif.q(!ec4Var.A);
        ec4Var.w = Integer.MAX_VALUE;
        nif.q(!ec4Var.A);
        ec4Var.x = Integer.MAX_VALUE;
        nif.q(!ec4Var.A);
        ec4Var.z = false;
        ec4Var.b();
        vc4 a2 = ec4Var.a();
        obj.f = a2;
        a2.m.a(new hc4(obj, myVar, (byte) 0));
        obj.a = (byte) 0;
        obj.b = -9223372036854775807L;
        return obj;
    }

    public final void f(int[] iArr, int i) {
        f35 f35Var = (f35) this.b;
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                ArrayList arrayList = (ArrayList) this.c;
                if (i >= arrayList.size()) {
                    g35 g35Var = (g35) y40.g(1, arrayList);
                    for (int size = arrayList.size(); size <= i; size++) {
                        g35Var = g35Var.g(new g35(f35Var, new int[]{1, f35Var.a[(size - 1) + (f35Var.g ? 1 : 0)]}));
                        arrayList.add(g35Var);
                    }
                }
                g35 g35Var2 = (g35) arrayList.get(i);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                if (length != 0) {
                    if (length > 1 && iArr2[0] == 0) {
                        int i2 = 1;
                        while (i2 < length && iArr2[i2] == 0) {
                            i2++;
                        }
                        if (i2 == length) {
                            iArr2 = new int[]{0};
                        } else {
                            int i3 = length - i2;
                            int[] iArr3 = new int[i3];
                            System.arraycopy(iArr2, i2, iArr3, 0, i3);
                            iArr2 = iArr3;
                        }
                    }
                    if (i >= 0) {
                        int length2 = iArr2.length;
                        int[] iArr4 = new int[length2 + i];
                        for (int i4 = 0; i4 < length2; i4++) {
                            iArr4[i4] = f35Var.c(iArr2[i4], 1);
                        }
                        g35 g35Var3 = new g35(f35Var, iArr4);
                        if (f35Var.equals(g35Var2.a)) {
                            if (!g35Var2.e()) {
                                g35 g35Var4 = f35Var.c;
                                int b = f35Var.b(g35Var2.c(g35Var2.d()));
                                while (g35Var3.d() >= g35Var2.d() && !g35Var3.e()) {
                                    int d = g35Var3.d() - g35Var2.d();
                                    int c = f35Var.c(g35Var3.c(g35Var3.d()), b);
                                    g35 h = g35Var2.h(d, c);
                                    g35Var4 = g35Var4.a(f35Var.a(d, c));
                                    g35Var3 = g35Var3.a(h);
                                }
                                int[] iArr5 = new g35[]{g35Var4, g35Var3}[1].b;
                                int length3 = i - iArr5.length;
                                for (int i5 = 0; i5 < length3; i5++) {
                                    iArr[length + i5] = 0;
                                }
                                System.arraycopy(iArr5, 0, iArr, length + length3, iArr5.length);
                                return;
                            }
                            nn6.k("Divide by 0");
                            return;
                        }
                        nn6.k("GenericGFPolys do not have same GenericGF field");
                        return;
                    }
                    ce8.d();
                    return;
                }
                ce8.d();
                return;
            }
            nn6.k("No data bytes provided");
            return;
        }
        nn6.k("No error correction bytes");
    }

    @Override
    public final nd8 g(ns5 ns5Var, js5 js5Var) {
        ((bt7) this.b).getClass();
        return new o97(new qs5(ns5Var, js5Var), (List) this.c, false);
    }

    @Override
    public final Object mo4get() {
        switch (this.a) {
            case 3:
                Context context = (Context) ((x16) this.b).a;
                i13 i13Var = (i13) ((x16) this.c).a;
                context.getClass();
                i13Var.getClass();
                return zq4.a(en2.d, new kf8(new j13((byte) 1), (byte) 14), h1f.a(i13Var), new yq4(context, (byte) 0));
            case 15:
                return new fs7((Context) ((v9) this.b).a, (p97) ((y53) this.c).mo4get());
            default:
                return new b49((Context) ((x16) this.b).a, (ewc) ((tc9) this.c).mo4get());
        }
    }

    public final byte[] h(ab4 ab4Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(ab4Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(ab4Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(ab4Var.c);
            dataOutputStream.writeLong(ab4Var.d);
            dataOutputStream.write(ab4Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            nhc.n(e);
            return null;
        }
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(float f) {
        return false;
    }

    @Override
    public final boolean l() {
        return ((cv9) this.b).e1();
    }

    @Override
    public final nd8 m() {
        return new o97(((bt7) this.b).m(), (List) this.c, false);
    }

    @Override
    public final void onError(b0d b0dVar, Exception exc) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        int i = secretMediaViewer.d0;
        if (i > 0) {
            secretMediaViewer.d0 = i - 1;
            cm.g3(new ay9(this, (File) this.b, (byte) 25), 100L);
            return;
        }
        pj4.g(exc, true);
    }

    @Override
    public final void onRenderedFirstFrame() {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        if (!secretMediaViewer.e0) {
            secretMediaViewer.e0 = true;
            secretMediaViewer.e.invalidate();
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.c;
        mea meaVar = secretMediaViewer.k1;
        if (secretMediaViewer.H != null && secretMediaViewer.j0 != null) {
            cm.r(meaVar);
            cm.f3(meaVar);
            if (i != 4 && i != 1) {
                try {
                    secretMediaViewer.b.getWindow().addFlags(128);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            } else {
                try {
                    secretMediaViewer.b.getWindow().clearFlags(128);
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
            }
            if (i == 3 && secretMediaViewer.x.getVisibility() != 0) {
                secretMediaViewer.x.setVisibility(0);
            }
            if (secretMediaViewer.H.c0() && i != 4) {
                if (!secretMediaViewer.I) {
                    secretMediaViewer.I = true;
                }
            } else if (secretMediaViewer.I) {
                secretMediaViewer.I = false;
                if (i == 4) {
                    secretMediaViewer.L = true;
                    if (secretMediaViewer.M) {
                        secretMediaViewer.c(true, !secretMediaViewer.s1);
                        return;
                    }
                    secretMediaViewer.H.p0(0L, false);
                    secretMediaViewer.H.g0();
                }
            }
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2;
        iy iyVar = ((SecretMediaViewer) this.c).x;
        if (iyVar != null) {
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = (i * f) / i2;
            }
            iyVar.a(f2, 0);
        }
    }

    public final File p() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((aq4) this.c).d() + ".json";
                    aq4 aq4Var = (aq4) this.c;
                    aq4Var.a();
                    File file = new File(aq4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    aq4 aq4Var2 = (aq4) this.c;
                    aq4Var2.a();
                    File file2 = new File(aq4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    @Override
    public final void p0() {
        sr8 sr8Var = (sr8) this.c;
        sr8Var.j0.a.a();
        sr8Var.P0.setViewHidden(false);
    }

    @Override
    public final void r(String str) {
        ((yvc) this.b).a(str);
    }

    @Override
    public final void t(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        p09 p09Var = premiumPreviewFragment.q0;
        if (premiumPreviewFragment.l0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(j6c.U6));
            canvas.drawRect(f, f2, f3, f4, paint);
            return;
        }
        p09Var.d(0, (-premiumPreviewFragment.h0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.f0, 0, premiumPreviewFragment.h0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.h0.getMeasuredHeight());
        canvas.drawRect(f, f2, f3, f4, p09Var.f);
    }

    @Override
    public final void u(int i, int i2) {
        ((cv9) this.b).m1(i, i2);
    }

    public final d17 v() {
        MediaController.TransportControls transportControls = ((a) this.b).a.getTransportControls();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            return new c(transportControls);
        }
        if (i >= 24) {
            return new c(transportControls);
        }
        return new c(transportControls);
    }

    public final void w(cc0 cc0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", cc0Var.a);
            jSONObject.put("Status", wz8.F(cc0Var.b));
            jSONObject.put("AuthToken", cc0Var.c);
            jSONObject.put("RefreshToken", cc0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", cc0Var.f);
            jSONObject.put("ExpiresInSecs", cc0Var.e);
            jSONObject.put("FisError", cc0Var.g);
            aq4 aq4Var = (aq4) this.c;
            aq4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", aq4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!createTempFile.renameTo(p())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    @Override
    public final boolean w0(yv9 yv9Var) {
        return false;
    }

    @Override
    public final void w1(Editable editable) {
        ((dv9) this.c).i();
        ((cv9) this.b).A1();
    }

    public final void x(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable != null && obj.equals(this.b)) {
            this.c = null;
            runnable.run();
        }
    }

    public final cc0 y() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(p());
            while (true) {
                int read = fileInputStream.read(bArr, 0, 16384);
                if (read < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i = cc0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = wz8.G(5)[optInt];
        if (i2 != 0) {
            byte b2 = (byte) (((byte) (b | 2)) | 1);
            if (b2 == 3 && i2 != 0) {
                return new cc0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
            }
            StringBuilder sb = new StringBuilder();
            if (i2 == 0) {
                sb.append(" registrationStatus");
            }
            if ((b2 & 1) == 0) {
                sb.append(" expiresInSecs");
            }
            if ((b2 & 2) == 0) {
                sb.append(" tokenCreationEpochInSecs");
            }
            wzb.b(xv2.o("Missing required properties:", sb));
            return null;
        }
        ild.c("Null registrationStatus");
        return null;
    }

    public final void z(x67 x67Var) {
        if (x67Var != null) {
            if (!((Set) this.c).add(x67Var)) {
                Log.w("MediaControllerCompat", "the callback has already been registered");
                return;
            }
            Handler handler = new Handler();
            x67Var.f(handler);
            a aVar = (a) this.b;
            aVar.a.registerCallback(x67Var.a, handler);
            synchronized (aVar.b) {
                if (aVar.e.a() != null) {
                    y07 y07Var = new y07(x67Var);
                    aVar.d.put(x67Var, y07Var);
                    x67Var.c = y07Var;
                    try {
                        aVar.e.a().F(y07Var);
                        x67Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    x67Var.c = null;
                    aVar.c.add(x67Var);
                }
            }
            return;
        }
        nn6.k("callback must not be null");
    }

    @Override
    public final void onRenderedFirstFrame(pk pkVar) {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void i(boolean z) {
    }

    @Override
    public final void onSeekFinished(pk pkVar) {
    }

    @Override
    public final void onSeekStarted(pk pkVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public bb4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public bb4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public bb4(byte b, boolean z) {
        this.a = b;
    }

    public bb4(f35 f35Var) {
        this.a = (byte) 24;
        this.b = f35Var;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new g35(f35Var, new int[]{1}));
    }

    public bb4(aq4 aq4Var) {
        this.a = (byte) 20;
        this.c = aq4Var;
    }

    public bb4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 12;
        if (mediaSessionCompat$Token != null) {
            this.c = DesugarCollections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            } else {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            }
        }
        nn6.k("sessionToken must not be null");
        throw null;
    }

    public bb4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 21;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }
}
