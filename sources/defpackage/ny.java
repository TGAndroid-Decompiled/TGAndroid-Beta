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
public final class ny implements ds6, mh9 {
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;

    public ny(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            lf4.g(e, true);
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
                lf4.g(e2, true);
            }
        }
    }

    public final void a(int i) {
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
    public final void accept(Object obj, Object obj2) {
        qd6 qd6Var;
        boolean z;
        g1e g1eVar = (g1e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            qd6Var = ((sd6) this.c).b;
            z = this.b;
            ((sd6) this.c).b = null;
        }
        if (qd6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            rrf.X3(g1eVar, qd6Var, z, taskCompletionSource);
        }
    }

    @Override
    public final oy b(dq dqVar) {
        MediaCodec mediaCodec;
        gs6 qyVar;
        int i;
        oy oyVar;
        String str = ((is6) dqVar.a).a;
        oy oyVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    qyVar = new uj9(mediaCodec, (byte) 13);
                    i = 4;
                } else {
                    qyVar = new qy(mediaCodec, (HandlerThread) ((my) this.d).get());
                    i = 0;
                }
                oyVar = new oy(mediaCodec, (HandlerThread) ((my) this.c).get(), qyVar, (bo6) dqVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) dqVar.d;
            if (surface == null && ((is6) dqVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            oyVar.p((MediaFormat) dqVar.b, surface, (MediaCrypto) dqVar.e, i);
            return oyVar;
        } catch (Exception e3) {
            e = e3;
            oyVar2 = oyVar;
            if (oyVar2 == null) {
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
            } else {
                oyVar2.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        bn4 bn4Var = (bn4) this.c;
        float f5 = ((fn) this.d).c;
        if (f5 > 0.0f && f2 > f) {
            TextPaint textPaint = bn4Var.a;
            TextPaint textPaint2 = bn4Var.a;
            if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
                bn4Var.w(f4);
            }
            bn4Var.u(i);
            float c = bn4Var.c();
            if (c > 0.0f) {
                float min = Math.min(1.0f, (f2 - f) / c);
                int ceil = (int) Math.ceil(f4);
                if (jh6.a0) {
                    f = f2 - (c * min);
                }
                canvas.save();
                canvas.translate(f, f3);
                canvas.scale(min, min);
                bn4Var.setBounds(0, -ceil, am.M(4000.0f), ceil);
                bn4Var.C = (int) (i2 * f5);
                Shader shader2 = textPaint2.getShader();
                if (shader != null) {
                    textPaint2.setShader(shader);
                }
                bn4Var.draw(canvas);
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
        j1a j1aVar = (j1a) this.c;
        b96 m = j1aVar.m();
        if (m.b == q86.b) {
            m.a(new ud9(j1aVar, (byte) 0));
            final np npVar = (np) this.d;
            if (!npVar.c) {
                m.a(new w86() {
                    @Override
                    public final void b(z86 z86Var, p86 p86Var) {
                        p86 p86Var2 = p86.ON_START;
                        np npVar2 = np.this;
                        if (p86Var == p86Var2) {
                            npVar2.e = true;
                        } else if (p86Var == p86.ON_STOP) {
                            npVar2.e = false;
                        }
                    }
                });
                npVar.c = true;
                this.b = true;
                return;
            }
            xpb.d("SavedStateRegistry was already attached.");
            return;
        }
        xpb.d("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        b96 m = ((j1a) this.c).m();
        if (m.b.compareTo(q86.d) < 0) {
            np npVar = (np) this.d;
            if (npVar.c) {
                if (!npVar.d) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    npVar.a = bundle2;
                    npVar.d = true;
                    return;
                }
                xpb.d("SavedStateRegistry was already restored.");
                return;
            }
            xpb.d("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        q86 q86Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + q86Var).toString());
    }

    public final void h(Bundle bundle) {
        np npVar = (np) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) npVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        c0a c0aVar = (c0a) npVar.f;
        a0a a0aVar = new a0a(c0aVar);
        c0aVar.c.put(a0aVar, Boolean.FALSE);
        while (a0aVar.hasNext()) {
            Map.Entry entry = (Map.Entry) a0aVar.next();
            bundle2.putBundle((String) entry.getKey(), ((i1a) entry.getValue()).c());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void i(CharSequence charSequence, boolean z) {
        boolean z2;
        bn4 bn4Var = (bn4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        if (!isEmpty) {
            if (z && this.b && !jh6.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            bn4Var.t(charSequence, z2, true);
        }
        if (this.b != z3) {
            this.b = z3;
            if (!z) {
                ((fn) this.d).f(z3, true);
            }
        }
        bn4Var.invalidateSelf();
    }

    public final synchronized sd6 j() {
        return (sd6) this.c;
    }

    public final byte[] k() {
        fmd fmdVar;
        fy7 fy7Var;
        jyd jydVar;
        fy7 fy7Var2;
        fwd fwdVar;
        fy7 fy7Var3;
        switch (this.a) {
            case 13:
                wcf wcfVar = wcf.h;
                k7d k7dVar = (k7d) this.c;
                ((c6f) this.d).h = false;
                c6f c6fVar = (c6f) this.d;
                c6fVar.f = Boolean.FALSE;
                k7dVar.a = new o6f(c6fVar);
                try {
                    wcf.o();
                    uve uveVar = new uve(k7dVar);
                    nmd nmdVar = new nmd((byte) 0);
                    wcfVar.a(nmdVar);
                    HashMap hashMap = new HashMap(nmdVar.b);
                    HashMap hashMap2 = new HashMap(nmdVar.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        fmdVar = new fmd(byteArrayOutputStream, hashMap, hashMap2);
                        fy7Var = (fy7) hashMap.get(uve.class);
                    } catch (IOException unused) {
                    }
                    if (fy7Var != null) {
                        fy7Var.a(uveVar, fmdVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(uve.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                cl5 cl5Var = cl5.r;
                dq dqVar = (dq) this.c;
                ((c6f) this.d).h = false;
                c6f c6fVar2 = (c6f) this.d;
                c6fVar2.f = Boolean.FALSE;
                dqVar.a = new ref(c6fVar2);
                try {
                    cjf.B0();
                    c7f c7fVar = new c7f(dqVar);
                    nmd nmdVar2 = new nmd((byte) 2);
                    cl5Var.d(nmdVar2);
                    HashMap hashMap3 = new HashMap(nmdVar2.b);
                    HashMap hashMap4 = new HashMap(nmdVar2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        jydVar = new jyd(byteArrayOutputStream2, hashMap3, hashMap4);
                        fy7Var2 = (fy7) hashMap3.get(c7f.class);
                    } catch (IOException unused2) {
                    }
                    if (fy7Var2 != null) {
                        fy7Var2.a(c7fVar, jydVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(c7f.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                psf psfVar = psf.E;
                qg4 qg4Var = (qg4) this.c;
                ((c6f) this.d).h = false;
                c6f c6fVar3 = (c6f) this.d;
                c6fVar3.f = Boolean.FALSE;
                qg4Var.a = new oqf(c6fVar3);
                try {
                    psf.S();
                    fjf fjfVar = new fjf(qg4Var);
                    nmd nmdVar3 = new nmd((byte) 1);
                    psfVar.y(nmdVar3);
                    HashMap hashMap5 = new HashMap(nmdVar3.b);
                    HashMap hashMap6 = new HashMap(nmdVar3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        fwdVar = new fwd(byteArrayOutputStream3, hashMap5, hashMap6);
                        fy7Var3 = (fy7) hashMap5.get(fjf.class);
                    } catch (IOException unused3) {
                    }
                    if (fy7Var3 != null) {
                        fy7Var3.a(fjfVar, fwdVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(fjf.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public ny(zd4 zd4Var, sd6 sd6Var) {
        this.a = (byte) 12;
        this.d = zd4Var;
        this.b = true;
        this.c = sd6Var;
    }

    public ny(cva cvaVar, Object obj, byte b) {
        this.a = b;
        this.d = cvaVar;
        this.c = obj;
    }

    public ny(String str, String str2, boolean z) {
        this.a = (byte) 15;
        this.d = str;
        this.c = str2;
        this.b = z;
    }

    public ny(dq dqVar, int i) {
        this.a = (byte) 14;
        this.d = new Object();
        this.c = dqVar;
        cjf.B0();
        this.b = i;
    }

    public ny(qg4 qg4Var, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = qg4Var;
        psf.S();
        this.b = i;
    }

    public ny(k7d k7dVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = k7dVar;
        wcf.o();
        this.b = i;
    }

    public ny() {
        this.a = (byte) 5;
    }

    public ny(j1a j1aVar) {
        this.a = (byte) 8;
        this.c = j1aVar;
        this.d = new np();
    }

    public ny(View view, float f) {
        this.a = (byte) 3;
        bn4 bn4Var = new bn4(view, (byte) 0);
        this.c = bn4Var;
        bn4Var.w(f);
        r63 r63Var = r63.h;
        bn4Var.m(0.3f, 420L, 6.0f, r63Var);
        bn4Var.B = 0.2f;
        bn4Var.K = true;
        bn4Var.N = am.M(4000.0f);
        bn4Var.L = true;
        fn fnVar = new fn(view, 0L, 220L, r63Var);
        this.d = fnVar;
        fnVar.e(true, 0.0f);
    }

    public ny(ms2 ms2Var, fs2 fs2Var) {
        this.a = (byte) 4;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public ny(bi0 bi0Var) {
        this.a = (byte) 2;
        bi0Var.getClass();
        this.c = bi0Var;
        this.d = new ay6();
    }

    public ny(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public ny(my myVar, my myVar2) {
        this.a = (byte) 0;
        this.c = myVar;
        this.d = myVar2;
        this.b = true;
    }

    public ny(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public ny(jw1 jw1Var, on0 on0Var) {
        this.a = (byte) 1;
        this.c = jw1Var;
        this.d = on0Var;
    }

    public ny(uvc uvcVar) {
        this.a = (byte) 10;
        this.d = uvcVar;
        this.c = new int[2];
    }
}
