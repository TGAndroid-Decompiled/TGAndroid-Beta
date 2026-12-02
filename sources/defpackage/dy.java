package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Trace;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Surface;
import android.view.View;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.Deflater;
import org.telegram.messenger.a;
public final class dy implements hq6, cf9 {
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;

    public dy(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            ve4.g(e, true);
        }
        if (((File) this.d) != null) {
            try {
                byte[] array = byteBuffer.array();
                FileOutputStream fileOutputStream = new FileOutputStream((File) this.d);
                Deflater deflater = new Deflater(1, true);
                deflater.setInput(array, byteBuffer.arrayOffset(), byteBuffer.remaining());
                deflater.finish();
                byte[] bArr = new byte[1024];
                while (!deflater.finished()) {
                    fileOutputStream.write(bArr, 0, deflater.deflate(bArr));
                }
                deflater.end();
                fileOutputStream.close();
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        wb6 wb6Var;
        boolean z;
        bzd bzdVar = (bzd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            wb6Var = ((yb6) this.c).b;
            z = this.b;
            ((yb6) this.c).b = null;
        }
        if (wb6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            mpf.U3(bzdVar, wb6Var, z, taskCompletionSource);
        }
    }

    public final void b(int i) {
        String str;
        boolean z = this.b;
        if (i == z) {
            return;
        }
        StringBuilder sb = new StringBuilder("Wrong data accessor type detected. ");
        String str2 = "String";
        if (!z) {
            str = "String";
        } else if (z) {
            str = "ArrayBuffer";
        } else {
            str = "Unknown";
        }
        sb.append(str);
        sb.append(" expected, but got ");
        if (i != 0) {
            if (i == 1) {
                str2 = "ArrayBuffer";
            } else {
                str2 = "Unknown";
            }
        }
        sb.append(str2);
        throw new IllegalStateException(sb.toString());
    }

    @Override
    public final ey a(qp qpVar) {
        MediaCodec mediaCodec;
        kq6 gyVar;
        int i;
        ey eyVar;
        String str = ((mq6) qpVar.a).a;
        ey eyVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    gyVar = new yc9(mediaCodec, (byte) 14);
                    i = 4;
                } else {
                    gyVar = new gy(mediaCodec, (HandlerThread) ((cy) this.d).get());
                    i = 0;
                }
                eyVar = new ey(mediaCodec, (HandlerThread) ((cy) this.c).get(), gyVar, (gm6) qpVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) qpVar.d;
            if (surface == null && ((mq6) qpVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            eyVar.p((MediaFormat) qpVar.b, surface, (MediaCrypto) qpVar.e, i);
            return eyVar;
        } catch (Exception e3) {
            e = e3;
            eyVar2 = eyVar;
            if (eyVar2 == null) {
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
            } else {
                eyVar2.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        nm4 nm4Var = (nm4) this.c;
        float f5 = ((tm) this.d).c;
        if (f5 > 0.0f && f2 > f) {
            TextPaint textPaint = nm4Var.a;
            TextPaint textPaint2 = nm4Var.a;
            if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
                nm4Var.w(f4);
            }
            nm4Var.u(i);
            float c = nm4Var.c();
            if (c > 0.0f) {
                float min = Math.min(1.0f, (f2 - f) / c);
                int ceil = (int) Math.ceil(f4);
                if (pf6.a0) {
                    f = f2 - (c * min);
                }
                canvas.save();
                canvas.translate(f, f3);
                canvas.scale(min, min);
                nm4Var.setBounds(0, -ceil, ol.M(4000.0f), ceil);
                nm4Var.C = (int) (i2 * f5);
                Shader shader2 = textPaint2.getShader();
                if (shader != null) {
                    textPaint2.setShader(shader);
                }
                nm4Var.draw(canvas);
                if (shader != null) {
                    textPaint2.setShader(shader2);
                }
                canvas.restore();
            }
        }
    }

    public final void e() {
        switch (this.a) {
            case 6:
                this.b = false;
                return;
            default:
                this.b = false;
                return;
        }
    }

    public final void f() {
        fz9 fz9Var = (fz9) this.c;
        h76 m = fz9Var.m();
        if (m.b == w66.b) {
            m.a(new ib9(fz9Var, (byte) 0));
            final ap apVar = (ap) this.d;
            if (!apVar.c) {
                m.a(new c76() {
                    @Override
                    public final void b(f76 f76Var, v66 v66Var) {
                        v66 v66Var2 = v66.ON_START;
                        ap apVar2 = ap.this;
                        if (v66Var == v66Var2) {
                            apVar2.e = true;
                        } else if (v66Var == v66.ON_STOP) {
                            apVar2.e = false;
                        }
                    }
                });
                apVar.c = true;
                this.b = true;
                return;
            }
            knb.g("SavedStateRegistry was already attached.");
            return;
        }
        knb.g("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        h76 m = ((fz9) this.c).m();
        if (m.b.compareTo(w66.d) < 0) {
            ap apVar = (ap) this.d;
            if (apVar.c) {
                if (!apVar.d) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    apVar.a = bundle2;
                    apVar.d = true;
                    return;
                }
                knb.g("SavedStateRegistry was already restored.");
                return;
            }
            knb.g("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        w66 w66Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + w66Var).toString());
    }

    public final void h(Bundle bundle) {
        ap apVar = (ap) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) apVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        yx9 yx9Var = (yx9) apVar.f;
        wx9 wx9Var = new wx9(yx9Var);
        yx9Var.c.put(wx9Var, Boolean.FALSE);
        while (wx9Var.hasNext()) {
            Map.Entry entry = (Map.Entry) wx9Var.next();
            bundle2.putBundle((String) entry.getKey(), ((ez9) entry.getValue()).c());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void i(CharSequence charSequence, boolean z) {
        boolean z2;
        nm4 nm4Var = (nm4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        if (!isEmpty) {
            if (z && this.b && !pf6.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            nm4Var.t(charSequence, z2, true);
        }
        if (this.b != z3) {
            this.b = z3;
            if (!z) {
                ((tm) this.d).f(z3, true);
            }
        }
        nm4Var.invalidateSelf();
    }

    public final synchronized yb6 j() {
        return (yb6) this.c;
    }

    public final byte[] k() {
        zjd zjdVar;
        xv7 xv7Var;
        dwd dwdVar;
        xv7 xv7Var2;
        ztd ztdVar;
        xv7 xv7Var3;
        switch (this.a) {
            case 13:
                raf rafVar = raf.h;
                hea heaVar = (hea) this.c;
                ((x3f) this.d).h = false;
                x3f x3fVar = (x3f) this.d;
                x3fVar.f = Boolean.FALSE;
                heaVar.a = new j4f(x3fVar);
                try {
                    raf.n();
                    pte pteVar = new pte(heaVar);
                    hkd hkdVar = new hkd((byte) 0);
                    rafVar.a(hkdVar);
                    HashMap hashMap = new HashMap(hkdVar.b);
                    HashMap hashMap2 = new HashMap(hkdVar.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        zjdVar = new zjd(byteArrayOutputStream, hashMap, hashMap2);
                        xv7Var = (xv7) hashMap.get(pte.class);
                    } catch (IOException unused) {
                    }
                    if (xv7Var != null) {
                        xv7Var.a(pteVar, zjdVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(pte.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                kj5 kj5Var = kj5.r;
                qp qpVar = (qp) this.c;
                ((x3f) this.d).h = false;
                x3f x3fVar2 = (x3f) this.d;
                x3fVar2.f = Boolean.FALSE;
                qpVar.a = new mcf(x3fVar2);
                try {
                    xgf.D0();
                    x4f x4fVar = new x4f(qpVar);
                    hkd hkdVar2 = new hkd((byte) 2);
                    kj5Var.i(hkdVar2);
                    HashMap hashMap3 = new HashMap(hkdVar2.b);
                    HashMap hashMap4 = new HashMap(hkdVar2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        dwdVar = new dwd(byteArrayOutputStream2, hashMap3, hashMap4);
                        xv7Var2 = (xv7) hashMap3.get(x4f.class);
                    } catch (IOException unused2) {
                    }
                    if (xv7Var2 != null) {
                        xv7Var2.a(x4fVar, dwdVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(x4f.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                kqf kqfVar = kqf.E;
                zf4 zf4Var = (zf4) this.c;
                ((x3f) this.d).h = false;
                x3f x3fVar3 = (x3f) this.d;
                x3fVar3.f = Boolean.FALSE;
                zf4Var.a = new jof(x3fVar3);
                try {
                    kqf.T();
                    ahf ahfVar = new ahf(zf4Var);
                    hkd hkdVar3 = new hkd((byte) 1);
                    kqfVar.A(hkdVar3);
                    HashMap hashMap5 = new HashMap(hkdVar3.b);
                    HashMap hashMap6 = new HashMap(hkdVar3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        ztdVar = new ztd(byteArrayOutputStream3, hashMap5, hashMap6);
                        xv7Var3 = (xv7) hashMap5.get(ahf.class);
                    } catch (IOException unused3) {
                    }
                    if (xv7Var3 != null) {
                        xv7Var3.a(ahfVar, ztdVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(ahf.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public dy(jd4 jd4Var, yb6 yb6Var) {
        this.a = (byte) 12;
        this.d = jd4Var;
        this.b = true;
        this.c = yb6Var;
    }

    public dy(qsa qsaVar, Object obj, byte b) {
        this.a = b;
        this.d = qsaVar;
        this.c = obj;
    }

    public dy(String str, String str2, boolean z) {
        this.a = (byte) 15;
        this.d = str;
        this.c = str2;
        this.b = z;
    }

    public dy(qp qpVar, int i) {
        this.a = (byte) 14;
        this.d = new Object();
        this.c = qpVar;
        xgf.D0();
        this.b = i;
    }

    public dy(zf4 zf4Var, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = zf4Var;
        kqf.T();
        this.b = i;
    }

    public dy(hea heaVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = heaVar;
        raf.n();
        this.b = i;
    }

    public dy() {
        this.a = (byte) 5;
    }

    public dy(fz9 fz9Var) {
        this.a = (byte) 8;
        this.c = fz9Var;
        this.d = new ap();
    }

    public dy(View view, float f) {
        this.a = (byte) 3;
        nm4 nm4Var = new nm4(view, (byte) 0);
        this.c = nm4Var;
        nm4Var.w(f);
        j63 j63Var = j63.h;
        nm4Var.m(0.3f, 420L, 6.0f, j63Var);
        nm4Var.B = 0.2f;
        nm4Var.K = true;
        nm4Var.N = ol.M(4000.0f);
        nm4Var.L = true;
        tm tmVar = new tm(view, 0L, 220L, j63Var);
        this.d = tmVar;
        tmVar.e(true, 0.0f);
    }

    public dy(ds2 ds2Var, wr2 wr2Var) {
        this.a = (byte) 4;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public dy(ph0 ph0Var) {
        this.a = (byte) 2;
        ph0Var.getClass();
        this.c = ph0Var;
        this.d = new qw6();
    }

    public dy(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public dy(cy cyVar, cy cyVar2) {
        this.a = (byte) 0;
        this.c = cyVar;
        this.d = cyVar2;
        this.b = true;
    }

    public dy(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public dy(dw1 dw1Var, cn0 cn0Var) {
        this.a = (byte) 1;
        this.c = dw1Var;
        this.d = cn0Var;
    }

    public dy(otc otcVar) {
        this.a = (byte) 10;
        this.d = otcVar;
        this.c = new int[2];
    }
}
