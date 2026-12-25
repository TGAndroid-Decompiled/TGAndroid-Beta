package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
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
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.s;
public final class tz implements uz6, zn0, iq9 {
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;

    public tz(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            rk4.g(e, true);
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
                rk4.g(e2, true);
            }
        }
    }

    @Override
    public final int A1() {
        return ((it1) this.c).A1();
    }

    @Override
    public final int E0() {
        int E0 = ((it1) this.c).E0();
        if (Color.alpha(E0) != 0) {
            return E0;
        }
        if (this.b) {
            return 318767103;
        }
        return 788529151;
    }

    @Override
    public final float I0() {
        return -1.0f;
    }

    @Override
    public final float J0() {
        return -1.0f;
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
        cl6 cl6Var;
        boolean z;
        zee zeeVar = (zee) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            cl6Var = ((el6) this.c).b;
            z = this.b;
            ((el6) this.c).b = null;
        }
        if (cl6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            fo2.x(zeeVar, cl6Var, z, taskCompletionSource);
        }
    }

    @Override
    public final uz b(fr frVar) {
        MediaCodec mediaCodec;
        xz6 wzVar;
        int i;
        uz uzVar;
        String str = ((zz6) frVar.a).a;
        uz uzVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    wzVar = new dv8(mediaCodec, (byte) 24);
                    i = 4;
                } else {
                    wzVar = new wz(mediaCodec, (HandlerThread) ((sz) this.d).get());
                    i = 0;
                }
                uzVar = new uz(mediaCodec, (HandlerThread) ((sz) this.c).get(), wzVar, (pv6) frVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) frVar.d;
            if (surface == null && ((zz6) frVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            uzVar.b((MediaFormat) frVar.b, surface, (MediaCrypto) frVar.e, i);
            return uzVar;
        } catch (Exception e3) {
            e = e3;
            uzVar2 = uzVar;
            if (uzVar2 == null) {
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
            } else {
                uzVar2.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        os4 os4Var = (os4) this.c;
        float f5 = ((io) this.d).c;
        if (f5 > 0.0f && f2 > f) {
            TextPaint textPaint = os4Var.a;
            TextPaint textPaint2 = os4Var.a;
            if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
                os4Var.w(f4);
            }
            os4Var.u(i);
            float c = os4Var.c();
            if (c > 0.0f) {
                float min = Math.min(1.0f, (f2 - f) / c);
                int ceil = (int) Math.ceil(f4);
                if (uo6.a0) {
                    f = f2 - (c * min);
                }
                canvas.save();
                canvas.translate(f, f3);
                canvas.scale(min, min);
                os4Var.setBounds(0, -ceil, cn.M(4000.0f), ceil);
                os4Var.C = (int) (i2 * f5);
                Shader shader2 = textPaint2.getShader();
                if (shader != null) {
                    textPaint2.setShader(shader);
                }
                os4Var.draw(canvas);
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
        yaa yaaVar = (yaa) this.c;
        mg6 m = yaaVar.m();
        if (m.b == bg6.b) {
            m.a(new rm9(yaaVar, (byte) 0));
            final pq pqVar = (pq) this.d;
            if (!pqVar.c) {
                m.a(new hg6() {
                    @Override
                    public final void b(kg6 kg6Var, ag6 ag6Var) {
                        ag6 ag6Var2 = ag6.ON_START;
                        pq pqVar2 = pq.this;
                        if (ag6Var == ag6Var2) {
                            pqVar2.e = true;
                        } else if (ag6Var == ag6.ON_STOP) {
                            pqVar2.e = false;
                        }
                    }
                });
                pqVar.c = true;
                this.b = true;
                return;
            }
            qac.g("SavedStateRegistry was already attached.");
            return;
        }
        qac.g("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        mg6 m = ((yaa) this.c).m();
        if (m.b.compareTo(bg6.d) < 0) {
            pq pqVar = (pq) this.d;
            if (pqVar.c) {
                if (!pqVar.d) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    pqVar.a = bundle2;
                    pqVar.d = true;
                    return;
                }
                qac.g("SavedStateRegistry was already restored.");
                return;
            }
            qac.g("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        bg6 bg6Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + bg6Var).toString());
    }

    public final void h(Bundle bundle) {
        pq pqVar = (pq) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) pqVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        o9a o9aVar = (o9a) pqVar.f;
        m9a m9aVar = new m9a(o9aVar);
        o9aVar.c.put(m9aVar, Boolean.FALSE);
        while (m9aVar.hasNext()) {
            Map.Entry entry = (Map.Entry) m9aVar.next();
            bundle2.putBundle((String) entry.getKey(), ((xaa) entry.getValue()).c());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    @Override
    public final int i() {
        int i;
        int i2;
        int i3 = ((it1) this.c).i();
        boolean z = this.b;
        float f = ChatActivityEnterView.s9;
        int alpha = Color.alpha(i3);
        if (z) {
            i = 227;
        } else {
            i = 232;
        }
        int p = mr2.p(i3, Math.max(alpha, i));
        if (z) {
            i2 = -394624370;
        } else {
            i2 = -253104912;
        }
        return mr2.f(((s) this.d).O2.getAlpha(), p, i2);
    }

    public final void j(CharSequence charSequence, boolean z) {
        boolean z2;
        os4 os4Var = (os4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        if (!isEmpty) {
            if (z && this.b && !uo6.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            os4Var.t(charSequence, z2, true);
        }
        if (this.b != z3) {
            this.b = z3;
            if (!z) {
                ((io) this.d).g(z3, true);
            }
        }
        os4Var.invalidateSelf();
    }

    @Override
    public final int j0() {
        int j0 = ((it1) this.c).j0();
        if (Color.alpha(j0) != 0) {
            return j0;
        }
        if (this.b) {
            return 536870911;
        }
        return 1308622847;
    }

    public final synchronized el6 k() {
        return (el6) this.c;
    }

    @Override
    public final float k1() {
        return Math.max(1.0f, cn.O(0.5f));
    }

    public final byte[] l() {
        a0e a0eVar;
        k68 k68Var;
        cce cceVar;
        k68 k68Var2;
        y9e y9eVar;
        k68 k68Var3;
        switch (this.a) {
            case 13:
                twf twfVar = twf.h;
                fld fldVar = (fld) this.c;
                ((ujf) this.d).h = false;
                ujf ujfVar = (ujf) this.d;
                ujfVar.f = Boolean.FALSE;
                fldVar.b = new gkf(ujfVar);
                try {
                    mqf.A4();
                    m9f m9fVar = new m9f(fldVar);
                    kd9 kd9Var = new kd9((byte) 1);
                    twfVar.L(kd9Var);
                    HashMap hashMap = new HashMap(kd9Var.b);
                    HashMap hashMap2 = new HashMap(kd9Var.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        a0eVar = new a0e(byteArrayOutputStream, hashMap, hashMap2);
                        k68Var = (k68) hashMap.get(m9f.class);
                    } catch (IOException unused) {
                    }
                    if (k68Var != null) {
                        k68Var.a(m9fVar, a0eVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(m9f.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                jxe jxeVar = jxe.n;
                fr frVar = (fr) this.c;
                ((ujf) this.d).h = false;
                ujf ujfVar2 = (ujf) this.d;
                ujfVar2.f = Boolean.FALSE;
                frVar.a = new isf(ujfVar2);
                try {
                    twf.V3();
                    ukf ukfVar = new ukf(frVar);
                    kd9 kd9Var2 = new kd9((byte) 3);
                    jxeVar.c(kd9Var2);
                    HashMap hashMap3 = new HashMap(kd9Var2.b);
                    HashMap hashMap4 = new HashMap(kd9Var2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        cceVar = new cce(byteArrayOutputStream2, hashMap3, hashMap4);
                        k68Var2 = (k68) hashMap3.get(ukf.class);
                    } catch (IOException unused2) {
                    }
                    if (k68Var2 != null) {
                        k68Var2.a(ukfVar, cceVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(ukf.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                xr5 xr5Var = xr5.x;
                ehc ehcVar = (ehc) this.c;
                ((ujf) this.d).h = false;
                ujf ujfVar3 = (ujf) this.d;
                ujfVar3.f = Boolean.FALSE;
                ehcVar.b = new e4g(ujfVar3);
                try {
                    f6g.a();
                    wwf wwfVar = new wwf(ehcVar);
                    kd9 kd9Var3 = new kd9((byte) 2);
                    xr5Var.c(kd9Var3);
                    HashMap hashMap5 = new HashMap(kd9Var3.b);
                    HashMap hashMap6 = new HashMap(kd9Var3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        y9eVar = new y9e(byteArrayOutputStream3, hashMap5, hashMap6);
                        k68Var3 = (k68) hashMap5.get(wwf.class);
                    } catch (IOException unused3) {
                    }
                    if (k68Var3 != null) {
                        k68Var3.a(wwfVar, y9eVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(wwf.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    @Override
    public final int l1() {
        return 0;
    }

    @Override
    public final int x0() {
        if (this.b) {
            return 620756991;
        }
        return 385875968;
    }

    public tz(fj4 fj4Var, el6 el6Var) {
        this.a = (byte) 12;
        this.d = fj4Var;
        this.b = true;
        this.c = el6Var;
    }

    public tz(k5b k5bVar, Object obj, byte b) {
        this.a = b;
        this.d = k5bVar;
        this.c = obj;
    }

    public tz(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
    }

    public tz(fr frVar, int i) {
        this.a = (byte) 14;
        this.d = new Object();
        this.c = frVar;
        twf.V3();
        this.b = i;
    }

    public tz(ehc ehcVar, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = ehcVar;
        f6g.a();
        this.b = i;
    }

    public tz(fld fldVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = fldVar;
        mqf.A4();
        this.b = i;
    }

    public tz() {
        this.a = (byte) 4;
    }

    public tz(yaa yaaVar) {
        this.a = (byte) 8;
        this.c = yaaVar;
        this.d = new pq();
    }

    public tz(View view, float f) {
        this.a = (byte) 2;
        os4 os4Var = new os4(view, (byte) 0);
        this.c = os4Var;
        os4Var.w(f);
        k93 k93Var = k93.h;
        os4Var.m(0.3f, 420L, 6.0f, k93Var);
        os4Var.B = 0.2f;
        os4Var.K = true;
        os4Var.N = cn.M(4000.0f);
        os4Var.L = true;
        io ioVar = new io(view, 0L, 220L, k93Var);
        this.d = ioVar;
        ioVar.f(true, 0.0f);
    }

    public tz(ev2 ev2Var, xu2 xu2Var) {
        this.a = (byte) 3;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public tz(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public tz(sz szVar, sz szVar2) {
        this.a = (byte) 0;
        this.c = szVar;
        this.d = szVar2;
        this.b = true;
    }

    public tz(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public tz(zx1 zx1Var, ep0 ep0Var) {
        this.a = (byte) 1;
        this.c = zx1Var;
        this.d = ep0Var;
    }

    public tz(j9d j9dVar) {
        this.a = (byte) 10;
        this.d = j9dVar;
        this.c = new int[2];
    }
}
