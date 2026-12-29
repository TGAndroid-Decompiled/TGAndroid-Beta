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
public final class l01 implements fhf {
    public final byte a;
    public boolean b;
    public int c;
    public Object d;
    public Object e;

    public l01(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.d = new Object();
                this.e = new qva(0);
                return;
            default:
                this.d = ByteBuffer.allocateDirect(2048).order(ByteOrder.nativeOrder());
                this.e = new float[4];
                return;
        }
    }

    public static defpackage.l01 e(int r19, java.lang.String r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l01.e(int, java.lang.String):l01");
    }

    public static l01 f(int i, bcd bcdVar) {
        boolean z;
        try {
            l01 l01Var = new l01(i, bcdVar.hash);
            for (int i2 = 0; i2 < bcdVar.colors.size(); i2++) {
                ck7 b = ck7.b(bcdVar.colors.get(i2));
                if (b != null) {
                    if (b.c < 7 && i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    b.b = z;
                    if (!b.d) {
                        ((ArrayList) l01Var.d).add(b);
                    }
                    ((sp6) l01Var.e).k(b.c, b);
                }
            }
            return l01Var;
        } catch (Exception e) {
            ug4.g(e, true);
            return null;
        }
    }

    public static aac h(n8a n8aVar) {
        if (n8aVar.d != null) {
            ?? tLObject = new TLObject();
            p6c p6cVar = n8aVar.d;
            tLObject.id = p6cVar.id;
            tLObject.parts = p6cVar.parts;
            tLObject.md5_checksum = p6cVar.md5_checksum;
            tLObject.file_hash = n8aVar.f;
            tLObject.secret = n8aVar.e;
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        jpc jpcVar = n8aVar.b;
        tLObject2.id = jpcVar.id;
        tLObject2.access_hash = jpcVar.access_hash;
        return tLObject2;
    }

    public static void o(n8a n8aVar, jpc jpcVar) {
        pg4.I(t9f.w0);
        File L = pg4.L(n8aVar);
        pg4.I(t9f.w0);
        File L2 = pg4.L(jpcVar);
        L.renameTo(L2);
        zt5.z().P(n8aVar.b.dc_id + "_" + n8aVar.b.id, jpcVar.dc_id + "_" + jpcVar.id, null);
    }

    public final int a(int i, boolean z) {
        ArrayList arrayList = (ArrayList) this.d;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ck7 ck7Var = (ck7) arrayList.get(i3);
            if (!ck7Var.d && i >= ck7Var.l(z)) {
                i2++;
            }
        }
        return i2;
    }

    public final jia b(gka gkaVar) {
        jia jiaVar;
        synchronized (this.d) {
            int l = l();
            jiaVar = new jia(l, gkaVar);
            if (this.b) {
                jiaVar.o();
            } else {
                ((bu) this.e).put(Integer.valueOf(l), jiaVar);
            }
        }
        return jiaVar;
    }

    public final void c(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Object obj = ghf.v0;
        if (i == 2) {
            Drawable[] drawableArr = PhotoViewer.m9;
            photoViewer.n();
            boolean z = true;
            if (photoViewer.g2 == 1) {
                photoViewer.l();
                photoViewer.j8 = -1L;
            }
            pm8 pm8Var = photoViewer.j0;
            if (pm8Var != null && pm8Var.y) {
                z = pm8Var.K;
            } else {
                yff yffVar = photoViewer.J2;
                if (yffVar == null || !yffVar.c0()) {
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
        zh8 zh8Var = (zh8) this.d;
        if (zh8Var != null) {
            nm.r(zh8Var);
            ((zh8) this.d).run();
        }
        Drawable[] drawableArr = PhotoViewer.m9;
        photoViewer.n();
        int i2 = photoViewer.g2;
        if (i2 == 1 && photoViewer.D2 != null) {
            Object obj = ghf.v0;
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

    public final ck7 g(int i) {
        return (ck7) ((sp6) this.e).f(i);
    }

    public final int i(boolean z) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ck7 ck7Var = (ck7) arrayList.get(i2);
            if (!ck7Var.d) {
                i = Math.max(i, ck7Var.l(z));
            }
        }
        return i;
    }

    public final int j() {
        ArrayList arrayList = (ArrayList) this.d;
        int i = i(false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ck7 ck7Var = (ck7) arrayList.get(i2);
            if (!ck7Var.d) {
                i = Math.min(i, ck7Var.e);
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
            if (((ck7) arrayList.get(i)).e > 0) {
                z2 = false;
            }
            if (((ck7) arrayList.get(i)).c < 7) {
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
                    if (((ck7) obj).f > 0) {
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
        yff yffVar = photoViewer.J2;
        if (yffVar == null) {
            return;
        }
        if (yffVar.c0()) {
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

    public final void p(upc upcVar, String str, String str2, upc upcVar2, String str3, ArrayList arrayList, n8a n8aVar, ArrayList arrayList2, n8a n8aVar2, n8a n8aVar3, Runnable runnable, kf4 kf4Var) {
        dac dacVar;
        qpc qpcVar;
        dac dacVar2;
        boolean z = this.b;
        mb8 mb8Var = (mb8) this.e;
        if (!TextUtils.isEmpty(str2)) {
            dacVar = new dac();
            dacVar.type = upcVar.type;
            dacVar.flags |= 1;
            vn2 l1 = mb8Var.l1(nm.k1(str2));
            ?? tLObject = new TLObject();
            dacVar.data = tLObject;
            tLObject.data = (byte[]) l1.d;
            tLObject.data_hash = (byte[]) l1.e;
            tLObject.secret = (byte[]) l1.b;
        } else if (!TextUtils.isEmpty(str)) {
            jqc jqcVar = (jqc) this.d;
            if (jqcVar == jqc.secureValueTypeEmail) {
                ?? tLObject2 = new TLObject();
                tLObject2.email = str;
                qpcVar = tLObject2;
            } else if (jqcVar == jqc.secureValueTypePhone) {
                ?? tLObject3 = new TLObject();
                tLObject3.phone = str;
                qpcVar = tLObject3;
            } else {
                return;
            }
            dac dacVar3 = new dac();
            dacVar3.type = upcVar.type;
            dacVar3.flags |= 32;
            dacVar3.plain_data = qpcVar;
            dacVar = dacVar3;
        } else {
            dacVar = null;
        }
        if (!z && dacVar == null) {
            if (kf4Var != null) {
                kf4Var.Q(null, null);
                return;
            }
            return;
        }
        if (upcVar2 != null) {
            dac dacVar4 = new dac();
            dacVar4.type = upcVar2.type;
            if (!TextUtils.isEmpty(str3)) {
                dacVar4.flags |= 1;
                vn2 l12 = mb8Var.l1(nm.k1(str3));
                ?? tLObject4 = new TLObject();
                dacVar4.data = tLObject4;
                tLObject4.data = (byte[]) l12.d;
                tLObject4.data_hash = (byte[]) l12.e;
                tLObject4.secret = (byte[]) l12.b;
            }
            if (n8aVar2 != null) {
                dacVar4.front_side = h(n8aVar2);
                dacVar4.flags |= 2;
            }
            if (n8aVar3 != null) {
                dacVar4.reverse_side = h(n8aVar3);
                dacVar4.flags |= 4;
            }
            if (n8aVar != null) {
                dacVar4.selfie = h(n8aVar);
                dacVar4.flags |= 8;
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                dacVar4.flags |= 64;
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    dacVar4.translation.add(h((n8a) arrayList2.get(i)));
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                dacVar4.flags |= 16;
                int size2 = arrayList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    dacVar4.files.add(h((n8a) arrayList.get(i2)));
                }
            }
            if (z) {
                dacVar = dacVar4;
            } else {
                dacVar2 = dacVar4;
                ?? tLMethod = new TLMethod();
                tLMethod.value = dacVar;
                tLMethod.secure_secret_id = mb8Var.f1;
                ConnectionsManager.getInstance(mb8.o0(mb8Var)).sendRequest(tLMethod, new ua8(this, kf4Var, str, tLMethod, upcVar2, upcVar, arrayList, n8aVar, n8aVar2, n8aVar3, arrayList2, str2, str3, runnable, this, dacVar2));
            }
        }
        dacVar2 = null;
        ?? tLMethod2 = new TLMethod();
        tLMethod2.value = dacVar;
        tLMethod2.secure_secret_id = mb8Var.f1;
        ConnectionsManager.getInstance(mb8.o0(mb8Var)).sendRequest(tLMethod2, new ua8(this, kf4Var, str, tLMethod2, upcVar2, upcVar, arrayList, n8aVar, n8aVar2, n8aVar3, arrayList2, str2, str3, runnable, this, dacVar2));
    }

    public final void q(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        this.c = (int) (photoViewer.w8 * f);
        if (apa.o() == 2) {
            photoViewer.D1(this.c);
            if (photoViewer.g2 == 1) {
                long j = this.c;
                photoViewer.l8 = j;
                if (photoViewer.k8 != j) {
                    photoViewer.k8 = -1L;
                }
            }
            this.d = null;
        } else if (((zh8) this.d) == null) {
            zh8 zh8Var = new zh8(this, (byte) 6);
            this.d = zh8Var;
            nm.i3(zh8Var, 100L);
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
                    int max = Math.max(0, Math.min(65535, Math.round(lz9.b(i3, fArr) * 2.0f * 65535.0f)));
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
                    ck7 ck7Var = (ck7) arrayList.get(i2);
                    if (i2 > 0) {
                        sb.append(";");
                    }
                    int[] iArr = ck7Var.h;
                    int[] iArr2 = ck7Var.g;
                    sb.append("#");
                    if (ck7Var.d) {
                        sb.append("H");
                    }
                    if (ck7Var.e != 0 || ck7Var.f != 0) {
                        sb.append("[");
                        sb.append(ck7Var.e);
                        sb.append(",");
                        sb.append(ck7Var.f);
                        sb.append("]");
                    }
                    sb.append(ck7Var.c);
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

    public l01(int i) {
        this.a = (byte) 0;
        this.d = new yze[i];
        this.b = false;
    }

    public l01(int i, int i2) {
        this.a = (byte) 1;
        this.d = new ArrayList();
        this.e = new sp6();
        this.b = i;
        this.c = i2;
    }

    public l01(mb8 mb8Var, jqc jqcVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = mb8Var;
        this.d = jqcVar;
        this.b = z;
        this.c = i;
    }

    public l01(PhotoViewer photoViewer) {
        this.a = (byte) 3;
        this.e = photoViewer;
    }
}
