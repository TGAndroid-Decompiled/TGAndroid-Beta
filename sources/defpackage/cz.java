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
public final class cz implements dt6, an0, xh9 {
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;

    public cz(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            tg4.g(e, true);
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
                tg4.g(e2, true);
            }
        }
    }

    @Override
    public final int D0() {
        if (this.b) {
            return 620756991;
        }
        return 385875968;
    }

    @Override
    public final int M1() {
        return ((sr1) this.c).M1();
    }

    @Override
    public final int O0() {
        int O0 = ((sr1) this.c).O0();
        if (Color.alpha(O0) != 0) {
            return O0;
        }
        if (this.b) {
            return 318767103;
        }
        return 788529151;
    }

    @Override
    public final float Q0() {
        return -1.0f;
    }

    @Override
    public final float R0() {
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
        te6 te6Var;
        boolean z;
        vpg vpgVar = (vpg) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            te6Var = ((ve6) this.c).b;
            z = this.b;
            ((ve6) this.c).b = null;
        }
        if (te6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            kl2.T5(vpgVar, te6Var, z, taskCompletionSource);
        }
    }

    @Override
    public final dz b(qq qqVar) {
        MediaCodec mediaCodec;
        gt6 fzVar;
        int i;
        dz dzVar;
        String str = ((it6) qqVar.a).a;
        dz dzVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    fzVar = new ph8(mediaCodec, (byte) 24);
                    i = 4;
                } else {
                    fzVar = new fz(mediaCodec, (HandlerThread) ((bz) this.d).get());
                    i = 0;
                }
                dzVar = new dz(mediaCodec, (HandlerThread) ((bz) this.c).get(), fzVar, (dp6) qqVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) qqVar.d;
            if (surface == null && ((it6) qqVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            dzVar.b((MediaFormat) qqVar.b, surface, (MediaCrypto) qqVar.e, i);
            return dzVar;
        } catch (Exception e3) {
            e = e3;
            dzVar2 = dzVar;
            if (dzVar2 == null) {
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
            } else {
                dzVar2.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        mo4 mo4Var = (mo4) this.c;
        float f5 = ((sn) this.d).c;
        if (f5 > 0.0f && f2 > f) {
            TextPaint textPaint = mo4Var.a;
            TextPaint textPaint2 = mo4Var.a;
            if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
                mo4Var.w(f4);
            }
            mo4Var.u(i);
            float c = mo4Var.c();
            if (c > 0.0f) {
                float min = Math.min(1.0f, (f2 - f) / c);
                int ceil = (int) Math.ceil(f4);
                if (ki6.a0) {
                    f = f2 - (c * min);
                }
                canvas.save();
                canvas.translate(f, f3);
                canvas.scale(min, min);
                mo4Var.setBounds(0, -ceil, nm.M(4000.0f), ceil);
                mo4Var.C = (int) (i2 * f5);
                Shader shader2 = textPaint2.getShader();
                if (shader != null) {
                    textPaint2.setShader(shader);
                }
                mo4Var.draw(canvas);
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
        a2a a2aVar = (a2a) this.c;
        fa6 m = a2aVar.m();
        if (m.b == u96.b) {
            m.a(new he9(a2aVar, (byte) 0));
            final aq aqVar = (aq) this.d;
            if (!aqVar.c) {
                m.a(new aa6() {
                    @Override
                    public final void b(da6 da6Var, t96 t96Var) {
                        t96 t96Var2 = t96.ON_START;
                        aq aqVar2 = aq.this;
                        if (t96Var == t96Var2) {
                            aqVar2.e = true;
                        } else if (t96Var == t96.ON_STOP) {
                            aqVar2.e = false;
                        }
                    }
                });
                aqVar.c = true;
                this.b = true;
                return;
            }
            vce.b("SavedStateRegistry was already attached.");
            return;
        }
        vce.b("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        fa6 m = ((a2a) this.c).m();
        if (m.b.compareTo(u96.d) < 0) {
            aq aqVar = (aq) this.d;
            if (aqVar.c) {
                if (!aqVar.d) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    aqVar.a = bundle2;
                    aqVar.d = true;
                    return;
                }
                vce.b("SavedStateRegistry was already restored.");
                return;
            }
            vce.b("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        u96 u96Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + u96Var).toString());
    }

    public final void h(Bundle bundle) {
        aq aqVar = (aq) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) aqVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        r0a r0aVar = (r0a) aqVar.f;
        p0a p0aVar = new p0a(r0aVar);
        r0aVar.c.put(p0aVar, Boolean.FALSE);
        while (p0aVar.hasNext()) {
            Map.Entry entry = (Map.Entry) p0aVar.next();
            bundle2.putBundle((String) entry.getKey(), ((z1a) entry.getValue()).c());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void i(CharSequence charSequence, boolean z) {
        boolean z2;
        mo4 mo4Var = (mo4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        if (!isEmpty) {
            if (z && this.b && !ki6.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            mo4Var.t(charSequence, z2, true);
        }
        if (this.b != z3) {
            this.b = z3;
            if (!z) {
                ((sn) this.d).g(z3, true);
            }
        }
        mo4Var.invalidateSelf();
    }

    public final synchronized ve6 j() {
        return (ve6) this.c;
    }

    public final byte[] k() {
        xag xagVar;
        mz7 mz7Var;
        zmg zmgVar;
        mz7 mz7Var2;
        vkg vkgVar;
        mz7 mz7Var3;
        switch (this.a) {
            case 13:
                q7i q7iVar = q7i.h;
                ewf ewfVar = (ewf) this.c;
                ((quh) this.d).h = false;
                quh quhVar = (quh) this.d;
                quhVar.f = Boolean.FALSE;
                ewfVar.b = new cvh(quhVar);
                try {
                    k1i.l();
                    ikh ikhVar = new ikh(ewfVar);
                    ebg ebgVar = new ebg((byte) 0);
                    q7iVar.v1(ebgVar);
                    HashMap hashMap = new HashMap(ebgVar.b);
                    HashMap hashMap2 = new HashMap(ebgVar.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        xagVar = new xag(byteArrayOutputStream, hashMap, hashMap2);
                        mz7Var = (mz7) hashMap.get(ikh.class);
                    } catch (IOException unused) {
                    }
                    if (mz7Var != null) {
                        mz7Var.a(ikhVar, xagVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(ikh.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                g8h g8hVar = g8h.n;
                qq qqVar = (qq) this.c;
                ((quh) this.d).h = false;
                quh quhVar2 = (quh) this.d;
                quhVar2.f = Boolean.FALSE;
                qqVar.a = new f3i(quhVar2);
                try {
                    q7i.H1();
                    qvh qvhVar = new qvh(qqVar);
                    ebg ebgVar2 = new ebg((byte) 2);
                    g8hVar.g(ebgVar2);
                    HashMap hashMap3 = new HashMap(ebgVar2.b);
                    HashMap hashMap4 = new HashMap(ebgVar2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        zmgVar = new zmg(byteArrayOutputStream2, hashMap3, hashMap4);
                        mz7Var2 = (mz7) hashMap3.get(qvh.class);
                    } catch (IOException unused2) {
                    }
                    if (mz7Var2 != null) {
                        mz7Var2.a(qvhVar, zmgVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(qvh.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                dm5 dm5Var = dm5.y;
                rse rseVar = (rse) this.c;
                ((quh) this.d).h = false;
                quh quhVar3 = (quh) this.d;
                quhVar3.f = Boolean.FALSE;
                rseVar.b = new bfi(quhVar3);
                try {
                    chi.A2();
                    t7i t7iVar = new t7i(rseVar);
                    ebg ebgVar3 = new ebg((byte) 1);
                    dm5Var.c(ebgVar3);
                    HashMap hashMap5 = new HashMap(ebgVar3.b);
                    HashMap hashMap6 = new HashMap(ebgVar3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        vkgVar = new vkg(byteArrayOutputStream3, hashMap5, hashMap6);
                        mz7Var3 = (mz7) hashMap5.get(t7i.class);
                    } catch (IOException unused3) {
                    }
                    if (mz7Var3 != null) {
                        mz7Var3.a(t7iVar, vkgVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(t7i.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    @Override
    public final int l() {
        int i;
        int i2;
        int l = ((sr1) this.c).l();
        boolean z = this.b;
        float f = ChatActivityEnterView.s9;
        int alpha = Color.alpha(l);
        if (z) {
            i = 227;
        } else {
            i = 232;
        }
        int p = ro2.p(l, Math.max(alpha, i));
        if (z) {
            i2 = -394624370;
        } else {
            i2 = -253104912;
        }
        return ro2.f(((s) this.d).O2.getAlpha(), p, i2);
    }

    @Override
    public final int l0() {
        int l0 = ((sr1) this.c).l0();
        if (Color.alpha(l0) != 0) {
            return l0;
        }
        if (this.b) {
            return 536870911;
        }
        return 1308622847;
    }

    @Override
    public final float u1() {
        return Math.max(1.0f, nm.O(0.5f));
    }

    @Override
    public final int v1() {
        return 0;
    }

    public cz(hf4 hf4Var, ve6 ve6Var) {
        this.a = (byte) 12;
        this.d = hf4Var;
        this.b = true;
        this.c = ve6Var;
    }

    public cz(ava avaVar, Object obj, byte b) {
        this.a = b;
        this.d = avaVar;
        this.c = obj;
    }

    public cz(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
    }

    public cz(qq qqVar, int i) {
        this.a = (byte) 14;
        this.d = new Object();
        this.c = qqVar;
        q7i.H1();
        this.b = i;
    }

    public cz(rse rseVar, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = rseVar;
        chi.A2();
        this.b = i;
    }

    public cz(ewf ewfVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = ewfVar;
        k1i.l();
        this.b = i;
    }

    public cz() {
        this.a = (byte) 4;
    }

    public cz(a2a a2aVar) {
        this.a = (byte) 8;
        this.c = a2aVar;
        this.d = new aq();
    }

    public cz(View view, float f) {
        this.a = (byte) 2;
        mo4 mo4Var = new mo4(view, (byte) 0);
        this.c = mo4Var;
        mo4Var.w(f);
        h63 h63Var = h63.h;
        mo4Var.m(0.3f, 420L, 6.0f, h63Var);
        mo4Var.B = 0.2f;
        mo4Var.K = true;
        mo4Var.N = nm.M(4000.0f);
        mo4Var.L = true;
        sn snVar = new sn(view, 0L, 220L, h63Var);
        this.d = snVar;
        snVar.f(true, 0.0f);
    }

    public cz(js2 js2Var, cs2 cs2Var) {
        this.a = (byte) 3;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public cz(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public cz(bz bzVar, bz bzVar2) {
        this.a = (byte) 0;
        this.c = bzVar;
        this.d = bzVar2;
        this.b = true;
    }

    public cz(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public cz(bw1 bw1Var, fo0 fo0Var) {
        this.a = (byte) 1;
        this.c = bw1Var;
        this.d = fo0Var;
    }

    public cz(nkf nkfVar) {
        this.a = (byte) 10;
        this.d = nkfVar;
        this.c = new int[2];
    }
}
