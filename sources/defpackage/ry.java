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
public final class ry implements go6, kc9 {
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;

    public ry(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            fd4.g(e, true);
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
                fd4.g(e2, true);
            }
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        w96 w96Var;
        boolean z;
        rvd rvdVar = (rvd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            w96Var = ((y96) this.c).b;
            z = this.b;
            ((y96) this.c).b = null;
        }
        if (w96Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            dmf.U3(rvdVar, w96Var, z, taskCompletionSource);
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
    public final sy a(eq eqVar) {
        MediaCodec mediaCodec;
        jo6 uyVar;
        int i;
        sy syVar;
        String str = ((lo6) eqVar.a).a;
        sy syVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    uyVar = new et8(mediaCodec, (byte) 18);
                    i = 4;
                } else {
                    uyVar = new uy(mediaCodec, (HandlerThread) ((qy) this.d).get());
                    i = 0;
                }
                syVar = new sy(mediaCodec, (HandlerThread) ((qy) this.c).get(), uyVar, (fk6) eqVar.f);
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
            if (surface == null && ((lo6) eqVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            syVar.p((MediaFormat) eqVar.b, surface, (MediaCrypto) eqVar.e, i);
            return syVar;
        } catch (Exception e3) {
            e = e3;
            syVar2 = syVar;
            if (syVar2 == null) {
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
            } else {
                syVar2.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        yk4 yk4Var = (yk4) this.c;
        float f5 = ((mn) this.d).c;
        if (f5 > 0.0f && f2 > f) {
            TextPaint textPaint = yk4Var.a;
            TextPaint textPaint2 = yk4Var.a;
            if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
                yk4Var.w(f4);
            }
            yk4Var.u(i);
            float c = yk4Var.c();
            if (c > 0.0f) {
                float min = Math.min(1.0f, (f2 - f) / c);
                int ceil = (int) Math.ceil(f4);
                if (nd6.a0) {
                    f = f2 - (c * min);
                }
                canvas.save();
                canvas.translate(f, f3);
                canvas.scale(min, min);
                yk4Var.setBounds(0, -ceil, hm.L(4000.0f), ceil);
                yk4Var.C = (int) (i2 * f5);
                Shader shader2 = textPaint2.getShader();
                if (shader != null) {
                    textPaint2.setShader(shader);
                }
                yk4Var.draw(canvas);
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
        ow9 ow9Var = (ow9) this.c;
        h56 m = ow9Var.m();
        if (m.b == w46.b) {
            m.a(new o89(ow9Var, (byte) 0));
            final op opVar = (op) this.d;
            if (!opVar.c) {
                m.a(new c56() {
                    @Override
                    public final void b(f56 f56Var, v46 v46Var) {
                        v46 v46Var2 = v46.ON_START;
                        op opVar2 = op.this;
                        if (v46Var == v46Var2) {
                            opVar2.e = true;
                        } else if (v46Var == v46.ON_STOP) {
                            opVar2.e = false;
                        }
                    }
                });
                opVar.c = true;
                this.b = true;
                return;
            }
            okb.g("SavedStateRegistry was already attached.");
            return;
        }
        okb.g("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        h56 m = ((ow9) this.c).m();
        if (m.b.compareTo(w46.d) < 0) {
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
                okb.g("SavedStateRegistry was already restored.");
                return;
            }
            okb.g("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        w46 w46Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + w46Var).toString());
    }

    public final void h(Bundle bundle) {
        op opVar = (op) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) opVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        hv9 hv9Var = (hv9) opVar.f;
        fv9 fv9Var = new fv9(hv9Var);
        hv9Var.c.put(fv9Var, Boolean.FALSE);
        while (fv9Var.hasNext()) {
            Map.Entry entry = (Map.Entry) fv9Var.next();
            bundle2.putBundle((String) entry.getKey(), ((nw9) entry.getValue()).c());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void i(CharSequence charSequence, boolean z) {
        boolean z2;
        yk4 yk4Var = (yk4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        if (!isEmpty) {
            if (z && this.b && !nd6.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            yk4Var.t(charSequence, z2, true);
        }
        if (this.b != z3) {
            this.b = z3;
            if (!z) {
                ((mn) this.d).f(z3, true);
            }
        }
        yk4Var.invalidateSelf();
    }

    public final synchronized y96 j() {
        return (y96) this.c;
    }

    public final byte[] k() {
        qgd qgdVar;
        et7 et7Var;
        tsd tsdVar;
        et7 et7Var2;
        pqd pqdVar;
        et7 et7Var3;
        switch (this.a) {
            case 13:
                i7f i7fVar = i7f.h;
                nba nbaVar = (nba) this.c;
                ((p0f) this.d).h = false;
                p0f p0fVar = (p0f) this.d;
                p0fVar.f = Boolean.FALSE;
                nbaVar.a = new b1f(p0fVar);
                try {
                    i7f.o();
                    hqe hqeVar = new hqe(nbaVar);
                    gz8 gz8Var = new gz8((byte) 1);
                    i7fVar.e(gz8Var);
                    HashMap hashMap = new HashMap(gz8Var.b);
                    HashMap hashMap2 = new HashMap(gz8Var.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        qgdVar = new qgd(byteArrayOutputStream, hashMap, hashMap2);
                        et7Var = (et7) hashMap.get(hqe.class);
                    } catch (IOException unused) {
                    }
                    if (et7Var != null) {
                        et7Var.a(hqeVar, qgdVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(hqe.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                jh5 jh5Var = jh5.r;
                eq eqVar = (eq) this.c;
                ((p0f) this.d).h = false;
                p0f p0fVar2 = (p0f) this.d;
                p0fVar2.f = Boolean.FALSE;
                eqVar.a = new d9f(p0fVar2);
                try {
                    odf.D0();
                    p1f p1fVar = new p1f(eqVar);
                    gz8 gz8Var2 = new gz8((byte) 3);
                    jh5Var.e(gz8Var2);
                    HashMap hashMap3 = new HashMap(gz8Var2.b);
                    HashMap hashMap4 = new HashMap(gz8Var2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        tsdVar = new tsd(byteArrayOutputStream2, hashMap3, hashMap4);
                        et7Var2 = (et7) hashMap3.get(p1f.class);
                    } catch (IOException unused2) {
                    }
                    if (et7Var2 != null) {
                        et7Var2.a(p1fVar, tsdVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(p1f.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                bnf bnfVar = bnf.E;
                q0c q0cVar = (q0c) this.c;
                ((p0f) this.d).h = false;
                p0f p0fVar3 = (p0f) this.d;
                p0fVar3.f = Boolean.FALSE;
                q0cVar.a = new alf(p0fVar3);
                try {
                    bnf.R();
                    rdf rdfVar = new rdf(q0cVar);
                    gz8 gz8Var3 = new gz8((byte) 2);
                    bnfVar.z(gz8Var3);
                    HashMap hashMap5 = new HashMap(gz8Var3.b);
                    HashMap hashMap6 = new HashMap(gz8Var3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        pqdVar = new pqd(byteArrayOutputStream3, hashMap5, hashMap6);
                        et7Var3 = (et7) hashMap5.get(rdf.class);
                    } catch (IOException unused3) {
                    }
                    if (et7Var3 != null) {
                        et7Var3.a(rdfVar, pqdVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(rdf.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    public ry(tb4 tb4Var, y96 y96Var) {
        this.a = (byte) 12;
        this.d = tb4Var;
        this.b = true;
        this.c = y96Var;
    }

    public ry(spa spaVar, Object obj, byte b) {
        this.a = b;
        this.d = spaVar;
        this.c = obj;
    }

    public ry(String str, String str2, boolean z) {
        this.a = (byte) 15;
        this.d = str;
        this.c = str2;
        this.b = z;
    }

    public ry(eq eqVar, int i) {
        this.a = (byte) 14;
        this.d = new Object();
        this.c = eqVar;
        odf.D0();
        this.b = i;
    }

    public ry(nba nbaVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = nbaVar;
        i7f.o();
        this.b = i;
    }

    public ry(q0c q0cVar, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = q0cVar;
        bnf.R();
        this.b = i;
    }

    public ry() {
        this.a = (byte) 5;
    }

    public ry(View view) {
        this.a = (byte) 3;
        yk4 yk4Var = new yk4(view);
        this.c = yk4Var;
        yk4Var.K = false;
        yk4Var.N = hm.L(4000.0f);
        yk4Var.L = true;
        mn mnVar = new mn(view, 0L, 220L, r53.h);
        this.d = mnVar;
        mnVar.e(true, 0.0f);
    }

    public ry(ow9 ow9Var) {
        this.a = (byte) 8;
        this.c = ow9Var;
        this.d = new op();
    }

    public ry(tr2 tr2Var, mr2 mr2Var) {
        this.a = (byte) 4;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public ry(sh0 sh0Var) {
        this.a = (byte) 2;
        sh0Var.getClass();
        this.c = sh0Var;
        this.d = new ru6();
    }

    public ry(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public ry(qy qyVar, qy qyVar2) {
        this.a = (byte) 0;
        this.c = qyVar;
        this.d = qyVar2;
        this.b = true;
    }

    public ry(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public ry(bw1 bw1Var, fn0 fn0Var) {
        this.a = (byte) 1;
        this.c = bw1Var;
        this.d = fn0Var;
    }

    public ry(oqc oqcVar) {
        this.a = (byte) 10;
        this.d = oqcVar;
        this.c = new int[2];
    }
}
