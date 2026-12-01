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
public final class px implements op6, le9 {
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
            ae4.g(e, true);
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
                ae4.g(e2, true);
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        cb6 cb6Var;
        boolean z;
        ayd aydVar = (ayd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            cb6Var = ((eb6) this.c).b;
            z = this.b;
            ((eb6) this.c).b = null;
        }
        if (cb6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            lof.U3(aydVar, cb6Var, z, taskCompletionSource);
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
        rp6 sxVar;
        int i;
        qx qxVar;
        String str = ((tp6) dpVar.a).a;
        qx qxVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    sxVar = new wm8(mediaCodec, (byte) 20);
                    i = 4;
                } else {
                    sxVar = new sx(mediaCodec, (HandlerThread) ((ox) this.d).get());
                    i = 0;
                }
                qxVar = new qx(mediaCodec, (HandlerThread) ((ox) this.c).get(), sxVar, (ml6) dpVar.f);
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
            if (surface == null && ((tp6) dpVar.a).h && Build.VERSION.SDK_INT >= 35) {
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
        tl4 tl4Var = (tl4) this.c;
        float f5 = ((lm) this.d).c;
        if (f5 > 0.0f && f2 > f) {
            TextPaint textPaint = tl4Var.a;
            TextPaint textPaint2 = tl4Var.a;
            if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
                tl4Var.w(f4);
            }
            tl4Var.u(i);
            float c = tl4Var.c();
            if (c > 0.0f) {
                float min = Math.min(1.0f, (f2 - f) / c);
                int ceil = (int) Math.ceil(f4);
                if (ve6.a0) {
                    f = f2 - (c * min);
                }
                canvas.save();
                canvas.translate(f, f3);
                canvas.scale(min, min);
                tl4Var.setBounds(0, -ceil, gl.M(4000.0f), ceil);
                tl4Var.C = (int) (i2 * f5);
                Shader shader2 = textPaint2.getShader();
                if (shader != null) {
                    textPaint2.setShader(shader);
                }
                tl4Var.draw(canvas);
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
        oy9 oy9Var = (oy9) this.c;
        n66 m = oy9Var.m();
        if (m.b == c66.b) {
            m.a(new pa9(oy9Var, (byte) 0));
            final no noVar = (no) this.d;
            if (!noVar.c) {
                m.a(new i66() {
                    @Override
                    public final void b(l66 l66Var, b66 b66Var) {
                        b66 b66Var2 = b66.ON_START;
                        no noVar2 = no.this;
                        if (b66Var == b66Var2) {
                            noVar2.e = true;
                        } else if (b66Var == b66.ON_STOP) {
                            noVar2.e = false;
                        }
                    }
                });
                noVar.c = true;
                this.b = true;
                return;
            }
            qmb.g("SavedStateRegistry was already attached.");
            return;
        }
        qmb.g("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        n66 m = ((oy9) this.c).m();
        if (m.b.compareTo(c66.d) < 0) {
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
                qmb.g("SavedStateRegistry was already restored.");
                return;
            }
            qmb.g("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        c66 c66Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + c66Var).toString());
    }

    public final void h(Bundle bundle) {
        no noVar = (no) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) noVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        hx9 hx9Var = (hx9) noVar.f;
        fx9 fx9Var = new fx9(hx9Var);
        hx9Var.c.put(fx9Var, Boolean.FALSE);
        while (fx9Var.hasNext()) {
            Map.Entry entry = (Map.Entry) fx9Var.next();
            bundle2.putBundle((String) entry.getKey(), ((ny9) entry.getValue()).c());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void i(CharSequence charSequence, boolean z) {
        boolean z2;
        tl4 tl4Var = (tl4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        if (!isEmpty) {
            if (z && this.b && !ve6.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            tl4Var.t(charSequence, z2, true);
        }
        if (this.b != z3) {
            this.b = z3;
            if (!z) {
                ((lm) this.d).f(z3, true);
            }
        }
        tl4Var.invalidateSelf();
    }

    public final synchronized eb6 j() {
        return (eb6) this.c;
    }

    public final byte[] k() {
        zid zidVar;
        gv7 gv7Var;
        dvd dvdVar;
        gv7 gv7Var2;
        zsd zsdVar;
        gv7 gv7Var3;
        switch (this.a) {
            case 13:
                q9f q9fVar = q9f.h;
                rda rdaVar = (rda) this.c;
                ((y2f) this.d).h = false;
                y2f y2fVar = (y2f) this.d;
                y2fVar.f = Boolean.FALSE;
                rdaVar.a = new k3f(y2fVar);
                try {
                    q9f.p();
                    pse pseVar = new pse(rdaVar);
                    j19 j19Var = new j19((byte) 1);
                    q9fVar.e(j19Var);
                    HashMap hashMap = new HashMap(j19Var.b);
                    HashMap hashMap2 = new HashMap(j19Var.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        zidVar = new zid(byteArrayOutputStream, hashMap, hashMap2);
                        gv7Var = (gv7) hashMap.get(pse.class);
                    } catch (IOException unused) {
                    }
                    if (gv7Var != null) {
                        gv7Var.a(pseVar, zidVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(pse.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                qi5 qi5Var = qi5.r;
                dp dpVar = (dp) this.c;
                ((y2f) this.d).h = false;
                y2f y2fVar2 = (y2f) this.d;
                y2fVar2.f = Boolean.FALSE;
                dpVar.a = new lbf(y2fVar2);
                try {
                    wff.B0();
                    y3f y3fVar = new y3f(dpVar);
                    j19 j19Var2 = new j19((byte) 3);
                    qi5Var.f(j19Var2);
                    HashMap hashMap3 = new HashMap(j19Var2.b);
                    HashMap hashMap4 = new HashMap(j19Var2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        dvdVar = new dvd(byteArrayOutputStream2, hashMap3, hashMap4);
                        gv7Var2 = (gv7) hashMap3.get(y3f.class);
                    } catch (IOException unused2) {
                    }
                    if (gv7Var2 != null) {
                        gv7Var2.a(y3fVar, dvdVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(y3f.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                jpf jpfVar = jpf.E;
                ef4 ef4Var = (ef4) this.c;
                ((y2f) this.d).h = false;
                y2f y2fVar3 = (y2f) this.d;
                y2fVar3.f = Boolean.FALSE;
                ef4Var.a = new inf(y2fVar3);
                try {
                    jpf.T();
                    zff zffVar = new zff(ef4Var);
                    j19 j19Var3 = new j19((byte) 2);
                    jpfVar.A(j19Var3);
                    HashMap hashMap5 = new HashMap(j19Var3.b);
                    HashMap hashMap6 = new HashMap(j19Var3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        zsdVar = new zsd(byteArrayOutputStream3, hashMap5, hashMap6);
                        gv7Var3 = (gv7) hashMap5.get(zff.class);
                    } catch (IOException unused3) {
                    }
                    if (gv7Var3 != null) {
                        gv7Var3.a(zffVar, zsdVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(zff.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public px(oc4 oc4Var, eb6 eb6Var) {
        this.a = (byte) 12;
        this.d = oc4Var;
        this.b = true;
        this.c = eb6Var;
    }

    public px(wra wraVar, Object obj, byte b) {
        this.a = b;
        this.d = wraVar;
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
        wff.B0();
        this.b = i;
    }

    public px(ef4 ef4Var, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = ef4Var;
        jpf.T();
        this.b = i;
    }

    public px(rda rdaVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = rdaVar;
        q9f.p();
        this.b = i;
    }

    public px() {
        this.a = (byte) 5;
    }

    public px(View view) {
        this.a = (byte) 3;
        tl4 tl4Var = new tl4(view);
        this.c = tl4Var;
        tl4Var.K = false;
        tl4Var.N = gl.M(4000.0f);
        tl4Var.L = true;
        lm lmVar = new lm(view, 0L, 220L, q53.h);
        this.d = lmVar;
        lmVar.e(true, 0.0f);
    }

    public px(oy9 oy9Var) {
        this.a = (byte) 8;
        this.c = oy9Var;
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
        this.d = new xv6();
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

    public px(rsc rscVar) {
        this.a = (byte) 10;
        this.d = rscVar;
        this.c = new int[2];
    }
}
