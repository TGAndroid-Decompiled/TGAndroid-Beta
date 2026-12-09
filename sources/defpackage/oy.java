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
public final class oy implements es6, vh9 {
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
            mf4.g(e, true);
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
                mf4.g(e2, true);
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
        rd6 rd6Var;
        boolean z;
        n1e n1eVar = (n1e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            rd6Var = ((td6) this.c).b;
            z = this.b;
            ((td6) this.c).b = null;
        }
        if (rd6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            zrf.W3(n1eVar, rd6Var, z, taskCompletionSource);
        }
    }

    @Override
    public final py b(dq dqVar) {
        MediaCodec mediaCodec;
        hs6 ryVar;
        int i;
        py pyVar;
        String str = ((js6) dqVar.a).a;
        py pyVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    ryVar = new dk9(mediaCodec, (byte) 13);
                    i = 4;
                } else {
                    ryVar = new ry(mediaCodec, (HandlerThread) ((ny) this.d).get());
                    i = 0;
                }
                pyVar = new py(mediaCodec, (HandlerThread) ((ny) this.c).get(), ryVar, (co6) dqVar.f);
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
            if (surface == null && ((js6) dqVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            pyVar.p((MediaFormat) dqVar.b, surface, (MediaCrypto) dqVar.e, i);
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
        cn4 cn4Var = (cn4) this.c;
        float f5 = ((gn) this.d).c;
        if (f5 > 0.0f && f2 > f) {
            TextPaint textPaint = cn4Var.a;
            TextPaint textPaint2 = cn4Var.a;
            if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
                cn4Var.w(f4);
            }
            cn4Var.u(i);
            float c = cn4Var.c();
            if (c > 0.0f) {
                float min = Math.min(1.0f, (f2 - f) / c);
                int ceil = (int) Math.ceil(f4);
                if (kh6.a0) {
                    f = f2 - (c * min);
                }
                canvas.save();
                canvas.translate(f, f3);
                canvas.scale(min, min);
                cn4Var.setBounds(0, -ceil, bm.M(4000.0f), ceil);
                cn4Var.C = (int) (i2 * f5);
                Shader shader2 = textPaint2.getShader();
                if (shader != null) {
                    textPaint2.setShader(shader);
                }
                cn4Var.draw(canvas);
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
        s1a s1aVar = (s1a) this.c;
        d96 m = s1aVar.m();
        if (m.b == s86.b) {
            m.a(new de9(s1aVar, (byte) 0));
            final np npVar = (np) this.d;
            if (!npVar.c) {
                m.a(new y86() {
                    @Override
                    public final void b(b96 b96Var, r86 r86Var) {
                        r86 r86Var2 = r86.ON_START;
                        np npVar2 = np.this;
                        if (r86Var == r86Var2) {
                            npVar2.e = true;
                        } else if (r86Var == r86.ON_STOP) {
                            npVar2.e = false;
                        }
                    }
                });
                npVar.c = true;
                this.b = true;
                return;
            }
            bqb.d("SavedStateRegistry was already attached.");
            return;
        }
        bqb.d("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        d96 m = ((s1a) this.c).m();
        if (m.b.compareTo(s86.d) < 0) {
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
                bqb.d("SavedStateRegistry was already restored.");
                return;
            }
            bqb.d("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        s86 s86Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + s86Var).toString());
    }

    public final void h(Bundle bundle) {
        np npVar = (np) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) npVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        l0a l0aVar = (l0a) npVar.f;
        j0a j0aVar = new j0a(l0aVar);
        l0aVar.c.put(j0aVar, Boolean.FALSE);
        while (j0aVar.hasNext()) {
            Map.Entry entry = (Map.Entry) j0aVar.next();
            bundle2.putBundle((String) entry.getKey(), ((r1a) entry.getValue()).c());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void i(CharSequence charSequence, boolean z) {
        boolean z2;
        cn4 cn4Var = (cn4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        if (!isEmpty) {
            if (z && this.b && !kh6.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            cn4Var.t(charSequence, z2, true);
        }
        if (this.b != z3) {
            this.b = z3;
            if (!z) {
                ((gn) this.d).f(z3, true);
            }
        }
        cn4Var.invalidateSelf();
    }

    public final synchronized td6 j() {
        return (td6) this.c;
    }

    public final byte[] k() {
        mmd mmdVar;
        sy7 sy7Var;
        qyd qydVar;
        sy7 sy7Var2;
        mwd mwdVar;
        sy7 sy7Var3;
        switch (this.a) {
            case 13:
                edf edfVar = edf.h;
                t7d t7dVar = (t7d) this.c;
                ((l6f) this.d).h = false;
                l6f l6fVar = (l6f) this.d;
                l6fVar.f = Boolean.FALSE;
                t7dVar.a = new x6f(l6fVar);
                try {
                    edf.o();
                    cwe cweVar = new cwe(t7dVar);
                    umd umdVar = new umd((byte) 0);
                    edfVar.c(umdVar);
                    HashMap hashMap = new HashMap(umdVar.b);
                    HashMap hashMap2 = new HashMap(umdVar.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        mmdVar = new mmd(byteArrayOutputStream, hashMap, hashMap2);
                        sy7Var = (sy7) hashMap.get(cwe.class);
                    } catch (IOException unused) {
                    }
                    if (sy7Var != null) {
                        sy7Var.a(cweVar, mmdVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(cwe.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                dl5 dl5Var = dl5.r;
                dq dqVar = (dq) this.c;
                ((l6f) this.d).h = false;
                l6f l6fVar2 = (l6f) this.d;
                l6fVar2.f = Boolean.FALSE;
                dqVar.a = new zef(l6fVar2);
                try {
                    kjf.A0();
                    l7f l7fVar = new l7f(dqVar);
                    umd umdVar2 = new umd((byte) 2);
                    dl5Var.d(umdVar2);
                    HashMap hashMap3 = new HashMap(umdVar2.b);
                    HashMap hashMap4 = new HashMap(umdVar2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        qydVar = new qyd(byteArrayOutputStream2, hashMap3, hashMap4);
                        sy7Var2 = (sy7) hashMap3.get(l7f.class);
                    } catch (IOException unused2) {
                    }
                    if (sy7Var2 != null) {
                        sy7Var2.a(l7fVar, qydVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(l7f.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                xsf xsfVar = xsf.E;
                rg4 rg4Var = (rg4) this.c;
                ((l6f) this.d).h = false;
                l6f l6fVar3 = (l6f) this.d;
                l6fVar3.f = Boolean.FALSE;
                rg4Var.a = new wqf(l6fVar3);
                try {
                    xsf.V();
                    njf njfVar = new njf(rg4Var);
                    umd umdVar3 = new umd((byte) 1);
                    xsfVar.y(umdVar3);
                    HashMap hashMap5 = new HashMap(umdVar3.b);
                    HashMap hashMap6 = new HashMap(umdVar3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        mwdVar = new mwd(byteArrayOutputStream3, hashMap5, hashMap6);
                        sy7Var3 = (sy7) hashMap5.get(njf.class);
                    } catch (IOException unused3) {
                    }
                    if (sy7Var3 != null) {
                        sy7Var3.a(njfVar, mwdVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(njf.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public oy(ae4 ae4Var, td6 td6Var) {
        this.a = (byte) 12;
        this.d = ae4Var;
        this.b = true;
        this.c = td6Var;
    }

    public oy(iva ivaVar, Object obj, byte b) {
        this.a = b;
        this.d = ivaVar;
        this.c = obj;
    }

    public oy(String str, String str2, boolean z) {
        this.a = (byte) 15;
        this.d = str;
        this.c = str2;
        this.b = z;
    }

    public oy(dq dqVar, int i) {
        this.a = (byte) 14;
        this.d = new Object();
        this.c = dqVar;
        kjf.A0();
        this.b = i;
    }

    public oy(rg4 rg4Var, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = rg4Var;
        xsf.V();
        this.b = i;
    }

    public oy(t7d t7dVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = t7dVar;
        edf.o();
        this.b = i;
    }

    public oy() {
        this.a = (byte) 5;
    }

    public oy(s1a s1aVar) {
        this.a = (byte) 8;
        this.c = s1aVar;
        this.d = new np();
    }

    public oy(View view, float f) {
        this.a = (byte) 3;
        cn4 cn4Var = new cn4(view, (byte) 0);
        this.c = cn4Var;
        cn4Var.w(f);
        t63 t63Var = t63.h;
        cn4Var.m(0.3f, 420L, 6.0f, t63Var);
        cn4Var.B = 0.2f;
        cn4Var.K = true;
        cn4Var.N = bm.M(4000.0f);
        cn4Var.L = true;
        gn gnVar = new gn(view, 0L, 220L, t63Var);
        this.d = gnVar;
        gnVar.e(true, 0.0f);
    }

    public oy(ns2 ns2Var, gs2 gs2Var) {
        this.a = (byte) 4;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public oy(ai0 ai0Var) {
        this.a = (byte) 2;
        ai0Var.getClass();
        this.c = ai0Var;
        this.d = new my6();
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

    public oy(mw1 mw1Var, nn0 nn0Var) {
        this.a = (byte) 1;
        this.c = mw1Var;
        this.d = nn0Var;
    }

    public oy(dwc dwcVar) {
        this.a = (byte) 10;
        this.d = dwcVar;
        this.c = new int[2];
    }
}
