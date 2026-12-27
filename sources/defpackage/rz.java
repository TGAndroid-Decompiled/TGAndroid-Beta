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
public final class rz implements b07, wn0, cr9 {
    public final byte a;
    public boolean b;
    public Object c;
    public Object d;

    public rz(ByteBuffer byteBuffer, int i, RectF rectF) {
        this.a = (byte) 9;
        this.c = rectF;
        this.b = i;
        try {
            this.d = File.createTempFile("paint", ".bin", a.b.getCacheDir());
        } catch (Exception e) {
            mk4.g(e, true);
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
                mk4.g(e2, true);
            }
        }
    }

    @Override
    public final int E1() {
        return ((et1) this.c).E1();
    }

    @Override
    public final int G0() {
        int G0 = ((et1) this.c).G0();
        if (Color.alpha(G0) != 0) {
            return G0;
        }
        if (this.b) {
            return 318767103;
        }
        return 788529151;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final float K0() {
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
        yk6 yk6Var;
        boolean z;
        ozf ozfVar = (ozf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            yk6Var = ((al6) this.c).b;
            z = this.b;
            ((al6) this.c).b = null;
        }
        if (yk6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            zn2.v(ozfVar, yk6Var, z, taskCompletionSource);
        }
    }

    @Override
    public final sz b(dr drVar) {
        MediaCodec mediaCodec;
        e07 uzVar;
        int i;
        sz szVar;
        String str = ((g07) drVar.a).a;
        sz szVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (this.b && Build.VERSION.SDK_INT >= 36) {
                    uzVar = new c89(mediaCodec, (byte) 21);
                    i = 4;
                } else {
                    uzVar = new uz(mediaCodec, (HandlerThread) ((qz) this.d).get());
                    i = 0;
                }
                szVar = new sz(mediaCodec, (HandlerThread) ((qz) this.c).get(), uzVar, (lv6) drVar.f);
            } catch (Exception e) {
                e = e;
            }
        } catch (Exception e2) {
            e = e2;
            mediaCodec = null;
        }
        try {
            Trace.endSection();
            Surface surface = (Surface) drVar.d;
            if (surface == null && ((g07) drVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i |= 8;
            }
            szVar.b((MediaFormat) drVar.b, surface, (MediaCrypto) drVar.e, i);
            return szVar;
        } catch (Exception e3) {
            e = e3;
            szVar2 = szVar;
            if (szVar2 == null) {
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
            } else {
                szVar2.release();
            }
            throw e;
        }
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, int i, Shader shader, int i2) {
        is4 is4Var = (is4) this.c;
        float f5 = ((go) this.d).c;
        if (f5 > 0.0f && f2 > f) {
            TextPaint textPaint = is4Var.a;
            TextPaint textPaint2 = is4Var.a;
            if (Math.abs(textPaint.getTextSize() - f4) > 0.1f) {
                is4Var.w(f4);
            }
            is4Var.u(i);
            float c = is4Var.c();
            if (c > 0.0f) {
                float min = Math.min(1.0f, (f2 - f) / c);
                int ceil = (int) Math.ceil(f4);
                if (qo6.a0) {
                    f = f2 - (c * min);
                }
                canvas.save();
                canvas.translate(f, f3);
                canvas.scale(min, min);
                is4Var.setBounds(0, -ceil, an.M(4000.0f), ceil);
                is4Var.C = (int) (i2 * f5);
                Shader shader2 = textPaint2.getShader();
                if (shader != null) {
                    textPaint2.setShader(shader);
                }
                is4Var.draw(canvas);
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
        qba qbaVar = (qba) this.c;
        hg6 m = qbaVar.m();
        if (m.b == wf6.b) {
            m.a(new ln9(qbaVar, (byte) 0));
            final nq nqVar = (nq) this.d;
            if (!nqVar.c) {
                m.a(new cg6() {
                    @Override
                    public final void b(fg6 fg6Var, vf6 vf6Var) {
                        vf6 vf6Var2 = vf6.ON_START;
                        nq nqVar2 = nq.this;
                        if (vf6Var == vf6Var2) {
                            nqVar2.e = true;
                        } else if (vf6Var == vf6.ON_STOP) {
                            nqVar2.e = false;
                        }
                    }
                });
                nqVar.c = true;
                this.b = true;
                return;
            }
            dld.b("SavedStateRegistry was already attached.");
            return;
        }
        dld.b("Restarter must be created only during owner's initialization stage");
    }

    public final void g(Bundle bundle) {
        Bundle bundle2;
        if (!this.b) {
            f();
        }
        hg6 m = ((qba) this.c).m();
        if (m.b.compareTo(wf6.d) < 0) {
            nq nqVar = (nq) this.d;
            if (nqVar.c) {
                if (!nqVar.d) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    nqVar.a = bundle2;
                    nqVar.d = true;
                    return;
                }
                dld.b("SavedStateRegistry was already restored.");
                return;
            }
            dld.b("You must call performAttach() before calling performRestore(Bundle).");
            return;
        }
        wf6 wf6Var = m.b;
        throw new IllegalStateException(("performRestore cannot be called when owner is " + wf6Var).toString());
    }

    public final void h(Bundle bundle) {
        nq nqVar = (nq) this.d;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) nqVar.a;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        gaa gaaVar = (gaa) nqVar.f;
        eaa eaaVar = new eaa(gaaVar);
        gaaVar.c.put(eaaVar, Boolean.FALSE);
        while (eaaVar.hasNext()) {
            Map.Entry entry = (Map.Entry) eaaVar.next();
            bundle2.putBundle((String) entry.getKey(), ((pba) entry.getValue()).c());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public final void i(CharSequence charSequence, boolean z) {
        boolean z2;
        is4 is4Var = (is4) this.c;
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z3 = !isEmpty;
        if (!isEmpty) {
            if (z && this.b && !qo6.a0) {
                z2 = true;
            } else {
                z2 = false;
            }
            is4Var.t(charSequence, z2, true);
        }
        if (this.b != z3) {
            this.b = z3;
            if (!z) {
                ((go) this.d).g(z3, true);
            }
        }
        is4Var.invalidateSelf();
    }

    public final synchronized al6 j() {
        return (al6) this.c;
    }

    public final byte[] k() {
        qkf qkfVar;
        t68 t68Var;
        swf swfVar;
        t68 t68Var2;
        ouf oufVar;
        t68 t68Var3;
        switch (this.a) {
            case 13:
                ihh ihhVar = ihh.h;
                ira iraVar = (ira) this.c;
                ((j4h) this.d).h = false;
                j4h j4hVar = (j4h) this.d;
                j4hVar.f = Boolean.FALSE;
                iraVar.b = new v4h(j4hVar);
                try {
                    bbh.A4();
                    bug bugVar = new bug(iraVar);
                    ge9 ge9Var = new ge9((byte) 1);
                    ihhVar.I(ge9Var);
                    HashMap hashMap = new HashMap(ge9Var.b);
                    HashMap hashMap2 = new HashMap(ge9Var.c);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        qkfVar = new qkf(byteArrayOutputStream, hashMap, hashMap2);
                        t68Var = (t68) hashMap.get(bug.class);
                    } catch (IOException unused) {
                    }
                    if (t68Var != null) {
                        t68Var.a(bugVar, qkfVar);
                        return byteArrayOutputStream.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(bug.class)));
                } catch (UnsupportedEncodingException e) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
                }
            case 14:
                yhg yhgVar = yhg.n;
                dr drVar = (dr) this.c;
                ((j4h) this.d).h = false;
                j4h j4hVar2 = (j4h) this.d;
                j4hVar2.f = Boolean.FALSE;
                drVar.a = new xch(j4hVar2);
                try {
                    ihh.V3();
                    j5h j5hVar = new j5h(drVar);
                    ge9 ge9Var2 = new ge9((byte) 3);
                    yhgVar.c(ge9Var2);
                    HashMap hashMap3 = new HashMap(ge9Var2.b);
                    HashMap hashMap4 = new HashMap(ge9Var2.c);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        swfVar = new swf(byteArrayOutputStream2, hashMap3, hashMap4);
                        t68Var2 = (t68) hashMap3.get(j5h.class);
                    } catch (IOException unused2) {
                    }
                    if (t68Var2 != null) {
                        t68Var2.a(j5hVar, swfVar);
                        return byteArrayOutputStream2.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(j5h.class)));
                } catch (UnsupportedEncodingException e2) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e2);
                }
            default:
                sr5 sr5Var = sr5.x;
                r1e r1eVar = (r1e) this.c;
                ((j4h) this.d).h = false;
                j4h j4hVar3 = (j4h) this.d;
                j4hVar3.f = Boolean.FALSE;
                r1eVar.b = new toh(j4hVar3);
                try {
                    vqh.e();
                    lhh lhhVar = new lhh(r1eVar);
                    ge9 ge9Var3 = new ge9((byte) 2);
                    sr5Var.c(ge9Var3);
                    HashMap hashMap5 = new HashMap(ge9Var3.b);
                    HashMap hashMap6 = new HashMap(ge9Var3.c);
                    ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                    try {
                        oufVar = new ouf(byteArrayOutputStream3, hashMap5, hashMap6);
                        t68Var3 = (t68) hashMap5.get(lhh.class);
                    } catch (IOException unused3) {
                    }
                    if (t68Var3 != null) {
                        t68Var3.a(lhhVar, oufVar);
                        return byteArrayOutputStream3.toByteArray();
                    }
                    throw new RuntimeException("No encoder for ".concat(String.valueOf(lhh.class)));
                } catch (UnsupportedEncodingException e3) {
                    throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e3);
                }
        }
    }

    @Override
    public final int l() {
        int i;
        int i2;
        int l = ((et1) this.c).l();
        boolean z = this.b;
        float f = ChatActivityEnterView.s9;
        int alpha = Color.alpha(l);
        if (z) {
            i = 227;
        } else {
            i = 232;
        }
        int p = gr2.p(l, Math.max(alpha, i));
        if (z) {
            i2 = -394624370;
        } else {
            i2 = -253104912;
        }
        return gr2.f(((s) this.d).O2.getAlpha(), p, i2);
    }

    @Override
    public final int m0() {
        int m0 = ((et1) this.c).m0();
        if (Color.alpha(m0) != 0) {
            return m0;
        }
        if (this.b) {
            return 536870911;
        }
        return 1308622847;
    }

    @Override
    public final float o1() {
        return Math.max(1.0f, an.O(0.5f));
    }

    @Override
    public final int p1() {
        return 0;
    }

    @Override
    public final int z0() {
        if (this.b) {
            return 620756991;
        }
        return 385875968;
    }

    public rz(aj4 aj4Var, al6 al6Var) {
        this.a = (byte) 12;
        this.d = aj4Var;
        this.b = true;
        this.c = al6Var;
    }

    public rz(c6b c6bVar, Object obj, byte b) {
        this.a = b;
        this.d = c6bVar;
        this.c = obj;
    }

    public rz(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = obj2;
        this.b = z;
    }

    public rz(dr drVar, int i) {
        this.a = (byte) 14;
        this.d = new Object();
        this.c = drVar;
        ihh.V3();
        this.b = i;
    }

    public rz(ira iraVar, int i) {
        this.a = (byte) 13;
        this.d = new Object();
        this.c = iraVar;
        bbh.A4();
        this.b = i;
    }

    public rz(r1e r1eVar, int i) {
        this.a = (byte) 16;
        this.d = new Object();
        this.c = r1eVar;
        vqh.e();
        this.b = i;
    }

    public rz() {
        this.a = (byte) 4;
    }

    public rz(qba qbaVar) {
        this.a = (byte) 8;
        this.c = qbaVar;
        this.d = new nq();
    }

    public rz(View view, float f) {
        this.a = (byte) 2;
        is4 is4Var = new is4(view, (byte) 0);
        this.c = is4Var;
        is4Var.w(f);
        d93 d93Var = d93.h;
        is4Var.m(0.3f, 420L, 6.0f, d93Var);
        is4Var.B = 0.2f;
        is4Var.K = true;
        is4Var.N = an.M(4000.0f);
        is4Var.L = true;
        go goVar = new go(view, 0L, 220L, d93Var);
        this.d = goVar;
        goVar.f(true, 0.0f);
    }

    public rz(yu2 yu2Var, ru2 ru2Var) {
        this.a = (byte) 3;
        this.c = new Object();
        this.d = new ArrayList();
    }

    public rz(String str) {
        this.a = (byte) 11;
        this.c = str;
        this.d = null;
        this.b = false;
    }

    public rz(qz qzVar, qz qzVar2) {
        this.a = (byte) 0;
        this.c = qzVar;
        this.d = qzVar2;
        this.b = true;
    }

    public rz(byte[] bArr) {
        this.a = (byte) 11;
        Objects.requireNonNull(bArr);
        this.d = bArr;
        this.c = null;
        this.b = true;
    }

    public rz(ux1 ux1Var, bp0 bp0Var) {
        this.a = (byte) 1;
        this.c = ux1Var;
        this.d = bp0Var;
    }

    public rz(bue bueVar) {
        this.a = (byte) 10;
        this.d = bueVar;
        this.c = new int[2];
    }
}
