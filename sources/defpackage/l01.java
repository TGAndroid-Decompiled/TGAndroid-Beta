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
public final class l01 implements jdf {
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
                this.e = new wta(0);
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

    public static l01 f(int i, h9d h9dVar) {
        boolean z;
        try {
            l01 l01Var = new l01(i, h9dVar.hash);
            for (int i2 = 0; i2 < h9dVar.colors.size(); i2++) {
                xi7 b = xi7.b(h9dVar.colors.get(i2));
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
                    ((xo6) l01Var.e).k(b.c, b);
                }
            }
            return l01Var;
        } catch (Exception e) {
            tg4.g(e, true);
            return null;
        }
    }

    public static j7c h(r6a r6aVar) {
        if (r6aVar.d != null) {
            ?? tLObject = new TLObject();
            y3c y3cVar = r6aVar.d;
            tLObject.id = y3cVar.id;
            tLObject.parts = y3cVar.parts;
            tLObject.md5_checksum = y3cVar.md5_checksum;
            tLObject.file_hash = r6aVar.f;
            tLObject.secret = r6aVar.e;
            return tLObject;
        }
        ?? tLObject2 = new TLObject();
        rmc rmcVar = r6aVar.b;
        tLObject2.id = rmcVar.id;
        tLObject2.access_hash = rmcVar.access_hash;
        return tLObject2;
    }

    public static void o(r6a r6aVar, rmc rmcVar) {
        og4.I(b6f.w0);
        File L = og4.L(r6aVar);
        og4.I(b6f.w0);
        File L2 = og4.L(rmcVar);
        L.renameTo(L2);
        xt5.z().P(r6aVar.b.dc_id + "_" + r6aVar.b.id, rmcVar.dc_id + "_" + rmcVar.id, null);
    }

    public final int a(int i, boolean z) {
        ArrayList arrayList = (ArrayList) this.d;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            xi7 xi7Var = (xi7) arrayList.get(i3);
            if (!xi7Var.d && i >= xi7Var.l(z)) {
                i2++;
            }
        }
        return i2;
    }

    public final pga b(mia miaVar) {
        pga pgaVar;
        synchronized (this.d) {
            int l = l();
            pgaVar = new pga(l, miaVar);
            if (this.b) {
                pgaVar.o();
            } else {
                ((bu) this.e).put(Integer.valueOf(l), pgaVar);
            }
        }
        return pgaVar;
    }

    public final void c(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Object obj = kdf.v0;
        if (i == 2) {
            Drawable[] drawableArr = PhotoViewer.i9;
            photoViewer.n();
            boolean z = true;
            if (photoViewer.g2 == 1) {
                photoViewer.l();
                photoViewer.f8 = -1L;
            }
            xk8 xk8Var = photoViewer.j0;
            if (xk8Var != null && xk8Var.y) {
                z = xk8Var.K;
            } else {
                ccf ccfVar = photoViewer.J2;
                if (ccfVar == null || !ccfVar.c0()) {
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
        hh8 hh8Var = (hh8) this.d;
        if (hh8Var != null) {
            nm.r(hh8Var);
            ((hh8) this.d).run();
        }
        Drawable[] drawableArr = PhotoViewer.i9;
        photoViewer.n();
        int i2 = photoViewer.g2;
        if (i2 == 1 && photoViewer.D2 != null) {
            Object obj = kdf.v0;
            if (i == 2) {
                photoViewer.l();
                photoViewer.f8 = photoViewer.F8;
                if (photoViewer.g8 == this.c) {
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

    public final xi7 g(int i) {
        return (xi7) ((xo6) this.e).f(i);
    }

    public final int i(boolean z) {
        ArrayList arrayList = (ArrayList) this.d;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            xi7 xi7Var = (xi7) arrayList.get(i2);
            if (!xi7Var.d) {
                i = Math.max(i, xi7Var.l(z));
            }
        }
        return i;
    }

    public final int j() {
        ArrayList arrayList = (ArrayList) this.d;
        int i = i(false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            xi7 xi7Var = (xi7) arrayList.get(i2);
            if (!xi7Var.d) {
                i = Math.min(i, xi7Var.e);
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
            if (((xi7) arrayList.get(i)).e > 0) {
                z2 = false;
            }
            if (((xi7) arrayList.get(i)).c < 7) {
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
                    if (((xi7) obj).f > 0) {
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
        ccf ccfVar = photoViewer.J2;
        if (ccfVar == null) {
            return;
        }
        if (ccfVar.c0()) {
            photoViewer.K2 = false;
            photoViewer.J2.f0();
            photoViewer.i0.invalidate();
        }
        s(2);
        q(f);
        photoViewer.t3.h(false, 1.0f);
        photoViewer.c8.setProgress(f);
        photoViewer.Q2();
    }

    public final void p(cnc cncVar, String str, String str2, cnc cncVar2, String str3, ArrayList arrayList, r6a r6aVar, ArrayList arrayList2, r6a r6aVar2, r6a r6aVar3, Runnable runnable, jf4 jf4Var) {
        m7c m7cVar;
        ymc ymcVar;
        m7c m7cVar2;
        boolean z = this.b;
        u98 u98Var = (u98) this.e;
        if (!TextUtils.isEmpty(str2)) {
            m7cVar = new m7c();
            m7cVar.type = cncVar.type;
            m7cVar.flags |= 1;
            un2 l1 = u98Var.l1(nm.k1(str2));
            ?? tLObject = new TLObject();
            m7cVar.data = tLObject;
            tLObject.data = (byte[]) l1.d;
            tLObject.data_hash = (byte[]) l1.e;
            tLObject.secret = (byte[]) l1.b;
        } else if (!TextUtils.isEmpty(str)) {
            rnc rncVar = (rnc) this.d;
            if (rncVar == rnc.secureValueTypeEmail) {
                ?? tLObject2 = new TLObject();
                tLObject2.email = str;
                ymcVar = tLObject2;
            } else if (rncVar == rnc.secureValueTypePhone) {
                ?? tLObject3 = new TLObject();
                tLObject3.phone = str;
                ymcVar = tLObject3;
            } else {
                return;
            }
            m7c m7cVar3 = new m7c();
            m7cVar3.type = cncVar.type;
            m7cVar3.flags |= 32;
            m7cVar3.plain_data = ymcVar;
            m7cVar = m7cVar3;
        } else {
            m7cVar = null;
        }
        if (!z && m7cVar == null) {
            if (jf4Var != null) {
                jf4Var.Q(null, null);
                return;
            }
            return;
        }
        if (cncVar2 != null) {
            m7c m7cVar4 = new m7c();
            m7cVar4.type = cncVar2.type;
            if (!TextUtils.isEmpty(str3)) {
                m7cVar4.flags |= 1;
                un2 l12 = u98Var.l1(nm.k1(str3));
                ?? tLObject4 = new TLObject();
                m7cVar4.data = tLObject4;
                tLObject4.data = (byte[]) l12.d;
                tLObject4.data_hash = (byte[]) l12.e;
                tLObject4.secret = (byte[]) l12.b;
            }
            if (r6aVar2 != null) {
                m7cVar4.front_side = h(r6aVar2);
                m7cVar4.flags |= 2;
            }
            if (r6aVar3 != null) {
                m7cVar4.reverse_side = h(r6aVar3);
                m7cVar4.flags |= 4;
            }
            if (r6aVar != null) {
                m7cVar4.selfie = h(r6aVar);
                m7cVar4.flags |= 8;
            }
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                m7cVar4.flags |= 64;
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    m7cVar4.translation.add(h((r6a) arrayList2.get(i)));
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                m7cVar4.flags |= 16;
                int size2 = arrayList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    m7cVar4.files.add(h((r6a) arrayList.get(i2)));
                }
            }
            if (z) {
                m7cVar = m7cVar4;
            } else {
                m7cVar2 = m7cVar4;
                ?? tLMethod = new TLMethod();
                tLMethod.value = m7cVar;
                tLMethod.secure_secret_id = u98Var.f1;
                ConnectionsManager.getInstance(u98.o0(u98Var)).sendRequest(tLMethod, new c98(this, jf4Var, str, tLMethod, cncVar2, cncVar, arrayList, r6aVar, r6aVar2, r6aVar3, arrayList2, str2, str3, runnable, this, m7cVar2));
            }
        }
        m7cVar2 = null;
        ?? tLMethod2 = new TLMethod();
        tLMethod2.value = m7cVar;
        tLMethod2.secure_secret_id = u98Var.f1;
        ConnectionsManager.getInstance(u98.o0(u98Var)).sendRequest(tLMethod2, new c98(this, jf4Var, str, tLMethod2, cncVar2, cncVar, arrayList, r6aVar, r6aVar2, r6aVar3, arrayList2, str2, str3, runnable, this, m7cVar2));
    }

    public final void q(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        this.c = (int) (photoViewer.s8 * f);
        if (fna.o() == 2) {
            photoViewer.D1(this.c);
            if (photoViewer.g2 == 1) {
                long j = this.c;
                photoViewer.h8 = j;
                if (photoViewer.g8 != j) {
                    photoViewer.g8 = -1L;
                }
            }
            this.d = null;
        } else if (((hh8) this.d) == null) {
            hh8 hh8Var = new hh8(this, (byte) 4);
            this.d = hh8Var;
            nm.i3(hh8Var, 100L);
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
                    int max = Math.max(0, Math.min(65535, Math.round(rx9.b(i3, fArr) * 2.0f * 65535.0f)));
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
                    if (photoViewer.c8.getLeftProgress() > photoViewer.G8 || photoViewer.c8.getRightProgress() < photoViewer.G8) {
                        photoViewer.G1.setVideoThumbVisible(false);
                        float f = photoViewer.s8 * 1000.0f;
                        if (i == 1) {
                            photoViewer.F8 = photoViewer.c8.getLeftProgress() * f;
                        } else {
                            photoViewer.F8 = photoViewer.c8.getRightProgress() * f;
                        }
                        photoViewer.f8 = -1L;
                        return;
                    }
                    return;
                }
                return;
            }
            float progress = photoViewer.c8.getProgress();
            photoViewer.G8 = progress;
            photoViewer.F8 = photoViewer.s8 * 1000.0f * progress;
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
                    xi7 xi7Var = (xi7) arrayList.get(i2);
                    if (i2 > 0) {
                        sb.append(";");
                    }
                    int[] iArr = xi7Var.h;
                    int[] iArr2 = xi7Var.g;
                    sb.append("#");
                    if (xi7Var.d) {
                        sb.append("H");
                    }
                    if (xi7Var.e != 0 || xi7Var.f != 0) {
                        sb.append("[");
                        sb.append(xi7Var.e);
                        sb.append(",");
                        sb.append(xi7Var.f);
                        sb.append("]");
                    }
                    sb.append(xi7Var.c);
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
        this.d = new uwe[i];
        this.b = false;
    }

    public l01(int i, int i2) {
        this.a = (byte) 1;
        this.d = new ArrayList();
        this.e = new xo6();
        this.b = i;
        this.c = i2;
    }

    public l01(u98 u98Var, rnc rncVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = u98Var;
        this.d = rncVar;
        this.b = z;
        this.c = i;
    }

    public l01(PhotoViewer photoViewer) {
        this.a = (byte) 3;
        this.e = photoViewer;
    }
}
