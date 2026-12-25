package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Build;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.Serializable;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Random;
import java.util.TimeZone;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class bh0 implements y0d {
    public int a;
    public boolean b;
    public final Object c;
    public final Serializable d;
    public final Object e;
    public Object f;

    public bh0(String str, String str2) {
        boolean z;
        int glCreateProgram = GLES20.glCreateProgram();
        this.a = glCreateProgram;
        i1e.d();
        a(glCreateProgram, 35633, str);
        a(glCreateProgram, 35632, str2);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 1) {
            z = true;
        } else {
            z = false;
        }
        i1e.e("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(glCreateProgram), z);
        GLES20.glUseProgram(glCreateProgram);
        this.e = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35721, iArr2, 0);
        this.c = new m95[iArr2[0]];
        for (int i = 0; i < iArr2[0]; i++) {
            int i2 = this.a;
            int[] iArr3 = new int[1];
            GLES20.glGetProgramiv(i2, 35722, iArr3, 0);
            int i3 = iArr3[0];
            byte[] bArr = new byte[i3];
            GLES20.glGetActiveAttrib(i2, i, i3, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    break;
                } else if (bArr[i4] == 0) {
                    i3 = i4;
                    break;
                } else {
                    i4++;
                }
            }
            String str3 = new String(bArr, 0, i3);
            m95 m95Var = new m95(str3, GLES20.glGetAttribLocation(i2, str3));
            ((m95[]) this.c)[i] = m95Var;
            ((HashMap) this.e).put(str3, m95Var);
        }
        this.f = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.a, 35718, iArr4, 0);
        this.d = new n95[iArr4[0]];
        for (int i5 = 0; i5 < iArr4[0]; i5++) {
            int i6 = this.a;
            int[] iArr5 = new int[1];
            GLES20.glGetProgramiv(i6, 35719, iArr5, 0);
            int[] iArr6 = new int[1];
            int i7 = iArr5[0];
            byte[] bArr2 = new byte[i7];
            GLES20.glGetActiveUniform(i6, i5, i7, new int[1], 0, new int[1], 0, iArr6, 0, bArr2, 0);
            int i8 = 0;
            while (true) {
                if (i8 >= i7) {
                    break;
                } else if (bArr2[i8] == 0) {
                    i7 = i8;
                    break;
                } else {
                    i8++;
                }
            }
            String str4 = new String(bArr2, 0, i7);
            n95 n95Var = new n95(str4, GLES20.glGetUniformLocation(i6, str4), iArr6[0]);
            ((n95[]) this.d)[i5] = n95Var;
            ((HashMap) this.f).put(str4, n95Var);
        }
        i1e.d();
    }

    public static void a(int i, int i2, String str) {
        int glCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        boolean z = false;
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] == 1) {
            z = true;
        }
        i1e.e(GLES20.glGetShaderInfoLog(glCreateShader) + ", source: \n" + str, z);
        GLES20.glAttachShader(i, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        i1e.d();
    }

    public final void b() {
        m95[] m95VarArr;
        n95[] n95VarArr;
        int i;
        for (m95 m95Var : (m95[]) this.c) {
            FloatBuffer floatBuffer = m95Var.b;
            tjf.l(floatBuffer, "call setBuffer before bind");
            GLES20.glBindBuffer(34962, 0);
            GLES20.glVertexAttribPointer(m95Var.a, (int) m95Var.c, 5126, false, 0, (Buffer) floatBuffer);
            GLES20.glEnableVertexAttribArray(m95Var.a);
            i1e.d();
        }
        for (n95 n95Var : (n95[]) this.d) {
            boolean z = this.b;
            int[] iArr = n95Var.d;
            float[] fArr = n95Var.c;
            int i2 = n95Var.a;
            int i3 = n95Var.b;
            if (i3 != 5124) {
                if (i3 != 5126) {
                    if (i3 != 35815 && i3 != 36198) {
                        switch (i3) {
                            case 35664:
                                GLES20.glUniform2fv(i2, 1, fArr, 0);
                                i1e.d();
                                break;
                            case 35665:
                                GLES20.glUniform3fv(i2, 1, fArr, 0);
                                i1e.d();
                                break;
                            case 35666:
                                GLES20.glUniform4fv(i2, 1, fArr, 0);
                                i1e.d();
                                break;
                            case 35667:
                                GLES20.glUniform2iv(i2, 1, iArr, 0);
                                i1e.d();
                                break;
                            case 35668:
                                GLES20.glUniform3iv(i2, 1, iArr, 0);
                                i1e.d();
                                break;
                            case 35669:
                                GLES20.glUniform4iv(i2, 1, iArr, 0);
                                i1e.d();
                                break;
                            default:
                                switch (i3) {
                                    case 35675:
                                        GLES20.glUniformMatrix3fv(i2, 1, false, fArr, 0);
                                        i1e.d();
                                        break;
                                    case 35676:
                                        GLES20.glUniformMatrix4fv(i2, 1, false, fArr, 0);
                                        i1e.d();
                                        break;
                                    default:
                                        switch (i3) {
                                            case 35678:
                                            case 35679:
                                                break;
                                            default:
                                                qac.g(bxb.i(i3, "Unexpected uniform type: "));
                                                return;
                                        }
                                }
                        }
                    }
                    if (n95Var.e != 0) {
                        GLES20.glActiveTexture((n95Var.f ? 1 : 0) + 33984);
                        i1e.d();
                        int i4 = 9729;
                        switch (i3) {
                            case 35678:
                                i = 3553;
                                break;
                            case 35679:
                                i = 32879;
                                break;
                            case 35815:
                            case 36198:
                                if (z) {
                                    i4 = 9728;
                                }
                                i = 36197;
                                break;
                            default:
                                qac.g(bxb.i(i3, "Unexpected sampler type: "));
                                return;
                        }
                        i1e.b(i, n95Var.e, i4);
                        if (i3 == 35678) {
                            if (n95Var.g == 9987) {
                                GLES20.glGenerateMipmap(3553);
                                i1e.d();
                            }
                            GLES20.glTexParameteri(3553, 10241, n95Var.g);
                            i1e.d();
                        }
                        GLES20.glUniform1i(i2, n95Var.f ? 1 : 0);
                        i1e.d();
                    } else {
                        qac.g("No call to setSamplerTexId() before bind.");
                        return;
                    }
                } else {
                    GLES20.glUniform1fv(i2, 1, fArr, 0);
                    i1e.d();
                }
            } else {
                GLES20.glUniform1iv(i2, 1, iArr, 0);
                i1e.d();
            }
        }
    }

    public final void c() {
        if (Build.VERSION.SDK_INT == 28) {
            return;
        }
        GLES20.glDeleteProgram(this.a);
        i1e.d();
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh0.d():void");
    }

    public final Object e() {
        ArrayList arrayList = (ArrayList) this.d;
        if (((ArrayList) this.c).isEmpty()) {
            return null;
        }
        Object obj = this.f;
        if (this.a >= arrayList.size()) {
            if (this.b) {
                Collections.shuffle(arrayList, (Random) this.e);
                this.a = 0;
            } else {
                this.a = 0;
            }
        }
        int i = this.a;
        this.a = i + 1;
        this.f = arrayList.get(i);
        return obj;
    }

    public final void f(String str, float[] fArr) {
        m95 m95Var = (m95) ((HashMap) this.e).get(str);
        m95Var.getClass();
        m95Var.b = (FloatBuffer) ByteBuffer.allocateDirect(fArr.length << 2).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr).flip();
        m95Var.c = (byte) 4;
    }

    public final void g(String str, float f) {
        n95 n95Var = (n95) ((HashMap) this.f).get(str);
        n95Var.getClass();
        n95Var.c[0] = f;
    }

    public final void h(String str, float[] fArr) {
        n95 n95Var = (n95) ((HashMap) this.f).get(str);
        n95Var.getClass();
        System.arraycopy(fArr, 0, n95Var.c, 0, fArr.length);
    }

    public final void i(int i, String str) {
        n95 n95Var = (n95) ((HashMap) this.f).get(str);
        n95Var.getClass();
        n95Var.d[0] = i;
    }

    public final void j(int i, int i2, String str) {
        n95 n95Var = (n95) ((HashMap) this.f).get(str);
        n95Var.getClass();
        n95Var.e = i;
        n95Var.f = i2;
    }

    @Override
    public final void onError(a1d a1dVar, Exception exc) {
        rk4.g(exc, true);
    }

    @Override
    public final void onRenderedFirstFrame() {
        MediaController mediaController = (MediaController) this.f;
        ConcurrentHashMap concurrentHashMap = MediaController.N1;
        mediaController.E();
        iz izVar = mediaController.P0;
        if (izVar != null && !izVar.d) {
            mediaController.Q0 = true;
            izVar.setDrawingReady(true);
            mediaController.R0.setTag(1);
        }
        if (mediaController.I0 != null && hq.w()) {
            mediaController.I0.s0(true);
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        int i2 = this.a;
        MediaController mediaController = (MediaController) this.f;
        if (i2 != mediaController.q0) {
            return;
        }
        mediaController.F0((qh7) this.c, (int[]) this.d, this.b, z, i);
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (((MediaController) this.f).I0 == null || !PhotoViewer.D0() || PhotoViewer.r0().V2 == null) {
            return false;
        }
        PhotoViewer.r0().W2 = surfaceTexture;
        return true;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2;
        MediaController mediaController = (MediaController) this.f;
        if (((k4a) this.e) == null && i2 != 0) {
            f2 = (i * f) / i2;
        } else {
            f2 = 1.0f;
        }
        mediaController.S0 = f2;
        iz izVar = mediaController.P0;
        if (izVar != null) {
            izVar.a(f2, 0);
        }
    }

    @Override
    public final void onSeekFinished(pl plVar) {
    }

    @Override
    public final void onSeekStarted(pl plVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void onRenderedFirstFrame(pl plVar) {
    }

    public bh0(ArrayList arrayList) {
        this.b = true;
        ArrayList arrayList2 = new ArrayList(arrayList == null ? new ArrayList() : arrayList);
        this.c = arrayList2;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        this.d = arrayList3;
        this.a = 0;
        Random random = new Random();
        this.e = random;
        Collections.shuffle(arrayList3, random);
        this.a = 0;
        e();
    }

    public bh0(Context context, int i, int i2) {
        this(swc.U(context, i), swc.U(context, i2));
    }

    public bh0(pn2 pn2Var, byte[] bArr) {
        this.f = pn2Var;
        this.a = pn2Var.e;
        this.c = pn2Var.d;
        this.d = pn2Var.f;
        ?? obj = new Object();
        obj.a = 0L;
        obj.b = 0L;
        obj.c = 0;
        if (d4f.a == null) {
            synchronized (qwe.a) {
                if (d4f.a == null) {
                    d4f.a = new d4f[0];
                }
            }
        }
        obj.d = d4f.a;
        byte[] bArr2 = obe.b;
        obj.e = bArr2;
        obj.f = bArr2;
        obj.h = "";
        obj.n = "";
        obj.r = "";
        obj.s = 180000L;
        obj.w = bArr2;
        obj.x = "";
        obj.y = obe.a;
        obj.H = false;
        this.e = obj;
        this.b = false;
        obj.H = vwd.a(pn2Var.a);
        pn2Var.h.getClass();
        obj.a = System.currentTimeMillis();
        pn2Var.h.getClass();
        obj.b = SystemClock.elapsedRealtime();
        obj.s = TimeZone.getDefault().getOffset(obj.a) / 1000;
        obj.f = bArr;
    }

    public bh0(MediaController mediaController, int i, qh7 qh7Var, int[] iArr, boolean z, k4a k4aVar) {
        this.f = mediaController;
        this.a = i;
        this.c = qh7Var;
        this.d = iArr;
        this.b = z;
        this.e = k4aVar;
    }
}
