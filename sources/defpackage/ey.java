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
public final class ey implements tq6, hg9 {
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;

    public ey(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            ef4.g(e, true);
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
                ef4.g(e2, true);
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        hc6 hc6Var;
        boolean z;
        q0e q0eVar = (q0e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            hc6Var = ((jc6) this.c).b;
            z = this.b;
            ((jc6) this.c).b = null;
        }
        if (hc6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            arf.U3(q0eVar, hc6Var, z, taskCompletionSource);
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
    public final fy a(rp rpVar) {
        MediaCodec mediaCodec;
        wq6 hyVar;
        int i;
        fy fyVar;
        String str = ((yq6) rpVar.a).a;
        fy fyVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    hyVar = new mc9(mediaCodec, (byte) 15);
                    i = 4;
                } else {
                    hyVar = new hy(mediaCodec, (HandlerThread) ((dy) this.d).get());
                    i = 0;
                }
                fyVar = new fy(mediaCodec, (HandlerThread) ((dy) this.c).get(), hyVar, (rm6) rpVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) rpVar.d;
            if (surface == null && ((yq6) rpVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            fyVar.p((MediaFormat) rpVar.b, surface, (MediaCrypto) rpVar.e, i);
            return fyVar;
        } catch (Exception e3) {
            e = e3;
            fyVar2 = fyVar;
            if (fyVar2 == null) {
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
            } else {
                fyVar2.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        wm4 wm4Var = (wm4) this.c;
        float f5 = ((um) this.d).c;
        if (f5 > 0.0f && f2 > f) {
            TextPaint textPaint = wm4Var.a;
            TextPaint textPaint2 = wm4Var.a;
            if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
                wm4Var.w(f4);
            }
            wm4Var.u(i);
            float c = wm4Var.c();
            if (c > 0.0f) {
                float min = Math.min(1.0f, (f2 - f) / c);
                int ceil = (int) Math.ceil(f4);
                if (ag6.a0) {
                    f = f2 - (c * min);
                }
                canvas.save();
                canvas.translate(f, f3);
                canvas.scale(min, min);
                wm4Var.setBounds(0, -ceil, pl.M(4000.0f), ceil);
                wm4Var.C = (int) (i2 * f5);
                Shader shader2 = textPaint2.getShader();
                if (shader != null) {
                    textPaint2.setShader(shader);
                }
                wm4Var.draw(canvas);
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
        m0a m0aVar = (m0a) this.c;
        r76 m = m0aVar.m();
        if (m.b == g76.b) {
            m.a(new qc9(m0aVar, (byte) 0));
            final bp bpVar = (bp) this.d;
            if (!bpVar.c) {
                m.a(new m76() {
                    @Override
                    public final void b(p76 p76Var, f76 f76Var) {
                        f76 f76Var2 = f76.ON_START;
                        bp bpVar2 = bp.this;
                        if (f76Var == f76Var2) {
                            bpVar2.e = true;
                        } else if (f76Var == f76.ON_STOP) {
                            bpVar2.e = false;
                        }
                    }
                });
                bpVar.c = true;
                this.b = true;
                return;
            }
            xob.c("SavedStateRegistry was already attached.");
            return;
        }
        xob.c("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        r76 m = ((m0a) this.c).m();
        if (m.b.compareTo(g76.d) < 0) {
            bp bpVar = (bp) this.d;
            if (bpVar.c) {
                if (!bpVar.d) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    bpVar.a = bundle2;
                    bpVar.d = true;
                    return;
                }
                xob.c("SavedStateRegistry was already restored.");
                return;
            }
            xob.c("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        g76 g76Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + g76Var).toString());
    }

    public final void h(Bundle bundle) {
        bp bpVar = (bp) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) bpVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        fz9 fz9Var = (fz9) bpVar.f;
        dz9 dz9Var = new dz9(fz9Var);
        fz9Var.c.put(dz9Var, Boolean.FALSE);
        while (dz9Var.hasNext()) {
            Map.Entry entry = (Map.Entry) dz9Var.next();
            bundle2.putBundle((String) entry.getKey(), ((l0a) entry.getValue()).c());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void i(CharSequence charSequence, boolean z) {
        boolean z2;
        wm4 wm4Var = (wm4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        if (!isEmpty) {
            if (z && this.b && !ag6.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            wm4Var.t(charSequence, z2, true);
        }
        if (this.b != z3) {
            this.b = z3;
            if (!z) {
                ((um) this.d).f(z3, true);
            }
        }
        wm4Var.invalidateSelf();
    }

    public final synchronized jc6 j() {
        return (jc6) this.c;
    }

    public final byte[] k() {
        old oldVar;
        gx7 gx7Var;
        sxd sxdVar;
        gx7 gx7Var2;
        ovd ovdVar;
        gx7 gx7Var3;
        switch (this.a) {
            case 13:
                fcf fcfVar = fcf.h;
                ofa ofaVar = (ofa) this.c;
                ((n5f) this.d).h = false;
                n5f n5fVar = (n5f) this.d;
                n5fVar.f = Boolean.FALSE;
                ofaVar.a = new z5f(n5fVar);
                try {
                    fcf.n();
                    eve eveVar = new eve(ofaVar);
                    wld wldVar = new wld((byte) 0);
                    fcfVar.a(wldVar);
                    HashMap hashMap = new HashMap(wldVar.b);
                    HashMap hashMap2 = new HashMap(wldVar.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        oldVar = new old(byteArrayOutputStream, hashMap, hashMap2);
                        gx7Var = (gx7) hashMap.get(eve.class);
                    } catch (IOException unused) {
                    }
                    if (gx7Var != null) {
                        gx7Var.a(eveVar, oldVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(eve.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                tj5 tj5Var = tj5.r;
                rp rpVar = (rp) this.c;
                ((n5f) this.d).h = false;
                n5f n5fVar2 = (n5f) this.d;
                n5fVar2.f = Boolean.FALSE;
                rpVar.a = new aef(n5fVar2);
                try {
                    lif.C0();
                    n6f n6fVar = new n6f(rpVar);
                    wld wldVar2 = new wld((byte) 2);
                    tj5Var.i(wldVar2);
                    HashMap hashMap3 = new HashMap(wldVar2.b);
                    HashMap hashMap4 = new HashMap(wldVar2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        sxdVar = new sxd(byteArrayOutputStream2, hashMap3, hashMap4);
                        gx7Var2 = (gx7) hashMap3.get(n6f.class);
                    } catch (IOException unused2) {
                    }
                    if (gx7Var2 != null) {
                        gx7Var2.a(n6fVar, sxdVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(n6f.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                yrf yrfVar = yrf.E;
                jg4 jg4Var = (jg4) this.c;
                ((n5f) this.d).h = false;
                n5f n5fVar3 = (n5f) this.d;
                n5fVar3.f = Boolean.FALSE;
                jg4Var.a = new xpf(n5fVar3);
                try {
                    yrf.T();
                    oif oifVar = new oif(jg4Var);
                    wld wldVar3 = new wld((byte) 1);
                    yrfVar.y(wldVar3);
                    HashMap hashMap5 = new HashMap(wldVar3.b);
                    HashMap hashMap6 = new HashMap(wldVar3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        ovdVar = new ovd(byteArrayOutputStream3, hashMap5, hashMap6);
                        gx7Var3 = (gx7) hashMap5.get(oif.class);
                    } catch (IOException unused3) {
                    }
                    if (gx7Var3 != null) {
                        gx7Var3.a(oifVar, ovdVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(oif.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public ey(sd4 sd4Var, jc6 jc6Var) {
        this.a = (byte) 12;
        this.d = sd4Var;
        this.b = true;
        this.c = jc6Var;
    }

    public ey(cua cuaVar, Object obj, byte b) {
        this.a = b;
        this.d = cuaVar;
        this.c = obj;
    }

    public ey(String str, String str2, boolean z) {
        this.a = (byte) 15;
        this.d = str;
        this.c = str2;
        this.b = z;
    }

    public ey(rp rpVar, int i) {
        this.a = (byte) 14;
        this.d = new Object();
        this.c = rpVar;
        lif.C0();
        this.b = i;
    }

    public ey(jg4 jg4Var, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = jg4Var;
        yrf.T();
        this.b = i;
    }

    public ey(ofa ofaVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = ofaVar;
        fcf.n();
        this.b = i;
    }

    public ey() {
        this.a = (byte) 5;
    }

    public ey(m0a m0aVar) {
        this.a = (byte) 8;
        this.c = m0aVar;
        this.d = new bp();
    }

    public ey(View view, float f) {
        this.a = (byte) 3;
        wm4 wm4Var = new wm4(view, (byte) 0);
        this.c = wm4Var;
        wm4Var.w(f);
        j63 j63Var = j63.h;
        wm4Var.m(0.3f, 420L, 6.0f, j63Var);
        wm4Var.B = 0.2f;
        wm4Var.K = true;
        wm4Var.N = pl.M(4000.0f);
        wm4Var.L = true;
        um umVar = new um(view, 0L, 220L, j63Var);
        this.d = umVar;
        umVar.e(true, 0.0f);
    }

    public ey(es2 es2Var, xr2 xr2Var) {
        this.a = (byte) 4;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public ey(qh0 qh0Var) {
        this.a = (byte) 2;
        qh0Var.getClass();
        this.c = qh0Var;
        this.d = new bx6();
    }

    public ey(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public ey(dy dyVar, dy dyVar2) {
        this.a = (byte) 0;
        this.c = dyVar;
        this.d = dyVar2;
        this.b = true;
    }

    public ey(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public ey(dw1 dw1Var, dn0 dn0Var) {
        this.a = (byte) 1;
        this.c = dw1Var;
        this.d = dn0Var;
    }

    public ey(dvc dvcVar) {
        this.a = (byte) 10;
        this.d = dvcVar;
        this.c = new int[2];
    }
}
