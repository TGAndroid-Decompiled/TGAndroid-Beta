package defpackage;

import android.graphics.drawable.Drawable;
import android.opengl.GLES20;
import android.text.TextUtils;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class a01 implements jpf {
    public final byte a;
    public boolean b;
    public int c;
    public Object d;
    public Object e;

    public a01(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.d = new Object();
                this.e = new zoa(0);
                return;
            default:
                this.d = ByteBuffer.allocateDirect(2048).order(ByteOrder.nativeOrder());
                this.e = new float[4];
                return;
        }
    }

    public static defpackage.a01 e(int r19, java.lang.String r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a01.e(int, java.lang.String):a01");
    }

    public static a01 f(int i, ekd ekdVar) {
        boolean z;
        try {
            a01 a01Var = new a01(i, ekdVar.hash);
            for (int i2 = 0; i2 < ekdVar.colors.size(); i2++) {
                wf7 b = wf7.b(ekdVar.colors.get(i2));
                if (b != null) {
                    if (b.c < 7 && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    b.b = z;
                    if (!b.d) {
                        ((ArrayList) a01Var.d).add(b);
                    }
                    ((bm6) a01Var.e).k(b.c, b);
                }
            }
            return a01Var;
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    public static c6c h(m2a m2aVar) {
        if (m2aVar.d != null) {
            ?? tLObject = new TLObject();
            t1c t1cVar = m2aVar.d;
            tLObject.id = t1cVar.id;
            tLObject.parts = t1cVar.parts;
            tLObject.md5_checksum = t1cVar.md5_checksum;
            tLObject.file_hash = m2aVar.f;
            tLObject.secret = m2aVar.e;
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        stc stcVar = m2aVar.b;
        tLObject2.id = stcVar.id;
        tLObject2.access_hash = stcVar.access_hash;
        return tLObject2;
    }

    public static void o(m2a m2aVar, stc stcVar) {
        le4.I(zhf.w0);
        File L = le4.L(m2aVar);
        le4.I(zhf.w0);
        File L2 = le4.L(stcVar);
        L.renameTo(L2);
        sq5.z().P(m2aVar.b.dc_id + "_" + m2aVar.b.id, stcVar.dc_id + "_" + stcVar.id, null);
    }

    public final int a(int i, boolean z) {
        ArrayList arrayList = (ArrayList) this.d;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            wf7 wf7Var = (wf7) arrayList.get(i3);
            if (!wf7Var.d && i >= wf7Var.l(z)) {
                i2++;
            }
        }
        return i2;
    }

    public final cca b(yda ydaVar) {
        cca ccaVar;
        synchronized (this.d) {
            int l = l();
            ccaVar = new cca(l, ydaVar);
            if (this.b) {
                ccaVar.p();
            } else {
                ((cu) this.e).put(Integer.valueOf(l), ccaVar);
            }
        }
        return ccaVar;
    }

    public final void c(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Object obj = kpf.v0;
        if (i == 2) {
            Drawable[] drawableArr = PhotoViewer.m9;
            photoViewer.n();
            boolean z = true;
            if (photoViewer.g2 == 1) {
                photoViewer.l();
                photoViewer.j8 = -1L;
            }
            uh8 uh8Var = photoViewer.j0;
            if (uh8Var != null && uh8Var.y) {
                z = uh8Var.K;
            } else {
                bof bofVar = photoViewer.J2;
                if (bofVar == null || !bofVar.c0()) {
                    z = false;
                }
            }
            this.b = z;
            if (z) {
                photoViewer.K2 = false;
                photoViewer.q1();
                photoViewer.i0.invalidate();
            }
        }
    }

    public final void d(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        ke8 ke8Var = (ke8) this.d;
        if (ke8Var != null) {
            pm.r(ke8Var);
            ((ke8) this.d).run();
        }
        Drawable[] drawableArr = PhotoViewer.m9;
        photoViewer.n();
        int i2 = photoViewer.g2;
        if (i2 == 1 && photoViewer.D2 != null) {
            Object obj = kpf.v0;
            if (i == 2) {
                photoViewer.l();
                photoViewer.j8 = photoViewer.J8;
                if (photoViewer.k8 == this.c) {
                    photoViewer.o();
                    return;
                }
                return;
            }
        }
        if (i2 != 1 && !this.b) {
            return;
        }
        photoViewer.K2 = false;
        photoViewer.s1();
    }

    public final wf7 g(int i) {
        return (wf7) ((bm6) this.e).f(i);
    }

    public final int i(boolean z) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            wf7 wf7Var = (wf7) arrayList.get(i2);
            if (!wf7Var.d) {
                i = Math.max(i, wf7Var.l(z));
            }
        }
        return i;
    }

    public final int j() {
        ArrayList arrayList = (ArrayList) this.d;
        int i = i(false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            wf7 wf7Var = (wf7) arrayList.get(i2);
            if (!wf7Var.d) {
                i = Math.min(i, wf7Var.e);
            }
        }
        return i;
    }

    public final boolean k() {
        boolean z = this.b;
        ArrayList arrayList = (ArrayList) this.d;
        boolean z2 = true;
        boolean z3 = false;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((wf7) arrayList.get(i)).e > 0) {
                z2 = false;
            }
            if (((wf7) arrayList.get(i)).c < 7) {
                z3 = true;
            }
        }
        if (z && !z2) {
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (((wf7) obj).f > 0) {
                        z2 = false;
                        break;
                    }
                } else {
                    z2 = true;
                    break;
                }
            }
        }
        if (z2 || (!z && !z3)) {
            return true;
        }
        return false;
    }

    public final int l() {
        int i;
        synchronized (this.d) {
            i = this.c;
            this.c = i + 1;
        }
        return i;
    }

    public final void m(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        if (photoViewer.J2 == null) {
            return;
        }
        if (photoViewer.g2 == 1) {
            s(0);
        }
        q(f);
    }

    public final void n(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        bof bofVar = photoViewer.J2;
        if (bofVar == null) {
            return;
        }
        if (bofVar.c0()) {
            photoViewer.K2 = false;
            photoViewer.J2.f0();
            photoViewer.i0.invalidate();
        }
        s(2);
        q(f);
        photoViewer.t3.h(false, 1.0f);
        photoViewer.g8.setProgress(f);
        photoViewer.R2();
    }

    public final void p(duc ducVar, String str, String str2, duc ducVar2, String str3, ArrayList arrayList, m2a m2aVar, ArrayList arrayList2, m2a m2aVar2, m2a m2aVar3, Runnable runnable, nw3 nw3Var) {
        f6c f6cVar;
        ztc ztcVar;
        f6c f6cVar2;
        boolean z = this.b;
        x68 x68Var = (x68) this.e;
        if (!TextUtils.isEmpty(str2)) {
            f6cVar = new f6c();
            f6cVar.type = ducVar.type;
            f6cVar.flags |= 1;
            hm2 l1 = x68Var.l1(pm.k1(str2));
            ?? tLObject = new TLObject();
            f6cVar.data = tLObject;
            tLObject.data = (byte[]) l1.d;
            tLObject.data_hash = (byte[]) l1.e;
            tLObject.secret = (byte[]) l1.b;
        } else if (!TextUtils.isEmpty(str)) {
            suc sucVar = (suc) this.d;
            if (sucVar == suc.secureValueTypeEmail) {
                ?? tLObject2 = new TLObject();
                tLObject2.email = str;
                ztcVar = tLObject2;
            } else if (sucVar == suc.secureValueTypePhone) {
                ?? tLObject3 = new TLObject();
                tLObject3.phone = str;
                ztcVar = tLObject3;
            } else {
                return;
            }
            f6c f6cVar3 = new f6c();
            f6cVar3.type = ducVar.type;
            f6cVar3.flags |= 32;
            f6cVar3.plain_data = ztcVar;
            f6cVar = f6cVar3;
        } else {
            f6cVar = null;
        }
        if (!z && f6cVar == null) {
            if (nw3Var != null) {
                nw3Var.W(null, null);
                return;
            }
            return;
        }
        if (ducVar2 != null) {
            f6c f6cVar4 = new f6c();
            f6cVar4.type = ducVar2.type;
            if (!TextUtils.isEmpty(str3)) {
                f6cVar4.flags |= 1;
                hm2 l12 = x68Var.l1(pm.k1(str3));
                ?? tLObject4 = new TLObject();
                f6cVar4.data = tLObject4;
                tLObject4.data = (byte[]) l12.d;
                tLObject4.data_hash = (byte[]) l12.e;
                tLObject4.secret = (byte[]) l12.b;
            }
            if (m2aVar2 != null) {
                f6cVar4.front_side = h(m2aVar2);
                f6cVar4.flags |= 2;
            }
            if (m2aVar3 != null) {
                f6cVar4.reverse_side = h(m2aVar3);
                f6cVar4.flags |= 4;
            }
            if (m2aVar != null) {
                f6cVar4.selfie = h(m2aVar);
                f6cVar4.flags |= 8;
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                f6cVar4.flags |= 64;
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    f6cVar4.translation.add(h((m2a) arrayList2.get(i)));
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                f6cVar4.flags |= 16;
                int size2 = arrayList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    f6cVar4.files.add(h((m2a) arrayList.get(i2)));
                }
            }
            if (z) {
                f6cVar = f6cVar4;
            } else {
                f6cVar2 = f6cVar4;
                ?? tLMethod = new TLMethod();
                tLMethod.value = f6cVar;
                tLMethod.secure_secret_id = x68Var.f1;
                ConnectionsManager.getInstance(x68.n0(x68Var)).sendRequest(tLMethod, new h68(this, nw3Var, str, tLMethod, ducVar2, ducVar, arrayList, m2aVar, m2aVar2, m2aVar3, arrayList2, str2, str3, runnable, this, f6cVar2));
            }
        }
        f6cVar2 = null;
        ?? tLMethod2 = new TLMethod();
        tLMethod2.value = f6cVar;
        tLMethod2.secure_secret_id = x68Var.f1;
        ConnectionsManager.getInstance(x68.n0(x68Var)).sendRequest(tLMethod2, new h68(this, nw3Var, str, tLMethod2, ducVar2, ducVar, arrayList, m2aVar, m2aVar2, m2aVar3, arrayList2, str2, str3, runnable, this, f6cVar2));
    }

    public final void q(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        this.c = (int) (photoViewer.w8 * f);
        if (oia.o() == 2) {
            photoViewer.D1(this.c);
            if (photoViewer.g2 == 1) {
                long j = this.c;
                photoViewer.l8 = j;
                if (photoViewer.k8 != j) {
                    photoViewer.k8 = -1L;
                }
            }
            this.d = null;
        } else if (((ke8) this.d) == null) {
            ke8 ke8Var = new ke8(this, (byte) 3);
            this.d = ke8Var;
            pm.i3(ke8Var, 100L);
        }
    }

    public final int r(float[] fArr) {
        float[] fArr2 = (float[]) this.e;
        ByteBuffer byteBuffer = (ByteBuffer) this.d;
        if (this.c == 0) {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            int i = iArr[0];
            this.c = i;
            GLES20.glBindTexture(3553, i);
            GLES20.glTexParameteri(3553, 10241, 9728);
            GLES20.glTexParameteri(3553, 10240, 9728);
            GLES20.glTexParameteri(3553, 10242, 10497);
            GLES20.glTexParameteri(3553, 10243, 33071);
        }
        boolean z = this.b;
        int i2 = 0;
        while (true) {
            if (z) {
                if (i2 >= 4) {
                    break;
                }
                if (fArr2[i2] == fArr[i2]) {
                    z = true;
                } else {
                    z = false;
                }
                i2++;
            } else {
                System.arraycopy(fArr, 0, fArr2, 0, 4);
                byteBuffer.position(0);
                for (int i3 = 0; i3 < 512; i3++) {
                    int max = Math.max(0, Math.min(65535, Math.round(nt9.b(i3, fArr) * 2.0f * 65535.0f)));
                    byteBuffer.put((byte) (max >> 8)).put((byte) (max & 255)).put((byte) 0).put((byte) -1);
                }
                byteBuffer.position(0);
                GLES20.glBindTexture(3553, this.c);
                GLES20.glTexImage2D(3553, 0, 6408, 512, 1, 0, 6408, 5121, (ByteBuffer) this.d);
                this.b = true;
            }
        }
        return this.c;
    }

    public final void s(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        if (photoViewer.g2 == 1) {
            if (i != 0) {
                if (photoViewer.G1 != null) {
                    if (photoViewer.g8.getLeftProgress() > photoViewer.K8 || photoViewer.g8.getRightProgress() < photoViewer.K8) {
                        photoViewer.G1.setVideoThumbVisible(false);
                        float f = photoViewer.w8 * 1000.0f;
                        if (i == 1) {
                            photoViewer.J8 = photoViewer.g8.getLeftProgress() * f;
                        } else {
                            photoViewer.J8 = photoViewer.g8.getRightProgress() * f;
                        }
                        photoViewer.j8 = -1L;
                        return;
                    }
                    return;
                }
                return;
            }
            float progress = photoViewer.g8.getProgress();
            photoViewer.K8 = progress;
            photoViewer.J8 = photoViewer.w8 * 1000.0f * progress;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                ArrayList arrayList = (ArrayList) this.d;
                StringBuilder sb = new StringBuilder();
                int i = this.c;
                if (i != 0) {
                    sb.append("@");
                    sb.append(i);
                    sb.append("^");
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    wf7 wf7Var = (wf7) arrayList.get(i2);
                    if (i2 > 0) {
                        sb.append(";");
                    }
                    int[] iArr = wf7Var.h;
                    int[] iArr2 = wf7Var.g;
                    sb.append("#");
                    if (wf7Var.d) {
                        sb.append("H");
                    }
                    if (wf7Var.e != 0 || wf7Var.f != 0) {
                        sb.append("[");
                        sb.append(wf7Var.e);
                        sb.append(",");
                        sb.append(wf7Var.f);
                        sb.append("]");
                    }
                    sb.append(wf7Var.c);
                    sb.append("{");
                    sb.append(iArr2[0]);
                    if (iArr2[1] != iArr2[0]) {
                        sb.append(",");
                        sb.append(iArr2[1]);
                        int i3 = iArr2[2];
                        int i4 = iArr2[0];
                        if (i3 != i4 || iArr2[3] != i4) {
                            sb.append(",");
                            sb.append(iArr2[2]);
                            sb.append(",");
                            sb.append(iArr2[3]);
                            int i5 = iArr2[4];
                            int i6 = iArr2[0];
                            if (i5 != i6 || iArr2[5] != i6) {
                                sb.append(",");
                                sb.append(iArr2[4]);
                                sb.append(",");
                                sb.append(iArr2[5]);
                            }
                        }
                    }
                    if (iArr[0] != iArr2[0] || iArr[1] != iArr2[1] || iArr[2] != iArr2[2]) {
                        sb.append("@");
                        sb.append(iArr[0]);
                        if (iArr[1] != iArr[0]) {
                            sb.append(",");
                            sb.append(iArr[1]);
                            int i7 = iArr[2];
                            int i8 = iArr[0];
                            if (i7 != i8 || iArr[3] != i8) {
                                sb.append(",");
                                sb.append(iArr[2]);
                                sb.append(",");
                                sb.append(iArr[3]);
                                int i9 = iArr[4];
                                int i10 = iArr[0];
                                if (i9 != i10 || iArr[5] != i10) {
                                    sb.append(",");
                                    sb.append(iArr[4]);
                                    sb.append(",");
                                    sb.append(iArr[5]);
                                }
                            }
                        }
                    }
                    sb.append("}");
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public a01(int i) {
        this.a = (byte) 0;
        this.d = new g8f[i];
        this.b = false;
    }

    public a01(int i, int i2) {
        this.a = (byte) 1;
        this.d = new ArrayList();
        this.e = new bm6();
        this.b = i;
        this.c = i2;
    }

    public a01(x68 x68Var, suc sucVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = x68Var;
        this.d = sucVar;
        this.b = z;
        this.c = i;
    }

    public a01(PhotoViewer photoViewer) {
        this.a = (byte) 3;
        this.e = photoViewer;
    }
}
