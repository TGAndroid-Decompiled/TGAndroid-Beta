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
public final class dy implements gq6, bf9 {
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;

    public dy(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            ue4.g(e, true);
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
                ue4.g(e2, true);
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        vb6 vb6Var;
        boolean z;
        azd azdVar = (azd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            vb6Var = ((xb6) this.c).b;
            z = this.b;
            ((xb6) this.c).b = null;
        }
        if (vb6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            lpf.U3(azdVar, vb6Var, z, taskCompletionSource);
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
    public final ey a(qp qpVar) {
        MediaCodec mediaCodec;
        jq6 gyVar;
        int i;
        ey eyVar;
        String str = ((lq6) qpVar.a).a;
        ey eyVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    gyVar = new xc9(mediaCodec, (byte) 14);
                    i = 4;
                } else {
                    gyVar = new gy(mediaCodec, (HandlerThread) ((cy) this.d).get());
                    i = 0;
                }
                eyVar = new ey(mediaCodec, (HandlerThread) ((cy) this.c).get(), gyVar, (fm6) qpVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) qpVar.d;
            if (surface == null && ((lq6) qpVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            eyVar.p((MediaFormat) qpVar.b, surface, (MediaCrypto) qpVar.e, i);
            return eyVar;
        } catch (Exception e3) {
            e = e3;
            eyVar2 = eyVar;
            if (eyVar2 == null) {
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
            } else {
                eyVar2.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        mm4 mm4Var = (mm4) this.c;
        float f5 = ((tm) this.d).c;
        if (f5 > 0.0f && f2 > f) {
            TextPaint textPaint = mm4Var.a;
            TextPaint textPaint2 = mm4Var.a;
            if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
                mm4Var.w(f4);
            }
            mm4Var.u(i);
            float c = mm4Var.c();
            if (c > 0.0f) {
                float min = Math.min(1.0f, (f2 - f) / c);
                int ceil = (int) Math.ceil(f4);
                if (of6.a0) {
                    f = f2 - (c * min);
                }
                canvas.save();
                canvas.translate(f, f3);
                canvas.scale(min, min);
                mm4Var.setBounds(0, -ceil, ol.M(4000.0f), ceil);
                mm4Var.C = (int) (i2 * f5);
                Shader shader2 = textPaint2.getShader();
                if (shader != null) {
                    textPaint2.setShader(shader);
                }
                mm4Var.draw(canvas);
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
        ez9 ez9Var = (ez9) this.c;
        g76 m = ez9Var.m();
        if (m.b == v66.b) {
            m.a(new hb9(ez9Var, (byte) 0));
            final ap apVar = (ap) this.d;
            if (!apVar.c) {
                m.a(new b76() {
                    @Override
                    public final void b(e76 e76Var, u66 u66Var) {
                        u66 u66Var2 = u66.ON_START;
                        ap apVar2 = ap.this;
                        if (u66Var == u66Var2) {
                            apVar2.e = true;
                        } else if (u66Var == u66.ON_STOP) {
                            apVar2.e = false;
                        }
                    }
                });
                apVar.c = true;
                this.b = true;
                return;
            }
            jnb.g("SavedStateRegistry was already attached.");
            return;
        }
        jnb.g("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        g76 m = ((ez9) this.c).m();
        if (m.b.compareTo(v66.d) < 0) {
            ap apVar = (ap) this.d;
            if (apVar.c) {
                if (!apVar.d) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    apVar.a = bundle2;
                    apVar.d = true;
                    return;
                }
                jnb.g("SavedStateRegistry was already restored.");
                return;
            }
            jnb.g("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        v66 v66Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + v66Var).toString());
    }

    public final void h(Bundle bundle) {
        ap apVar = (ap) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) apVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        xx9 xx9Var = (xx9) apVar.f;
        vx9 vx9Var = new vx9(xx9Var);
        xx9Var.c.put(vx9Var, Boolean.FALSE);
        while (vx9Var.hasNext()) {
            Map.Entry entry = (Map.Entry) vx9Var.next();
            bundle2.putBundle((String) entry.getKey(), ((dz9) entry.getValue()).c());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void i(CharSequence charSequence, boolean z) {
        boolean z2;
        mm4 mm4Var = (mm4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        if (!isEmpty) {
            if (z && this.b && !of6.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            mm4Var.t(charSequence, z2, true);
        }
        if (this.b != z3) {
            this.b = z3;
            if (!z) {
                ((tm) this.d).f(z3, true);
            }
        }
        mm4Var.invalidateSelf();
    }

    public final synchronized xb6 j() {
        return (xb6) this.c;
    }

    public final byte[] k() {
        yjd yjdVar;
        wv7 wv7Var;
        cwd cwdVar;
        wv7 wv7Var2;
        ytd ytdVar;
        wv7 wv7Var3;
        switch (this.a) {
            case 13:
                qaf qafVar = qaf.h;
                gea geaVar = (gea) this.c;
                ((w3f) this.d).h = false;
                w3f w3fVar = (w3f) this.d;
                w3fVar.f = Boolean.FALSE;
                geaVar.a = new i4f(w3fVar);
                try {
                    qaf.n();
                    ote oteVar = new ote(geaVar);
                    gkd gkdVar = new gkd((byte) 0);
                    qafVar.a(gkdVar);
                    HashMap hashMap = new HashMap(gkdVar.b);
                    HashMap hashMap2 = new HashMap(gkdVar.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        yjdVar = new yjd(byteArrayOutputStream, hashMap, hashMap2);
                        wv7Var = (wv7) hashMap.get(ote.class);
                    } catch (IOException unused) {
                    }
                    if (wv7Var != null) {
                        wv7Var.a(oteVar, yjdVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(ote.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                jj5 jj5Var = jj5.r;
                qp qpVar = (qp) this.c;
                ((w3f) this.d).h = false;
                w3f w3fVar2 = (w3f) this.d;
                w3fVar2.f = Boolean.FALSE;
                qpVar.a = new lcf(w3fVar2);
                try {
                    wgf.D0();
                    w4f w4fVar = new w4f(qpVar);
                    gkd gkdVar2 = new gkd((byte) 2);
                    jj5Var.i(gkdVar2);
                    HashMap hashMap3 = new HashMap(gkdVar2.b);
                    HashMap hashMap4 = new HashMap(gkdVar2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        cwdVar = new cwd(byteArrayOutputStream2, hashMap3, hashMap4);
                        wv7Var2 = (wv7) hashMap3.get(w4f.class);
                    } catch (IOException unused2) {
                    }
                    if (wv7Var2 != null) {
                        wv7Var2.a(w4fVar, cwdVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(w4f.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                jqf jqfVar = jqf.E;
                yf4 yf4Var = (yf4) this.c;
                ((w3f) this.d).h = false;
                w3f w3fVar3 = (w3f) this.d;
                w3fVar3.f = Boolean.FALSE;
                yf4Var.a = new iof(w3fVar3);
                try {
                    jqf.T();
                    zgf zgfVar = new zgf(yf4Var);
                    gkd gkdVar3 = new gkd((byte) 1);
                    jqfVar.A(gkdVar3);
                    HashMap hashMap5 = new HashMap(gkdVar3.b);
                    HashMap hashMap6 = new HashMap(gkdVar3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        ytdVar = new ytd(byteArrayOutputStream3, hashMap5, hashMap6);
                        wv7Var3 = (wv7) hashMap5.get(zgf.class);
                    } catch (IOException unused3) {
                    }
                    if (wv7Var3 != null) {
                        wv7Var3.a(zgfVar, ytdVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(zgf.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public dy(id4 id4Var, xb6 xb6Var) {
        this.a = (byte) 12;
        this.d = id4Var;
        this.b = true;
        this.c = xb6Var;
    }

    public dy(psa psaVar, Object obj, byte b) {
        this.a = b;
        this.d = psaVar;
        this.c = obj;
    }

    public dy(String str, String str2, boolean z) {
        this.a = (byte) 15;
        this.d = str;
        this.c = str2;
        this.b = z;
    }

    public dy(qp qpVar, int i) {
        this.a = (byte) 14;
        this.d = new Object();
        this.c = qpVar;
        wgf.D0();
        this.b = i;
    }

    public dy(yf4 yf4Var, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = yf4Var;
        jqf.T();
        this.b = i;
    }

    public dy(gea geaVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = geaVar;
        qaf.n();
        this.b = i;
    }

    public dy() {
        this.a = (byte) 5;
    }

    public dy(ez9 ez9Var) {
        this.a = (byte) 8;
        this.c = ez9Var;
        this.d = new ap();
    }

    public dy(View view, float f) {
        this.a = (byte) 3;
        mm4 mm4Var = new mm4(view, (byte) 0);
        this.c = mm4Var;
        mm4Var.w(f);
        j63 j63Var = j63.h;
        mm4Var.m(0.3f, 420L, 6.0f, j63Var);
        mm4Var.B = 0.2f;
        mm4Var.K = true;
        mm4Var.N = ol.M(4000.0f);
        mm4Var.L = true;
        tm tmVar = new tm(view, 0L, 220L, j63Var);
        this.d = tmVar;
        tmVar.e(true, 0.0f);
    }

    public dy(ds2 ds2Var, wr2 wr2Var) {
        this.a = (byte) 4;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public dy(ph0 ph0Var) {
        this.a = (byte) 2;
        ph0Var.getClass();
        this.c = ph0Var;
        this.d = new pw6();
    }

    public dy(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public dy(cy cyVar, cy cyVar2) {
        this.a = (byte) 0;
        this.c = cyVar;
        this.d = cyVar2;
        this.b = true;
    }

    public dy(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public dy(dw1 dw1Var, cn0 cn0Var) {
        this.a = (byte) 1;
        this.c = dw1Var;
        this.d = cn0Var;
    }

    public dy(ntc ntcVar) {
        this.a = (byte) 10;
        this.d = ntcVar;
        this.c = new int[2];
    }
}
