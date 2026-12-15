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
public final class oy implements bt6, si9 {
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
        pe6 pe6Var;
        boolean z;
        k3e k3eVar = (k3e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            pe6Var = ((re6) this.c).b;
            z = this.b;
            ((re6) this.c).b = null;
        }
        if (pe6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            wtf.X3(k3eVar, pe6Var, z, taskCompletionSource);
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
        et6 ryVar;
        int i;
        py pyVar;
        String str = ((gt6) eqVar.a).a;
        py pyVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    ryVar = new jv8(mediaCodec, (byte) 21);
                    i = 4;
                } else {
                    ryVar = new ry(mediaCodec, (HandlerThread) ((ny) this.d).get());
                    i = 0;
                }
                pyVar = new py(mediaCodec, (HandlerThread) ((ny) this.c).get(), ryVar, (ap6) eqVar.f);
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
            if (surface == null && ((gt6) eqVar.a).h && Build.VERSION.SDK_INT >= 35) {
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
                if (ii6.a0) {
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
        t2a t2aVar = (t2a) this.c;
        aa6 m = t2aVar.m();
        if (m.b == p96.b) {
            m.a(new af9(t2aVar, (byte) 0));
            final op opVar = (op) this.d;
            if (!opVar.c) {
                m.a(new v96() {
                    @Override
                    public final void b(y96 y96Var, o96 o96Var) {
                        o96 o96Var2 = o96.ON_START;
                        op opVar2 = op.this;
                        if (o96Var == o96Var2) {
                            opVar2.e = true;
                        } else if (o96Var == o96.ON_STOP) {
                            opVar2.e = false;
                        }
                    }
                });
                opVar.c = true;
                this.b = true;
                return;
            }
            trb.b("SavedStateRegistry was already attached.");
            return;
        }
        trb.b("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        aa6 m = ((t2a) this.c).m();
        if (m.b.compareTo(p96.d) < 0) {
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
                trb.b("SavedStateRegistry was already restored.");
                return;
            }
            trb.b("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        p96 p96Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + p96Var).toString());
    }

    public final void h(Bundle bundle) {
        op opVar = (op) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) opVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        m1a m1aVar = (m1a) opVar.f;
        k1a k1aVar = new k1a(m1aVar);
        m1aVar.c.put(k1aVar, Boolean.FALSE);
        while (k1aVar.hasNext()) {
            Map.Entry entry = (Map.Entry) k1aVar.next();
            bundle2.putBundle((String) entry.getKey(), ((s2a) entry.getValue()).c());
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
            if (z && this.b && !ii6.a0) {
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

    public final synchronized re6 j() {
        return (re6) this.c;
    }

    public final byte[] k() {
        jod jodVar;
        gz7 gz7Var;
        n0e n0eVar;
        gz7 gz7Var2;
        jyd jydVar;
        gz7 gz7Var3;
        switch (this.a) {
            case 13:
                aff affVar = aff.h;
                q9d q9dVar = (q9d) this.c;
                ((h8f) this.d).h = false;
                h8f h8fVar = (h8f) this.d;
                h8fVar.f = Boolean.FALSE;
                q9dVar.a = new t8f(h8fVar);
                try {
                    aff.l();
                    zxe zxeVar = new zxe(q9dVar);
                    rod rodVar = new rod((byte) 0);
                    affVar.d(rodVar);
                    HashMap hashMap = new HashMap(rodVar.b);
                    HashMap hashMap2 = new HashMap(rodVar.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        jodVar = new jod(byteArrayOutputStream, hashMap, hashMap2);
                        gz7Var = (gz7) hashMap.get(zxe.class);
                    } catch (IOException unused) {
                    }
                    if (gz7Var != null) {
                        gz7Var.a(zxeVar, jodVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(zxe.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                am5 am5Var = am5.r;
                eq eqVar = (eq) this.c;
                ((h8f) this.d).h = false;
                h8f h8fVar2 = (h8f) this.d;
                h8fVar2.f = Boolean.FALSE;
                eqVar.a = new vgf(h8fVar2);
                try {
                    glf.p0();
                    h9f h9fVar = new h9f(eqVar);
                    rod rodVar2 = new rod((byte) 2);
                    am5Var.d(rodVar2);
                    HashMap hashMap3 = new HashMap(rodVar2.b);
                    HashMap hashMap4 = new HashMap(rodVar2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        n0eVar = new n0e(byteArrayOutputStream2, hashMap3, hashMap4);
                        gz7Var2 = (gz7) hashMap3.get(h9f.class);
                    } catch (IOException unused2) {
                    }
                    if (gz7Var2 != null) {
                        gz7Var2.a(h9fVar, n0eVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(h9f.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                uuf uufVar = uuf.E;
                hh4 hh4Var = (hh4) this.c;
                ((h8f) this.d).h = false;
                h8f h8fVar3 = (h8f) this.d;
                h8fVar3.f = Boolean.FALSE;
                hh4Var.a = new tsf(h8fVar3);
                try {
                    uuf.S();
                    jlf jlfVar = new jlf(hh4Var);
                    rod rodVar3 = new rod((byte) 1);
                    uufVar.z(rodVar3);
                    HashMap hashMap5 = new HashMap(rodVar3.b);
                    HashMap hashMap6 = new HashMap(rodVar3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        jydVar = new jyd(byteArrayOutputStream3, hashMap5, hashMap6);
                        gz7Var3 = (gz7) hashMap5.get(jlf.class);
                    } catch (IOException unused3) {
                    }
                    if (gz7Var3 != null) {
                        gz7Var3.a(jlfVar, jydVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(jlf.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public oy(qe4 qe4Var, re6 re6Var) {
        this.a = (byte) 12;
        this.d = qe4Var;
        this.b = true;
        this.c = re6Var;
    }

    public oy(owa owaVar, Object obj, byte b) {
        this.a = b;
        this.d = owaVar;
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
        glf.p0();
        this.b = i;
    }

    public oy(hh4 hh4Var, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = hh4Var;
        uuf.S();
        this.b = i;
    }

    public oy(q9d q9dVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = q9dVar;
        aff.l();
        this.b = i;
    }

    public oy() {
        this.a = (byte) 5;
    }

    public oy(t2a t2aVar) {
        this.a = (byte) 8;
        this.c = t2aVar;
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
        this.d = new zy6();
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

    public oy(yxc yxcVar) {
        this.a = (byte) 10;
        this.d = yxcVar;
        this.c = new int[2];
    }
}
