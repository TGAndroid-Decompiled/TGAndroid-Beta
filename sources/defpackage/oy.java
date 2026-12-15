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
public final class oy implements ys6, oi9 {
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
            zf4.g(e, true);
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
                zf4.g(e2, true);
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        me6 me6Var;
        boolean z;
        y2e y2eVar = (y2e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            me6Var = ((oe6) this.c).b;
            z = this.b;
            ((oe6) this.c).b = null;
        }
        if (me6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            ktf.X3(y2eVar, me6Var, z, taskCompletionSource);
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
        bt6 ryVar;
        int i;
        py pyVar;
        String str = ((dt6) eqVar.a).a;
        py pyVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    ryVar = new fv8(mediaCodec, (byte) 21);
                    i = 4;
                } else {
                    ryVar = new ry(mediaCodec, (HandlerThread) ((ny) this.d).get());
                    i = 0;
                }
                pyVar = new py(mediaCodec, (HandlerThread) ((ny) this.c).get(), ryVar, (xo6) eqVar.f);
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
            if (surface == null && ((dt6) eqVar.a).h && Build.VERSION.SDK_INT >= 35) {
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
        pn4 pn4Var = (pn4) this.c;
        float f5 = ((gn) this.d).c;
        if (f5 > 0.0f && f2 > f) {
            TextPaint textPaint = pn4Var.a;
            TextPaint textPaint2 = pn4Var.a;
            if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
                pn4Var.w(f4);
            }
            pn4Var.u(i);
            float c = pn4Var.c();
            if (c > 0.0f) {
                float min = Math.min(1.0f, (f2 - f) / c);
                int ceil = (int) Math.ceil(f4);
                if (fi6.a0) {
                    f = f2 - (c * min);
                }
                canvas.save();
                canvas.translate(f, f3);
                canvas.scale(min, min);
                pn4Var.setBounds(0, -ceil, bm.M(4000.0f), ceil);
                pn4Var.C = (int) (i2 * f5);
                Shader shader2 = textPaint2.getShader();
                if (shader != null) {
                    textPaint2.setShader(shader);
                }
                pn4Var.draw(canvas);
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
        p2a p2aVar = (p2a) this.c;
        x96 m = p2aVar.m();
        if (m.b == m96.b) {
            m.a(new we9(p2aVar, (byte) 0));
            final op opVar = (op) this.d;
            if (!opVar.c) {
                m.a(new s96() {
                    @Override
                    public final void b(v96 v96Var, l96 l96Var) {
                        l96 l96Var2 = l96.ON_START;
                        op opVar2 = op.this;
                        if (l96Var == l96Var2) {
                            opVar2.e = true;
                        } else if (l96Var == l96.ON_STOP) {
                            opVar2.e = false;
                        }
                    }
                });
                opVar.c = true;
                this.b = true;
                return;
            }
            irb.b("SavedStateRegistry was already attached.");
            return;
        }
        irb.b("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        x96 m = ((p2a) this.c).m();
        if (m.b.compareTo(m96.d) < 0) {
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
                irb.b("SavedStateRegistry was already restored.");
                return;
            }
            irb.b("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        m96 m96Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + m96Var).toString());
    }

    public final void h(Bundle bundle) {
        op opVar = (op) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) opVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        i1a i1aVar = (i1a) opVar.f;
        g1a g1aVar = new g1a(i1aVar);
        i1aVar.c.put(g1aVar, Boolean.FALSE);
        while (g1aVar.hasNext()) {
            Map.Entry entry = (Map.Entry) g1aVar.next();
            bundle2.putBundle((String) entry.getKey(), ((o2a) entry.getValue()).c());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void i(CharSequence charSequence, boolean z) {
        boolean z2;
        pn4 pn4Var = (pn4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        if (!isEmpty) {
            if (z && this.b && !fi6.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            pn4Var.t(charSequence, z2, true);
        }
        if (this.b != z3) {
            this.b = z3;
            if (!z) {
                ((gn) this.d).f(z3, true);
            }
        }
        pn4Var.invalidateSelf();
    }

    public final synchronized oe6 j() {
        return (oe6) this.c;
    }

    public final byte[] k() {
        ynd yndVar;
        cz7 cz7Var;
        b0e b0eVar;
        cz7 cz7Var2;
        xxd xxdVar;
        cz7 cz7Var3;
        switch (this.a) {
            case 13:
                oef oefVar = oef.h;
                f9d f9dVar = (f9d) this.c;
                ((v7f) this.d).h = false;
                v7f v7fVar = (v7f) this.d;
                v7fVar.f = Boolean.FALSE;
                f9dVar.a = new h8f(v7fVar);
                try {
                    oef.l();
                    nxe nxeVar = new nxe(f9dVar);
                    t59 t59Var = new t59((byte) 1);
                    oefVar.d(t59Var);
                    HashMap hashMap = new HashMap(t59Var.b);
                    HashMap hashMap2 = new HashMap(t59Var.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        yndVar = new ynd(byteArrayOutputStream, hashMap, hashMap2);
                        cz7Var = (cz7) hashMap.get(nxe.class);
                    } catch (IOException unused) {
                    }
                    if (cz7Var != null) {
                        cz7Var.a(nxeVar, yndVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(nxe.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                xl5 xl5Var = xl5.r;
                eq eqVar = (eq) this.c;
                ((v7f) this.d).h = false;
                v7f v7fVar2 = (v7f) this.d;
                v7fVar2.f = Boolean.FALSE;
                eqVar.a = new jgf(v7fVar2);
                try {
                    ukf.p0();
                    v8f v8fVar = new v8f(eqVar);
                    t59 t59Var2 = new t59((byte) 3);
                    xl5Var.d(t59Var2);
                    HashMap hashMap3 = new HashMap(t59Var2.b);
                    HashMap hashMap4 = new HashMap(t59Var2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        b0eVar = new b0e(byteArrayOutputStream2, hashMap3, hashMap4);
                        cz7Var2 = (cz7) hashMap3.get(v8f.class);
                    } catch (IOException unused2) {
                    }
                    if (cz7Var2 != null) {
                        cz7Var2.a(v8fVar, b0eVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(v8f.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                iuf iufVar = iuf.E;
                eh4 eh4Var = (eh4) this.c;
                ((v7f) this.d).h = false;
                v7f v7fVar3 = (v7f) this.d;
                v7fVar3.f = Boolean.FALSE;
                eh4Var.a = new hsf(v7fVar3);
                try {
                    iuf.S();
                    xkf xkfVar = new xkf(eh4Var);
                    t59 t59Var3 = new t59((byte) 2);
                    iufVar.z(t59Var3);
                    HashMap hashMap5 = new HashMap(t59Var3.b);
                    HashMap hashMap6 = new HashMap(t59Var3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        xxdVar = new xxd(byteArrayOutputStream3, hashMap5, hashMap6);
                        cz7Var3 = (cz7) hashMap5.get(xkf.class);
                    } catch (IOException unused3) {
                    }
                    if (cz7Var3 != null) {
                        cz7Var3.a(xkfVar, xxdVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(xkf.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public oy(ne4 ne4Var, oe6 oe6Var) {
        this.a = (byte) 12;
        this.d = ne4Var;
        this.b = true;
        this.c = oe6Var;
    }

    public oy(kwa kwaVar, Object obj, byte b) {
        this.a = b;
        this.d = kwaVar;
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
        ukf.p0();
        this.b = i;
    }

    public oy(eh4 eh4Var, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = eh4Var;
        iuf.S();
        this.b = i;
    }

    public oy(f9d f9dVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = f9dVar;
        oef.l();
        this.b = i;
    }

    public oy() {
        this.a = (byte) 5;
    }

    public oy(p2a p2aVar) {
        this.a = (byte) 8;
        this.c = p2aVar;
        this.d = new op();
    }

    public oy(View view, float f) {
        this.a = (byte) 3;
        pn4 pn4Var = new pn4(view, (byte) 0);
        this.c = pn4Var;
        pn4Var.w(f);
        f73 f73Var = f73.h;
        pn4Var.m(0.3f, 420L, 6.0f, f73Var);
        pn4Var.B = 0.2f;
        pn4Var.K = true;
        pn4Var.N = bm.M(4000.0f);
        pn4Var.L = true;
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
        this.d = new vy6();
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

    public oy(nxc nxcVar) {
        this.a = (byte) 10;
        this.d = nxcVar;
        this.c = new int[2];
    }
}
