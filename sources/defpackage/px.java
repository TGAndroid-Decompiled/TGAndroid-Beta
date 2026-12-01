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
public final class px implements np6, me9 {
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;

    public px(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            zd4.g(e, true);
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
                zd4.g(e2, true);
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        cb6 cb6Var;
        boolean z;
        byd bydVar = (byd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            cb6Var = ((eb6) this.c).b;
            z = this.b;
            ((eb6) this.c).b = null;
        }
        if (cb6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            mof.U3(bydVar, cb6Var, z, taskCompletionSource);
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
    public final qx a(dp dpVar) {
        MediaCodec mediaCodec;
        qp6 sxVar;
        int i;
        qx qxVar;
        String str = ((sp6) dpVar.a).a;
        qx qxVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    sxVar = new xm8(mediaCodec, (byte) 20);
                    i = 4;
                } else {
                    sxVar = new sx(mediaCodec, (HandlerThread) ((ox) this.d).get());
                    i = 0;
                }
                qxVar = new qx(mediaCodec, (HandlerThread) ((ox) this.c).get(), sxVar, (ll6) dpVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) dpVar.d;
            if (surface == null && ((sp6) dpVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            qxVar.p((MediaFormat) dpVar.b, surface, (MediaCrypto) dpVar.e, i);
            return qxVar;
        } catch (Exception e3) {
            e = e3;
            qxVar2 = qxVar;
            if (qxVar2 == null) {
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
            } else {
                qxVar2.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        sl4 sl4Var = (sl4) this.c;
        float f5 = ((lm) this.d).c;
        if (f5 > 0.0f && f2 > f) {
            TextPaint textPaint = sl4Var.a;
            TextPaint textPaint2 = sl4Var.a;
            if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
                sl4Var.w(f4);
            }
            sl4Var.u(i);
            float c = sl4Var.c();
            if (c > 0.0f) {
                float min = Math.min(1.0f, (f2 - f) / c);
                int ceil = (int) Math.ceil(f4);
                if (ue6.a0) {
                    f = f2 - (c * min);
                }
                canvas.save();
                canvas.translate(f, f3);
                canvas.scale(min, min);
                sl4Var.setBounds(0, -ceil, gl.M(4000.0f), ceil);
                sl4Var.C = (int) (i2 * f5);
                Shader shader2 = textPaint2.getShader();
                if (shader != null) {
                    textPaint2.setShader(shader);
                }
                sl4Var.draw(canvas);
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
        py9 py9Var = (py9) this.c;
        m66 m = py9Var.m();
        if (m.b == b66.b) {
            m.a(new qa9(py9Var, (byte) 0));
            final no noVar = (no) this.d;
            if (!noVar.c) {
                m.a(new h66() {
                    @Override
                    public final void b(k66 k66Var, a66 a66Var) {
                        a66 a66Var2 = a66.ON_START;
                        no noVar2 = no.this;
                        if (a66Var == a66Var2) {
                            noVar2.e = true;
                        } else if (a66Var == a66.ON_STOP) {
                            noVar2.e = false;
                        }
                    }
                });
                noVar.c = true;
                this.b = true;
                return;
            }
            rmb.g("SavedStateRegistry was already attached.");
            return;
        }
        rmb.g("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        m66 m = ((py9) this.c).m();
        if (m.b.compareTo(b66.d) < 0) {
            no noVar = (no) this.d;
            if (noVar.c) {
                if (!noVar.d) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    noVar.a = bundle2;
                    noVar.d = true;
                    return;
                }
                rmb.g("SavedStateRegistry was already restored.");
                return;
            }
            rmb.g("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        b66 b66Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + b66Var).toString());
    }

    public final void h(Bundle bundle) {
        no noVar = (no) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) noVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        ix9 ix9Var = (ix9) noVar.f;
        gx9 gx9Var = new gx9(ix9Var);
        ix9Var.c.put(gx9Var, Boolean.FALSE);
        while (gx9Var.hasNext()) {
            Map.Entry entry = (Map.Entry) gx9Var.next();
            bundle2.putBundle((String) entry.getKey(), ((oy9) entry.getValue()).c());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void i(CharSequence charSequence, boolean z) {
        boolean z2;
        sl4 sl4Var = (sl4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        if (!isEmpty) {
            if (z && this.b && !ue6.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            sl4Var.t(charSequence, z2, true);
        }
        if (this.b != z3) {
            this.b = z3;
            if (!z) {
                ((lm) this.d).f(z3, true);
            }
        }
        sl4Var.invalidateSelf();
    }

    public final synchronized eb6 j() {
        return (eb6) this.c;
    }

    public final byte[] k() {
        ajd ajdVar;
        hv7 hv7Var;
        evd evdVar;
        hv7 hv7Var2;
        atd atdVar;
        hv7 hv7Var3;
        switch (this.a) {
            case 13:
                r9f r9fVar = r9f.h;
                sda sdaVar = (sda) this.c;
                ((z2f) this.d).h = false;
                z2f z2fVar = (z2f) this.d;
                z2fVar.f = Boolean.FALSE;
                sdaVar.a = new l3f(z2fVar);
                try {
                    r9f.p();
                    qse qseVar = new qse(sdaVar);
                    k19 k19Var = new k19((byte) 1);
                    r9fVar.e(k19Var);
                    HashMap hashMap = new HashMap(k19Var.b);
                    HashMap hashMap2 = new HashMap(k19Var.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ajdVar = new ajd(byteArrayOutputStream, hashMap, hashMap2);
                        hv7Var = (hv7) hashMap.get(qse.class);
                    } catch (IOException unused) {
                    }
                    if (hv7Var != null) {
                        hv7Var.a(qseVar, ajdVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(qse.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                pi5 pi5Var = pi5.r;
                dp dpVar = (dp) this.c;
                ((z2f) this.d).h = false;
                z2f z2fVar2 = (z2f) this.d;
                z2fVar2.f = Boolean.FALSE;
                dpVar.a = new mbf(z2fVar2);
                try {
                    xff.B0();
                    z3f z3fVar = new z3f(dpVar);
                    k19 k19Var2 = new k19((byte) 3);
                    pi5Var.f(k19Var2);
                    HashMap hashMap3 = new HashMap(k19Var2.b);
                    HashMap hashMap4 = new HashMap(k19Var2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        evdVar = new evd(byteArrayOutputStream2, hashMap3, hashMap4);
                        hv7Var2 = (hv7) hashMap3.get(z3f.class);
                    } catch (IOException unused2) {
                    }
                    if (hv7Var2 != null) {
                        hv7Var2.a(z3fVar, evdVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(z3f.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                kpf kpfVar = kpf.E;
                df4 df4Var = (df4) this.c;
                ((z2f) this.d).h = false;
                z2f z2fVar3 = (z2f) this.d;
                z2fVar3.f = Boolean.FALSE;
                df4Var.a = new jnf(z2fVar3);
                try {
                    kpf.T();
                    agf agfVar = new agf(df4Var);
                    k19 k19Var3 = new k19((byte) 2);
                    kpfVar.A(k19Var3);
                    HashMap hashMap5 = new HashMap(k19Var3.b);
                    HashMap hashMap6 = new HashMap(k19Var3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        atdVar = new atd(byteArrayOutputStream3, hashMap5, hashMap6);
                        hv7Var3 = (hv7) hashMap5.get(agf.class);
                    } catch (IOException unused3) {
                    }
                    if (hv7Var3 != null) {
                        hv7Var3.a(agfVar, atdVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(agf.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public px(nc4 nc4Var, eb6 eb6Var) {
        this.a = (byte) 12;
        this.d = nc4Var;
        this.b = true;
        this.c = eb6Var;
    }

    public px(xra xraVar, Object obj, byte b) {
        this.a = b;
        this.d = xraVar;
        this.c = obj;
    }

    public px(String str, String str2, boolean z) {
        this.a = (byte) 15;
        this.d = str;
        this.c = str2;
        this.b = z;
    }

    public px(dp dpVar, int i) {
        this.a = (byte) 14;
        this.d = new Object();
        this.c = dpVar;
        xff.B0();
        this.b = i;
    }

    public px(df4 df4Var, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = df4Var;
        kpf.T();
        this.b = i;
    }

    public px(sda sdaVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = sdaVar;
        r9f.p();
        this.b = i;
    }

    public px() {
        this.a = (byte) 5;
    }

    public px(View view) {
        this.a = (byte) 3;
        sl4 sl4Var = new sl4(view);
        this.c = sl4Var;
        sl4Var.K = false;
        sl4Var.N = gl.M(4000.0f);
        sl4Var.L = true;
        lm lmVar = new lm(view, 0L, 220L, q53.h);
        this.d = lmVar;
        lmVar.e(true, 0.0f);
    }

    public px(py9 py9Var) {
        this.a = (byte) 8;
        this.c = py9Var;
        this.d = new no();
    }

    public px(qr2 qr2Var, jr2 jr2Var) {
        this.a = (byte) 4;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public px(ch0 ch0Var) {
        this.a = (byte) 2;
        ch0Var.getClass();
        this.c = ch0Var;
        this.d = new wv6();
    }

    public px(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public px(ox oxVar, ox oxVar2) {
        this.a = (byte) 0;
        this.c = oxVar;
        this.d = oxVar2;
        this.b = true;
    }

    public px(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public px(qv1 qv1Var, qm0 qm0Var) {
        this.a = (byte) 1;
        this.c = qv1Var;
        this.d = qm0Var;
    }

    public px(tsc tscVar) {
        this.a = (byte) 10;
        this.d = tscVar;
        this.c = new int[2];
    }
}
