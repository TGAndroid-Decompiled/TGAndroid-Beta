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
public final class oy implements at6, ri9 {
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
            bg4.g(e, true);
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
                bg4.g(e2, true);
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        oe6 oe6Var;
        boolean z;
        i3e i3eVar = (i3e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            oe6Var = ((qe6) this.c).b;
            z = this.b;
            ((qe6) this.c).b = null;
        }
        if (oe6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            utf.X3(i3eVar, oe6Var, z, taskCompletionSource);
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
        dt6 ryVar;
        int i;
        py pyVar;
        String str = ((ft6) eqVar.a).a;
        py pyVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    ryVar = new iv8(mediaCodec, (byte) 21);
                    i = 4;
                } else {
                    ryVar = new ry(mediaCodec, (HandlerThread) ((ny) this.d).get());
                    i = 0;
                }
                pyVar = new py(mediaCodec, (HandlerThread) ((ny) this.c).get(), ryVar, (zo6) eqVar.f);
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
            if (surface == null && ((ft6) eqVar.a).h && Build.VERSION.SDK_INT >= 35) {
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
        rn4 rn4Var = (rn4) this.c;
        float f5 = ((gn) this.d).c;
        if (f5 > 0.0f && f2 > f) {
            TextPaint textPaint = rn4Var.a;
            TextPaint textPaint2 = rn4Var.a;
            if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
                rn4Var.w(f4);
            }
            rn4Var.u(i);
            float c = rn4Var.c();
            if (c > 0.0f) {
                float min = Math.min(1.0f, (f2 - f) / c);
                int ceil = (int) Math.ceil(f4);
                if (hi6.a0) {
                    f = f2 - (c * min);
                }
                canvas.save();
                canvas.translate(f, f3);
                canvas.scale(min, min);
                rn4Var.setBounds(0, -ceil, bm.M(4000.0f), ceil);
                rn4Var.C = (int) (i2 * f5);
                Shader shader2 = textPaint2.getShader();
                if (shader != null) {
                    textPaint2.setShader(shader);
                }
                rn4Var.draw(canvas);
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
        s2a s2aVar = (s2a) this.c;
        z96 m = s2aVar.m();
        if (m.b == o96.b) {
            m.a(new ze9(s2aVar, (byte) 0));
            final op opVar = (op) this.d;
            if (!opVar.c) {
                m.a(new u96() {
                    @Override
                    public final void b(x96 x96Var, n96 n96Var) {
                        n96 n96Var2 = n96.ON_START;
                        op opVar2 = op.this;
                        if (n96Var == n96Var2) {
                            opVar2.e = true;
                        } else if (n96Var == n96.ON_STOP) {
                            opVar2.e = false;
                        }
                    }
                });
                opVar.c = true;
                this.b = true;
                return;
            }
            prb.b("SavedStateRegistry was already attached.");
            return;
        }
        prb.b("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        z96 m = ((s2a) this.c).m();
        if (m.b.compareTo(o96.d) < 0) {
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
                prb.b("SavedStateRegistry was already restored.");
                return;
            }
            prb.b("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        o96 o96Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + o96Var).toString());
    }

    public final void h(Bundle bundle) {
        op opVar = (op) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) opVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        l1a l1aVar = (l1a) opVar.f;
        j1a j1aVar = new j1a(l1aVar);
        l1aVar.c.put(j1aVar, Boolean.FALSE);
        while (j1aVar.hasNext()) {
            Map.Entry entry = (Map.Entry) j1aVar.next();
            bundle2.putBundle((String) entry.getKey(), ((r2a) entry.getValue()).c());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void i(CharSequence charSequence, boolean z) {
        boolean z2;
        rn4 rn4Var = (rn4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        if (!isEmpty) {
            if (z && this.b && !hi6.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            rn4Var.t(charSequence, z2, true);
        }
        if (this.b != z3) {
            this.b = z3;
            if (!z) {
                ((gn) this.d).f(z3, true);
            }
        }
        rn4Var.invalidateSelf();
    }

    public final synchronized qe6 j() {
        return (qe6) this.c;
    }

    public final byte[] k() {
        hod hodVar;
        fz7 fz7Var;
        l0e l0eVar;
        fz7 fz7Var2;
        hyd hydVar;
        fz7 fz7Var3;
        switch (this.a) {
            case 13:
                yef yefVar = yef.h;
                o9d o9dVar = (o9d) this.c;
                ((f8f) this.d).h = false;
                f8f f8fVar = (f8f) this.d;
                f8fVar.f = Boolean.FALSE;
                o9dVar.a = new r8f(f8fVar);
                try {
                    yef.l();
                    xxe xxeVar = new xxe(o9dVar);
                    pod podVar = new pod((byte) 0);
                    yefVar.d(podVar);
                    HashMap hashMap = new HashMap(podVar.b);
                    HashMap hashMap2 = new HashMap(podVar.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        hodVar = new hod(byteArrayOutputStream, hashMap, hashMap2);
                        fz7Var = (fz7) hashMap.get(xxe.class);
                    } catch (IOException unused) {
                    }
                    if (fz7Var != null) {
                        fz7Var.a(xxeVar, hodVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(xxe.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                zl5 zl5Var = zl5.r;
                eq eqVar = (eq) this.c;
                ((f8f) this.d).h = false;
                f8f f8fVar2 = (f8f) this.d;
                f8fVar2.f = Boolean.FALSE;
                eqVar.a = new tgf(f8fVar2);
                try {
                    elf.p0();
                    f9f f9fVar = new f9f(eqVar);
                    pod podVar2 = new pod((byte) 2);
                    zl5Var.d(podVar2);
                    HashMap hashMap3 = new HashMap(podVar2.b);
                    HashMap hashMap4 = new HashMap(podVar2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        l0eVar = new l0e(byteArrayOutputStream2, hashMap3, hashMap4);
                        fz7Var2 = (fz7) hashMap3.get(f9f.class);
                    } catch (IOException unused2) {
                    }
                    if (fz7Var2 != null) {
                        fz7Var2.a(f9fVar, l0eVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(f9f.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                suf sufVar = suf.E;
                gh4 gh4Var = (gh4) this.c;
                ((f8f) this.d).h = false;
                f8f f8fVar3 = (f8f) this.d;
                f8fVar3.f = Boolean.FALSE;
                gh4Var.a = new rsf(f8fVar3);
                try {
                    suf.S();
                    hlf hlfVar = new hlf(gh4Var);
                    pod podVar3 = new pod((byte) 1);
                    sufVar.z(podVar3);
                    HashMap hashMap5 = new HashMap(podVar3.b);
                    HashMap hashMap6 = new HashMap(podVar3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        hydVar = new hyd(byteArrayOutputStream3, hashMap5, hashMap6);
                        fz7Var3 = (fz7) hashMap5.get(hlf.class);
                    } catch (IOException unused3) {
                    }
                    if (fz7Var3 != null) {
                        fz7Var3.a(hlfVar, hydVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(hlf.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public oy(pe4 pe4Var, qe6 qe6Var) {
        this.a = (byte) 12;
        this.d = pe4Var;
        this.b = true;
        this.c = qe6Var;
    }

    public oy(nwa nwaVar, Object obj, byte b) {
        this.a = b;
        this.d = nwaVar;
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
        elf.p0();
        this.b = i;
    }

    public oy(gh4 gh4Var, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = gh4Var;
        suf.S();
        this.b = i;
    }

    public oy(o9d o9dVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = o9dVar;
        yef.l();
        this.b = i;
    }

    public oy() {
        this.a = (byte) 5;
    }

    public oy(s2a s2aVar) {
        this.a = (byte) 8;
        this.c = s2aVar;
        this.d = new op();
    }

    public oy(View view, float f) {
        this.a = (byte) 3;
        rn4 rn4Var = new rn4(view, (byte) 0);
        this.c = rn4Var;
        rn4Var.w(f);
        f73 f73Var = f73.h;
        rn4Var.m(0.3f, 420L, 6.0f, f73Var);
        rn4Var.B = 0.2f;
        rn4Var.K = true;
        rn4Var.N = bm.M(4000.0f);
        rn4Var.L = true;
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
        this.d = new yy6();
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

    public oy(vxc vxcVar) {
        this.a = (byte) 10;
        this.d = vxcVar;
        this.c = new int[2];
    }
}
