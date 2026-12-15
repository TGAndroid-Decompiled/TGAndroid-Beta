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
public final class oy implements dt6, ui9 {
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;

    public oy(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            cg4.g(e, true);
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
                cg4.g(e2, true);
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        re6 re6Var;
        boolean z;
        m3e m3eVar = (m3e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            re6Var = ((te6) this.c).b;
            z = this.b;
            ((te6) this.c).b = null;
        }
        if (re6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            ytf.X3(m3eVar, re6Var, z, taskCompletionSource);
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
    public final py a(eq eqVar) {
        MediaCodec mediaCodec;
        gt6 ryVar;
        int i;
        py pyVar;
        String str = ((it6) eqVar.a).a;
        py pyVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    ryVar = new lv8(mediaCodec, (byte) 21);
                    i = 4;
                } else {
                    ryVar = new ry(mediaCodec, (HandlerThread) ((ny) this.d).get());
                    i = 0;
                }
                pyVar = new py(mediaCodec, (HandlerThread) ((ny) this.c).get(), ryVar, (cp6) eqVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) eqVar.d;
            if (surface == null && ((it6) eqVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            pyVar.b((MediaFormat) eqVar.b, surface, (MediaCrypto) eqVar.e, i);
            return pyVar;
        } catch (Exception e3) {
            e = e3;
            pyVar2 = pyVar;
            if (pyVar2 == null) {
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
            } else {
                pyVar2.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        sn4 sn4Var = (sn4) this.c;
        float f5 = ((gn) this.d).c;
        if (f5 > 0.0f && f2 > f) {
            TextPaint textPaint = sn4Var.a;
            TextPaint textPaint2 = sn4Var.a;
            if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
                sn4Var.w(f4);
            }
            sn4Var.u(i);
            float c = sn4Var.c();
            if (c > 0.0f) {
                float min = Math.min(1.0f, (f2 - f) / c);
                int ceil = (int) Math.ceil(f4);
                if (ki6.a0) {
                    f = f2 - (c * min);
                }
                canvas.save();
                canvas.translate(f, f3);
                canvas.scale(min, min);
                sn4Var.setBounds(0, -ceil, bm.M(4000.0f), ceil);
                sn4Var.C = (int) (i2 * f5);
                Shader shader2 = textPaint2.getShader();
                if (shader != null) {
                    textPaint2.setShader(shader);
                }
                sn4Var.draw(canvas);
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
        v2a v2aVar = (v2a) this.c;
        ca6 m = v2aVar.m();
        if (m.b == r96.b) {
            m.a(new cf9(v2aVar, (byte) 0));
            final op opVar = (op) this.d;
            if (!opVar.c) {
                m.a(new x96() {
                    @Override
                    public final void b(aa6 aa6Var, q96 q96Var) {
                        q96 q96Var2 = q96.ON_START;
                        op opVar2 = op.this;
                        if (q96Var == q96Var2) {
                            opVar2.e = true;
                        } else if (q96Var == q96.ON_STOP) {
                            opVar2.e = false;
                        }
                    }
                });
                opVar.c = true;
                this.b = true;
                return;
            }
            vrb.b("SavedStateRegistry was already attached.");
            return;
        }
        vrb.b("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        ca6 m = ((v2a) this.c).m();
        if (m.b.compareTo(r96.d) < 0) {
            op opVar = (op) this.d;
            if (opVar.c) {
                if (!opVar.d) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    opVar.a = bundle2;
                    opVar.d = true;
                    return;
                }
                vrb.b("SavedStateRegistry was already restored.");
                return;
            }
            vrb.b("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        r96 r96Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + r96Var).toString());
    }

    public final void h(Bundle bundle) {
        op opVar = (op) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) opVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        o1a o1aVar = (o1a) opVar.f;
        m1a m1aVar = new m1a(o1aVar);
        o1aVar.c.put(m1aVar, Boolean.FALSE);
        while (m1aVar.hasNext()) {
            Map.Entry entry = (Map.Entry) m1aVar.next();
            bundle2.putBundle((String) entry.getKey(), ((u2a) entry.getValue()).c());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void i(CharSequence charSequence, boolean z) {
        boolean z2;
        sn4 sn4Var = (sn4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        if (!isEmpty) {
            if (z && this.b && !ki6.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            sn4Var.t(charSequence, z2, true);
        }
        if (this.b != z3) {
            this.b = z3;
            if (!z) {
                ((gn) this.d).f(z3, true);
            }
        }
        sn4Var.invalidateSelf();
    }

    public final synchronized te6 j() {
        return (te6) this.c;
    }

    public final byte[] k() {
        lod lodVar;
        iz7 iz7Var;
        p0e p0eVar;
        iz7 iz7Var2;
        lyd lydVar;
        iz7 iz7Var3;
        switch (this.a) {
            case 13:
                cff cffVar = cff.h;
                s9d s9dVar = (s9d) this.c;
                ((j8f) this.d).h = false;
                j8f j8fVar = (j8f) this.d;
                j8fVar.f = Boolean.FALSE;
                s9dVar.a = new v8f(j8fVar);
                try {
                    cff.l();
                    bye byeVar = new bye(s9dVar);
                    tod todVar = new tod((byte) 0);
                    cffVar.d(todVar);
                    HashMap hashMap = new HashMap(todVar.b);
                    HashMap hashMap2 = new HashMap(todVar.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        lodVar = new lod(byteArrayOutputStream, hashMap, hashMap2);
                        iz7Var = (iz7) hashMap.get(bye.class);
                    } catch (IOException unused) {
                    }
                    if (iz7Var != null) {
                        iz7Var.a(byeVar, lodVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(bye.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                cm5 cm5Var = cm5.r;
                eq eqVar = (eq) this.c;
                ((j8f) this.d).h = false;
                j8f j8fVar2 = (j8f) this.d;
                j8fVar2.f = Boolean.FALSE;
                eqVar.a = new xgf(j8fVar2);
                try {
                    ilf.p0();
                    j9f j9fVar = new j9f(eqVar);
                    tod todVar2 = new tod((byte) 2);
                    cm5Var.d(todVar2);
                    HashMap hashMap3 = new HashMap(todVar2.b);
                    HashMap hashMap4 = new HashMap(todVar2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        p0eVar = new p0e(byteArrayOutputStream2, hashMap3, hashMap4);
                        iz7Var2 = (iz7) hashMap3.get(j9f.class);
                    } catch (IOException unused2) {
                    }
                    if (iz7Var2 != null) {
                        iz7Var2.a(j9fVar, p0eVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(j9f.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                wuf wufVar = wuf.E;
                hh4 hh4Var = (hh4) this.c;
                ((j8f) this.d).h = false;
                j8f j8fVar3 = (j8f) this.d;
                j8fVar3.f = Boolean.FALSE;
                hh4Var.a = new vsf(j8fVar3);
                try {
                    wuf.S();
                    llf llfVar = new llf(hh4Var);
                    tod todVar3 = new tod((byte) 1);
                    wufVar.z(todVar3);
                    HashMap hashMap5 = new HashMap(todVar3.b);
                    HashMap hashMap6 = new HashMap(todVar3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        lydVar = new lyd(byteArrayOutputStream3, hashMap5, hashMap6);
                        iz7Var3 = (iz7) hashMap5.get(llf.class);
                    } catch (IOException unused3) {
                    }
                    if (iz7Var3 != null) {
                        iz7Var3.a(llfVar, lydVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(llf.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public oy(qe4 qe4Var, te6 te6Var) {
        this.a = (byte) 12;
        this.d = qe4Var;
        this.b = true;
        this.c = te6Var;
    }

    public oy(qwa qwaVar, Object obj, byte b) {
        this.a = b;
        this.d = qwaVar;
        this.c = obj;
    }

    public oy(String str, String str2, boolean z) {
        this.a = (byte) 15;
        this.d = str;
        this.c = str2;
        this.b = z;
    }

    public oy(eq eqVar, int i) {
        this.a = (byte) 14;
        this.d = new Object();
        this.c = eqVar;
        ilf.p0();
        this.b = i;
    }

    public oy(hh4 hh4Var, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = hh4Var;
        wuf.S();
        this.b = i;
    }

    public oy(s9d s9dVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = s9dVar;
        cff.l();
        this.b = i;
    }

    public oy() {
        this.a = (byte) 5;
    }

    public oy(v2a v2aVar) {
        this.a = (byte) 8;
        this.c = v2aVar;
        this.d = new op();
    }

    public oy(View view, float f) {
        this.a = (byte) 3;
        sn4 sn4Var = new sn4(view, (byte) 0);
        this.c = sn4Var;
        sn4Var.w(f);
        f73 f73Var = f73.h;
        sn4Var.m(0.3f, 420L, 6.0f, f73Var);
        sn4Var.B = 0.2f;
        sn4Var.K = true;
        sn4Var.N = bm.M(4000.0f);
        sn4Var.L = true;
        gn gnVar = new gn(view, 0L, 220L, f73Var);
        this.d = gnVar;
        gnVar.e(true, 0.0f);
    }

    public oy(ys2 ys2Var, rs2 rs2Var) {
        this.a = (byte) 4;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public oy(bi0 bi0Var) {
        this.a = (byte) 2;
        bi0Var.getClass();
        this.c = bi0Var;
        this.d = new bz6();
    }

    public oy(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public oy(ny nyVar, ny nyVar2) {
        this.a = (byte) 0;
        this.c = nyVar;
        this.d = nyVar2;
        this.b = true;
    }

    public oy(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public oy(jw1 jw1Var, on0 on0Var) {
        this.a = (byte) 1;
        this.c = jw1Var;
        this.d = on0Var;
    }

    public oy(ayc aycVar) {
        this.a = (byte) 10;
        this.d = aycVar;
        this.c = new int[2];
    }
}
