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
public final class qx implements nn6, ac9 {
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;

    public qx(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            yc4.g(e, true);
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
                yc4.g(e2, true);
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        b96 b96Var;
        boolean z;
        evd evdVar = (evd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            b96Var = ((d96) this.c).b;
            z = this.b;
            ((d96) this.c).b = null;
        }
        if (b96Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            rlf.U3(evdVar, b96Var, z, taskCompletionSource);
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
    public final rx a(ep epVar) {
        MediaCodec mediaCodec;
        qn6 txVar;
        int i;
        rx rxVar;
        String str = ((sn6) epVar.a).a;
        rx rxVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    txVar = new us8(mediaCodec, (byte) 20);
                    i = 4;
                } else {
                    txVar = new tx(mediaCodec, (HandlerThread) ((px) this.d).get());
                    i = 0;
                }
                rxVar = new rx(mediaCodec, (HandlerThread) ((px) this.c).get(), txVar, (kj6) epVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) epVar.d;
            if (surface == null && ((sn6) epVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            rxVar.p((MediaFormat) epVar.b, surface, (MediaCrypto) epVar.e, i);
            return rxVar;
        } catch (Exception e3) {
            e = e3;
            rxVar2 = rxVar;
            if (rxVar2 == null) {
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
            } else {
                rxVar2.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        qk4 qk4Var = (qk4) this.c;
        float f5 = ((lm) this.d).c;
        if (f5 > 0.0f && f2 > f) {
            TextPaint textPaint = qk4Var.a;
            TextPaint textPaint2 = qk4Var.a;
            if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
                qk4Var.w(f4);
            }
            qk4Var.u(i);
            float c = qk4Var.c();
            if (c > 0.0f) {
                float min = Math.min(1.0f, (f2 - f) / c);
                int ceil = (int) Math.ceil(f4);
                if (sc6.a0) {
                    f = f2 - (c * min);
                }
                canvas.save();
                canvas.translate(f, f3);
                canvas.scale(min, min);
                qk4Var.setBounds(0, -ceil, gl.M(4000.0f), ceil);
                qk4Var.C = (int) (i2 * f5);
                Shader shader2 = textPaint2.getShader();
                if (shader != null) {
                    textPaint2.setShader(shader);
                }
                qk4Var.draw(canvas);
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
        ew9 ew9Var = (ew9) this.c;
        m46 m = ew9Var.m();
        if (m.b == b46.b) {
            m.a(new h89(ew9Var, (byte) 0));
            final oo ooVar = (oo) this.d;
            if (!ooVar.c) {
                m.a(new h46() {
                    @Override
                    public final void b(k46 k46Var, a46 a46Var) {
                        a46 a46Var2 = a46.ON_START;
                        oo ooVar2 = oo.this;
                        if (a46Var == a46Var2) {
                            ooVar2.e = true;
                        } else if (a46Var == a46.ON_STOP) {
                            ooVar2.e = false;
                        }
                    }
                });
                ooVar.c = true;
                this.b = true;
                return;
            }
            wtb.i("SavedStateRegistry was already attached.");
            return;
        }
        wtb.i("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        m46 m = ((ew9) this.c).m();
        if (m.b.compareTo(b46.d) < 0) {
            oo ooVar = (oo) this.d;
            if (ooVar.c) {
                if (!ooVar.d) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    ooVar.a = bundle2;
                    ooVar.d = true;
                    return;
                }
                wtb.i("SavedStateRegistry was already restored.");
                return;
            }
            wtb.i("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        b46 b46Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + b46Var).toString());
    }

    public final void h(Bundle bundle) {
        oo ooVar = (oo) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) ooVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        xu9 xu9Var = (xu9) ooVar.f;
        vu9 vu9Var = new vu9(xu9Var);
        xu9Var.c.put(vu9Var, Boolean.FALSE);
        while (vu9Var.hasNext()) {
            Map.Entry entry = (Map.Entry) vu9Var.next();
            bundle2.putBundle((String) entry.getKey(), ((dw9) entry.getValue()).c());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void i(CharSequence charSequence, boolean z) {
        boolean z2;
        qk4 qk4Var = (qk4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        if (!isEmpty) {
            if (z && this.b && !sc6.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            qk4Var.t(charSequence, z2, true);
        }
        if (this.b != z3) {
            this.b = z3;
            if (!z) {
                ((lm) this.d).f(z3, true);
            }
        }
        qk4Var.invalidateSelf();
    }

    public final synchronized d96 j() {
        return (d96) this.c;
    }

    public final byte[] k() {
        egd egdVar;
        us7 us7Var;
        hsd hsdVar;
        us7 us7Var2;
        dqd dqdVar;
        us7 us7Var3;
        switch (this.a) {
            case 13:
                w6f w6fVar = w6f.h;
                hba hbaVar = (hba) this.c;
                ((d0f) this.d).h = false;
                d0f d0fVar = (d0f) this.d;
                d0fVar.f = Boolean.FALSE;
                hbaVar.a = new p0f(d0fVar);
                try {
                    w6f.p();
                    vpe vpeVar = new vpe(hbaVar);
                    xy8 xy8Var = new xy8((byte) 1);
                    w6fVar.e(xy8Var);
                    HashMap hashMap = new HashMap(xy8Var.b);
                    HashMap hashMap2 = new HashMap(xy8Var.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        egdVar = new egd(byteArrayOutputStream, hashMap, hashMap2);
                        us7Var = (us7) hashMap.get(vpe.class);
                    } catch (IOException unused) {
                    }
                    if (us7Var != null) {
                        us7Var.a(vpeVar, egdVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(vpe.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                og5 og5Var = og5.r;
                ep epVar = (ep) this.c;
                ((d0f) this.d).h = false;
                d0f d0fVar2 = (d0f) this.d;
                d0fVar2.f = Boolean.FALSE;
                epVar.a = new r8f(d0fVar2);
                try {
                    cdf.D0();
                    d1f d1fVar = new d1f(epVar);
                    xy8 xy8Var2 = new xy8((byte) 3);
                    og5Var.e(xy8Var2);
                    HashMap hashMap3 = new HashMap(xy8Var2.b);
                    HashMap hashMap4 = new HashMap(xy8Var2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        hsdVar = new hsd(byteArrayOutputStream2, hashMap3, hashMap4);
                        us7Var2 = (us7) hashMap3.get(d1f.class);
                    } catch (IOException unused2) {
                    }
                    if (us7Var2 != null) {
                        us7Var2.a(d1fVar, hsdVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(d1f.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                pmf pmfVar = pmf.E;
                f0c f0cVar = (f0c) this.c;
                ((d0f) this.d).h = false;
                d0f d0fVar3 = (d0f) this.d;
                d0fVar3.f = Boolean.FALSE;
                f0cVar.a = new okf(d0fVar3);
                try {
                    pmf.S();
                    fdf fdfVar = new fdf(f0cVar);
                    xy8 xy8Var3 = new xy8((byte) 2);
                    pmfVar.A(xy8Var3);
                    HashMap hashMap5 = new HashMap(xy8Var3.b);
                    HashMap hashMap6 = new HashMap(xy8Var3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        dqdVar = new dqd(byteArrayOutputStream3, hashMap5, hashMap6);
                        us7Var3 = (us7) hashMap5.get(fdf.class);
                    } catch (IOException unused3) {
                    }
                    if (us7Var3 != null) {
                        us7Var3.a(fdfVar, dqdVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(fdf.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public qx(mb4 mb4Var, d96 d96Var) {
        this.a = (byte) 12;
        this.d = mb4Var;
        this.b = true;
        this.c = d96Var;
    }

    public qx(kpa kpaVar, Object obj, byte b) {
        this.a = b;
        this.d = kpaVar;
        this.c = obj;
    }

    public qx(String str, String str2, boolean z) {
        this.a = (byte) 15;
        this.d = str;
        this.c = str2;
        this.b = z;
    }

    public qx(ep epVar, int i) {
        this.a = (byte) 14;
        this.d = new Object();
        this.c = epVar;
        cdf.D0();
        this.b = i;
    }

    public qx(hba hbaVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = hbaVar;
        w6f.p();
        this.b = i;
    }

    public qx(f0c f0cVar, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = f0cVar;
        pmf.S();
        this.b = i;
    }

    public qx() {
        this.a = (byte) 5;
    }

    public qx(View view) {
        this.a = (byte) 3;
        qk4 qk4Var = new qk4(view);
        this.c = qk4Var;
        qk4Var.K = false;
        qk4Var.N = gl.M(4000.0f);
        qk4Var.L = true;
        lm lmVar = new lm(view, 0L, 220L, t43.h);
        this.d = lmVar;
        lmVar.e(true, 0.0f);
    }

    public qx(ew9 ew9Var) {
        this.a = (byte) 8;
        this.c = ew9Var;
        this.d = new oo();
    }

    public qx(wq2 wq2Var, pq2 pq2Var) {
        this.a = (byte) 4;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public qx(rg0 rg0Var) {
        this.a = (byte) 2;
        rg0Var.getClass();
        this.c = rg0Var;
        this.d = new xt6();
    }

    public qx(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public qx(px pxVar, px pxVar2) {
        this.a = (byte) 0;
        this.c = pxVar;
        this.d = pxVar2;
        this.b = true;
    }

    public qx(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public qx(ev1 ev1Var, fm0 fm0Var) {
        this.a = (byte) 1;
        this.c = ev1Var;
        this.d = fm0Var;
    }

    public qx(eqc eqcVar) {
        this.a = (byte) 10;
        this.d = eqcVar;
        this.c = new int[2];
    }
}
