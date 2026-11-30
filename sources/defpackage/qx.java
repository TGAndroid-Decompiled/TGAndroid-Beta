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
public final class qx implements po6, hd9 {
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;

    public qx(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            ed4.g(e, true);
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
                ed4.g(e2, true);
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ea6 ea6Var;
        boolean z;
        xwd xwdVar = (xwd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            ea6Var = ((ga6) this.c).b;
            z = this.b;
            ((ga6) this.c).b = null;
        }
        if (ea6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            jnf.U3(xwdVar, ea6Var, z, taskCompletionSource);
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
    public final rx a(ep epVar) {
        MediaCodec mediaCodec;
        so6 txVar;
        int i;
        rx rxVar;
        String str = ((uo6) epVar.a).a;
        rx rxVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    txVar = new du8(mediaCodec, (byte) 18);
                    i = 4;
                } else {
                    txVar = new tx(mediaCodec, (HandlerThread) ((px) this.d).get());
                    i = 0;
                }
                rxVar = new rx(mediaCodec, (HandlerThread) ((px) this.c).get(), txVar, (ok6) epVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) epVar.d;
            if (surface == null && ((uo6) epVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            rxVar.p((MediaFormat) epVar.b, surface, (MediaCrypto) epVar.e, i);
            return rxVar;
        } catch (Exception e3) {
            e = e3;
            rxVar2 = rxVar;
            if (rxVar2 == null) {
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
            } else {
                rxVar2.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        vk4 vk4Var = (vk4) this.c;
        float f5 = ((mm) this.d).c;
        if (f5 > 0.0f && f2 > f) {
            TextPaint textPaint = vk4Var.a;
            TextPaint textPaint2 = vk4Var.a;
            if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
                vk4Var.w(f4);
            }
            vk4Var.u(i);
            float c = vk4Var.c();
            if (c > 0.0f) {
                float min = Math.min(1.0f, (f2 - f) / c);
                int ceil = (int) Math.ceil(f4);
                if (xd6.a0) {
                    f = f2 - (c * min);
                }
                canvas.save();
                canvas.translate(f, f3);
                canvas.scale(min, min);
                vk4Var.setBounds(0, -ceil, hl.M(4000.0f), ceil);
                vk4Var.C = (int) (i2 * f5);
                Shader shader2 = textPaint2.getShader();
                if (shader != null) {
                    textPaint2.setShader(shader);
                }
                vk4Var.draw(canvas);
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
        mx9 mx9Var = (mx9) this.c;
        p56 m = mx9Var.m();
        if (m.b == e56.b) {
            m.a(new n99(mx9Var, (byte) 0));
            final oo ooVar = (oo) this.d;
            if (!ooVar.c) {
                m.a(new k56() {
                    @Override
                    public final void b(n56 n56Var, d56 d56Var) {
                        d56 d56Var2 = d56.ON_START;
                        oo ooVar2 = oo.this;
                        if (d56Var == d56Var2) {
                            ooVar2.e = true;
                        } else if (d56Var == d56.ON_STOP) {
                            ooVar2.e = false;
                        }
                    }
                });
                ooVar.c = true;
                this.b = true;
                return;
            }
            llb.g("SavedStateRegistry was already attached.");
            return;
        }
        llb.g("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        p56 m = ((mx9) this.c).m();
        if (m.b.compareTo(e56.d) < 0) {
            oo ooVar = (oo) this.d;
            if (ooVar.c) {
                if (!ooVar.d) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    ooVar.a = bundle2;
                    ooVar.d = true;
                    return;
                }
                llb.g("SavedStateRegistry was already restored.");
                return;
            }
            llb.g("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        e56 e56Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + e56Var).toString());
    }

    public final void h(Bundle bundle) {
        oo ooVar = (oo) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) ooVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        fw9 fw9Var = (fw9) ooVar.f;
        dw9 dw9Var = new dw9(fw9Var);
        fw9Var.c.put(dw9Var, Boolean.FALSE);
        while (dw9Var.hasNext()) {
            Map.Entry entry = (Map.Entry) dw9Var.next();
            bundle2.putBundle((String) entry.getKey(), ((lx9) entry.getValue()).c());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void i(CharSequence charSequence, boolean z) {
        boolean z2;
        vk4 vk4Var = (vk4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        if (!isEmpty) {
            if (z && this.b && !xd6.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            vk4Var.t(charSequence, z2, true);
        }
        if (this.b != z3) {
            this.b = z3;
            if (!z) {
                ((mm) this.d).f(z3, true);
            }
        }
        vk4Var.invalidateSelf();
    }

    public final synchronized ga6 j() {
        return (ga6) this.c;
    }

    public final byte[] k() {
        whd whdVar;
        cu7 cu7Var;
        ztd ztdVar;
        cu7 cu7Var2;
        vrd vrdVar;
        cu7 cu7Var3;
        switch (this.a) {
            case 13:
                o8f o8fVar = o8f.h;
                nca ncaVar = (nca) this.c;
                ((w1f) this.d).h = false;
                w1f w1fVar = (w1f) this.d;
                w1fVar.f = Boolean.FALSE;
                ncaVar.a = new i2f(w1fVar);
                try {
                    o8f.p();
                    nre nreVar = new nre(ncaVar);
                    g09 g09Var = new g09((byte) 1);
                    o8fVar.e(g09Var);
                    HashMap hashMap = new HashMap(g09Var.b);
                    HashMap hashMap2 = new HashMap(g09Var.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        whdVar = new whd(byteArrayOutputStream, hashMap, hashMap2);
                        cu7Var = (cu7) hashMap.get(nre.class);
                    } catch (IOException unused) {
                    }
                    if (cu7Var != null) {
                        cu7Var.a(nreVar, whdVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(nre.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                sh5 sh5Var = sh5.r;
                ep epVar = (ep) this.c;
                ((w1f) this.d).h = false;
                w1f w1fVar2 = (w1f) this.d;
                w1fVar2.f = Boolean.FALSE;
                epVar.a = new jaf(w1fVar2);
                try {
                    uef.D0();
                    w2f w2fVar = new w2f(epVar);
                    g09 g09Var2 = new g09((byte) 3);
                    sh5Var.e(g09Var2);
                    HashMap hashMap3 = new HashMap(g09Var2.b);
                    HashMap hashMap4 = new HashMap(g09Var2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        ztdVar = new ztd(byteArrayOutputStream2, hashMap3, hashMap4);
                        cu7Var2 = (cu7) hashMap3.get(w2f.class);
                    } catch (IOException unused2) {
                    }
                    if (cu7Var2 != null) {
                        cu7Var2.a(w2fVar, ztdVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(w2f.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                hof hofVar = hof.E;
                ie4 ie4Var = (ie4) this.c;
                ((w1f) this.d).h = false;
                w1f w1fVar3 = (w1f) this.d;
                w1fVar3.f = Boolean.FALSE;
                ie4Var.a = new gmf(w1fVar3);
                try {
                    hof.R();
                    xef xefVar = new xef(ie4Var);
                    g09 g09Var3 = new g09((byte) 2);
                    hofVar.x(g09Var3);
                    HashMap hashMap5 = new HashMap(g09Var3.b);
                    HashMap hashMap6 = new HashMap(g09Var3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        vrdVar = new vrd(byteArrayOutputStream3, hashMap5, hashMap6);
                        cu7Var3 = (cu7) hashMap5.get(xef.class);
                    } catch (IOException unused3) {
                    }
                    if (cu7Var3 != null) {
                        cu7Var3.a(xefVar, vrdVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(xef.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public qx(sb4 sb4Var, ga6 ga6Var) {
        this.a = (byte) 12;
        this.d = sb4Var;
        this.b = true;
        this.c = ga6Var;
    }

    public qx(sqa sqaVar, Object obj, byte b) {
        this.a = b;
        this.d = sqaVar;
        this.c = obj;
    }

    public qx(String str, String str2, boolean z) {
        this.a = (byte) 15;
        this.d = str;
        this.c = str2;
        this.b = z;
    }

    public qx(ep epVar, int i) {
        this.a = (byte) 14;
        this.d = new Object();
        this.c = epVar;
        uef.D0();
        this.b = i;
    }

    public qx(ie4 ie4Var, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = ie4Var;
        hof.R();
        this.b = i;
    }

    public qx(nca ncaVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = ncaVar;
        o8f.p();
        this.b = i;
    }

    public qx() {
        this.a = (byte) 5;
    }

    public qx(View view) {
        this.a = (byte) 3;
        vk4 vk4Var = new vk4(view);
        this.c = vk4Var;
        vk4Var.K = false;
        vk4Var.N = hl.M(4000.0f);
        vk4Var.L = true;
        mm mmVar = new mm(view, 0L, 220L, v43.h);
        this.d = mmVar;
        mmVar.e(true, 0.0f);
    }

    public qx(mx9 mx9Var) {
        this.a = (byte) 8;
        this.c = mx9Var;
        this.d = new oo();
    }

    public qx(xq2 xq2Var, qq2 qq2Var) {
        this.a = (byte) 4;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public qx(rg0 rg0Var) {
        this.a = (byte) 2;
        rg0Var.getClass();
        this.c = rg0Var;
        this.d = new zu6();
    }

    public qx(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public qx(px pxVar, px pxVar2) {
        this.a = (byte) 0;
        this.c = pxVar;
        this.d = pxVar2;
        this.b = true;
    }

    public qx(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public qx(ev1 ev1Var, fm0 fm0Var) {
        this.a = (byte) 1;
        this.c = ev1Var;
        this.d = fm0Var;
    }

    public qx(orc orcVar) {
        this.a = (byte) 10;
        this.d = orcVar;
        this.c = new int[2];
    }
}
