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
public final class jy implements zq6, rg9 {
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;

    public jy(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            if4.g(e, true);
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
                if4.g(e2, true);
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        mc6 mc6Var;
        boolean z;
        u0e u0eVar = (u0e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            mc6Var = ((oc6) this.c).b;
            z = this.b;
            ((oc6) this.c).b = null;
        }
        if (mc6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            grf.W3(u0eVar, mc6Var, z, taskCompletionSource);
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
    public final ky a(wp wpVar) {
        MediaCodec mediaCodec;
        cr6 myVar;
        int i;
        ky kyVar;
        String str = ((er6) wpVar.a).a;
        ky kyVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    myVar = new sg9(mediaCodec, (byte) 14);
                    i = 4;
                } else {
                    myVar = new my(mediaCodec, (HandlerThread) ((iy) this.d).get());
                    i = 0;
                }
                kyVar = new ky(mediaCodec, (HandlerThread) ((iy) this.c).get(), myVar, (wm6) wpVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) wpVar.d;
            if (surface == null && ((er6) wpVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            kyVar.p((MediaFormat) wpVar.b, surface, (MediaCrypto) wpVar.e, i);
            return kyVar;
        } catch (Exception e3) {
            e = e3;
            kyVar2 = kyVar;
            if (kyVar2 == null) {
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
            } else {
                kyVar2.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        ym4 ym4Var = (ym4) this.c;
        float f5 = ((zm) this.d).c;
        if (f5 > 0.0f && f2 > f) {
            TextPaint textPaint = ym4Var.a;
            TextPaint textPaint2 = ym4Var.a;
            if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
                ym4Var.w(f4);
            }
            ym4Var.u(i);
            float c = ym4Var.c();
            if (c > 0.0f) {
                float min = Math.min(1.0f, (f2 - f) / c);
                int ceil = (int) Math.ceil(f4);
                if (fg6.a0) {
                    f = f2 - (c * min);
                }
                canvas.save();
                canvas.translate(f, f3);
                canvas.scale(min, min);
                ym4Var.setBounds(0, -ceil, ul.M(4000.0f), ceil);
                ym4Var.C = (int) (i2 * f5);
                Shader shader2 = textPaint2.getShader();
                if (shader != null) {
                    textPaint2.setShader(shader);
                }
                ym4Var.draw(canvas);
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
        x0a x0aVar = (x0a) this.c;
        w76 m = x0aVar.m();
        if (m.b == l76.b) {
            m.a(new yc9(x0aVar, (byte) 0));
            final gp gpVar = (gp) this.d;
            if (!gpVar.c) {
                m.a(new r76() {
                    @Override
                    public final void b(u76 u76Var, k76 k76Var) {
                        k76 k76Var2 = k76.ON_START;
                        gp gpVar2 = gp.this;
                        if (k76Var == k76Var2) {
                            gpVar2.e = true;
                        } else if (k76Var == k76.ON_STOP) {
                            gpVar2.e = false;
                        }
                    }
                });
                gpVar.c = true;
                this.b = true;
                return;
            }
            fpb.c("SavedStateRegistry was already attached.");
            return;
        }
        fpb.c("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        w76 m = ((x0a) this.c).m();
        if (m.b.compareTo(l76.d) < 0) {
            gp gpVar = (gp) this.d;
            if (gpVar.c) {
                if (!gpVar.d) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    gpVar.a = bundle2;
                    gpVar.d = true;
                    return;
                }
                fpb.c("SavedStateRegistry was already restored.");
                return;
            }
            fpb.c("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        l76 l76Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + l76Var).toString());
    }

    public final void h(Bundle bundle) {
        gp gpVar = (gp) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) gpVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        qz9 qz9Var = (qz9) gpVar.f;
        oz9 oz9Var = new oz9(qz9Var);
        qz9Var.c.put(oz9Var, Boolean.FALSE);
        while (oz9Var.hasNext()) {
            Map.Entry entry = (Map.Entry) oz9Var.next();
            bundle2.putBundle((String) entry.getKey(), ((w0a) entry.getValue()).c());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void i(CharSequence charSequence, boolean z) {
        boolean z2;
        ym4 ym4Var = (ym4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        if (!isEmpty) {
            if (z && this.b && !fg6.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ym4Var.t(charSequence, z2, true);
        }
        if (this.b != z3) {
            this.b = z3;
            if (!z) {
                ((zm) this.d).f(z3, true);
            }
        }
        ym4Var.invalidateSelf();
    }

    public final synchronized oc6 j() {
        return (oc6) this.c;
    }

    public final byte[] k() {
        tld tldVar;
        nx7 nx7Var;
        xxd xxdVar;
        nx7 nx7Var2;
        tvd tvdVar;
        nx7 nx7Var3;
        switch (this.a) {
            case 13:
                lcf lcfVar = lcf.h;
                zfa zfaVar = (zfa) this.c;
                ((r5f) this.d).h = false;
                r5f r5fVar = (r5f) this.d;
                r5fVar.f = Boolean.FALSE;
                zfaVar.a = new d6f(r5fVar);
                try {
                    lcf.o();
                    jve jveVar = new jve(zfaVar);
                    bmd bmdVar = new bmd((byte) 0);
                    lcfVar.a(bmdVar);
                    HashMap hashMap = new HashMap(bmdVar.b);
                    HashMap hashMap2 = new HashMap(bmdVar.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        tldVar = new tld(byteArrayOutputStream, hashMap, hashMap2);
                        nx7Var = (nx7) hashMap.get(jve.class);
                    } catch (IOException unused) {
                    }
                    if (nx7Var != null) {
                        nx7Var.a(jveVar, tldVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(jve.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                zj5 zj5Var = zj5.r;
                wp wpVar = (wp) this.c;
                ((r5f) this.d).h = false;
                r5f r5fVar2 = (r5f) this.d;
                r5fVar2.f = Boolean.FALSE;
                wpVar.a = new gef(r5fVar2);
                try {
                    rif.C0();
                    r6f r6fVar = new r6f(wpVar);
                    bmd bmdVar2 = new bmd((byte) 2);
                    zj5Var.d(bmdVar2);
                    HashMap hashMap3 = new HashMap(bmdVar2.b);
                    HashMap hashMap4 = new HashMap(bmdVar2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        xxdVar = new xxd(byteArrayOutputStream2, hashMap3, hashMap4);
                        nx7Var2 = (nx7) hashMap3.get(r6f.class);
                    } catch (IOException unused2) {
                    }
                    if (nx7Var2 != null) {
                        nx7Var2.a(r6fVar, xxdVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(r6f.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                esf esfVar = esf.E;
                ng4 ng4Var = (ng4) this.c;
                ((r5f) this.d).h = false;
                r5f r5fVar3 = (r5f) this.d;
                r5fVar3.f = Boolean.FALSE;
                ng4Var.a = new dqf(r5fVar3);
                try {
                    esf.T();
                    uif uifVar = new uif(ng4Var);
                    bmd bmdVar3 = new bmd((byte) 1);
                    esfVar.A(bmdVar3);
                    HashMap hashMap5 = new HashMap(bmdVar3.b);
                    HashMap hashMap6 = new HashMap(bmdVar3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        tvdVar = new tvd(byteArrayOutputStream3, hashMap5, hashMap6);
                        nx7Var3 = (nx7) hashMap5.get(uif.class);
                    } catch (IOException unused3) {
                    }
                    if (nx7Var3 != null) {
                        nx7Var3.a(uifVar, tvdVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(uif.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public jy(wd4 wd4Var, oc6 oc6Var) {
        this.a = (byte) 12;
        this.d = wd4Var;
        this.b = true;
        this.c = oc6Var;
    }

    public jy(lua luaVar, Object obj, byte b) {
        this.a = b;
        this.d = luaVar;
        this.c = obj;
    }

    public jy(String str, String str2, boolean z) {
        this.a = (byte) 15;
        this.d = str;
        this.c = str2;
        this.b = z;
    }

    public jy(wp wpVar, int i) {
        this.a = (byte) 14;
        this.d = new Object();
        this.c = wpVar;
        rif.C0();
        this.b = i;
    }

    public jy(ng4 ng4Var, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = ng4Var;
        esf.T();
        this.b = i;
    }

    public jy(zfa zfaVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = zfaVar;
        lcf.o();
        this.b = i;
    }

    public jy() {
        this.a = (byte) 5;
    }

    public jy(x0a x0aVar) {
        this.a = (byte) 8;
        this.c = x0aVar;
        this.d = new gp();
    }

    public jy(View view, float f) {
        this.a = (byte) 3;
        ym4 ym4Var = new ym4(view, (byte) 0);
        this.c = ym4Var;
        ym4Var.w(f);
        n63 n63Var = n63.h;
        ym4Var.m(0.3f, 420L, 6.0f, n63Var);
        ym4Var.B = 0.2f;
        ym4Var.K = true;
        ym4Var.N = ul.M(4000.0f);
        ym4Var.L = true;
        zm zmVar = new zm(view, 0L, 220L, n63Var);
        this.d = zmVar;
        zmVar.e(true, 0.0f);
    }

    public jy(is2 is2Var, bs2 bs2Var) {
        this.a = (byte) 4;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public jy(uh0 uh0Var) {
        this.a = (byte) 2;
        uh0Var.getClass();
        this.c = uh0Var;
        this.d = new hx6();
    }

    public jy(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public jy(iy iyVar, iy iyVar2) {
        this.a = (byte) 0;
        this.c = iyVar;
        this.d = iyVar2;
        this.b = true;
    }

    public jy(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public jy(iw1 iw1Var, in0 in0Var) {
        this.a = (byte) 1;
        this.c = iw1Var;
        this.d = in0Var;
    }

    public jy(kvc kvcVar) {
        this.a = (byte) 10;
        this.d = kvcVar;
        this.c = new int[2];
    }
}
