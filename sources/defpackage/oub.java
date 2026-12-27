package defpackage;

import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.os.HandlerThread;
import android.text.Spanned;
import android.view.Surface;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;
public final class oub implements Runnable {
    public final byte a;
    public final Object b;

    public oub(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        int i;
        m24[] m24VarArr;
        ao[] aoVarArr;
        String[] H0;
        ArrayList arrayList;
        ArrayList arrayList2;
        long j;
        MediaCodec.BufferInfo bufferInfo;
        int i2;
        short s;
        int i3 = 0;
        switch (this.a) {
            case 0:
                lvb lvbVar = (lvb) ((k35) this.b).r0;
                lvbVar.u(true);
                lvbVar.E0.setCameraThumb(lvbVar.z());
                return;
            case 1:
                rub rubVar = (rub) this.b;
                lvb lvbVar2 = rubVar.f0;
                if (!lvbVar2.U1 && !lvbVar2.T1 && lvbVar2.F0 != null && lvbVar2.j0 == 0 && lvbVar2.q1 != null) {
                    if (rubVar.isFrontface()) {
                        i = 2131744163;
                    } else {
                        i = 2131744162;
                    }
                    String M0 = qo6.M0(i, null);
                    ns5 ns5Var = lvbVar2.q1;
                    ns5Var.h = ns5.a(M0, ns5Var.getTextPaint());
                    lvbVar2.q1.v(M0);
                    lvbVar2.q1.y();
                    kq7.g1().edit().putInt("storysvddualhint", kq7.g1().getInt("storysvddualhint", 0) + 1).apply();
                    return;
                }
                return;
            case 2:
                ((vg0) this.b).setVisibility(8);
                return;
            case 3:
                ewb ewbVar = ((nvb) this.b).b;
                try {
                    svb svbVar = ewbVar.s;
                    if (svbVar != null) {
                        if (ewbVar.b) {
                            an.F2(svbVar);
                        } else {
                            ewbVar.n.removeView(svbVar);
                        }
                        ewbVar.s = null;
                        ewbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 4:
                ((svb) this.b).m0.O(true);
                return;
            case 5:
                czb czbVar = (czb) this.b;
                int i4 = czbVar.a;
                czbVar.L = null;
                azb azbVar = czbVar.c;
                if (azbVar != null && azbVar.getEditField() != null && czbVar.c.getFieldText() != null) {
                    if (czbVar.c.a()) {
                        czbVar.s = false;
                        asb asbVar = czbVar.d;
                        if (asbVar != null) {
                            asbVar.invalidate();
                            return;
                        }
                        return;
                    }
                    int selectionStart = czbVar.c.getEditField().getSelectionStart();
                    int selectionEnd = czbVar.c.getEditField().getSelectionEnd();
                    if (selectionStart != selectionEnd) {
                        czbVar.s = false;
                        asb asbVar2 = czbVar.d;
                        if (asbVar2 != null) {
                            asbVar2.invalidate();
                            return;
                        }
                        return;
                    }
                    CharSequence fieldText = czbVar.c.getFieldText();
                    boolean z = fieldText instanceof Spanned;
                    if (z) {
                        m24VarArr = (m24[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, m24.class);
                    } else {
                        m24VarArr = null;
                    }
                    if (m24VarArr != null && m24VarArr.length > 0 && pxa.D && mfe.h(i4).p()) {
                        m24 m24Var = m24VarArr[m24VarArr.length - 1];
                        if (m24Var != null) {
                            Spanned spanned = (Spanned) fieldText;
                            int spanStart = spanned.getSpanStart(m24Var);
                            int spanEnd = spanned.getSpanEnd(m24Var);
                            if (selectionStart == spanEnd) {
                                String substring = fieldText.toString().substring(spanStart, spanEnd);
                                czbVar.s = true;
                                czbVar.b();
                                czbVar.c0 = m24Var;
                                czbVar.f0 = null;
                                czbVar.e0 = null;
                                String str = czbVar.N;
                                if (str != null && czbVar.M == 2 && str.equals(substring) && !czbVar.y && (arrayList2 = czbVar.x) != null && !arrayList2.isEmpty()) {
                                    czbVar.w = false;
                                    czbVar.b();
                                    asb asbVar3 = czbVar.d;
                                    if (asbVar3 != null) {
                                        asbVar3.setVisibility(0);
                                        czbVar.d.invalidate();
                                    }
                                } else {
                                    int i5 = czbVar.O + 1;
                                    czbVar.O = i5;
                                    Runnable runnable = czbVar.Q;
                                    if (runnable != null) {
                                        an.r(runnable);
                                    }
                                    czbVar.Q = new p89(czbVar, substring, i5, (byte) 27);
                                    ArrayList arrayList3 = czbVar.x;
                                    if (arrayList3 != null && !arrayList3.isEmpty()) {
                                        czbVar.Q.run();
                                    } else {
                                        an.i3(czbVar.Q, 600L);
                                    }
                                }
                                asb asbVar4 = czbVar.d;
                                if (asbVar4 != null) {
                                    asbVar4.invalidate();
                                    return;
                                }
                                return;
                            }
                        }
                    } else {
                        if (z) {
                            aoVarArr = (ao[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, ao.class);
                        } else {
                            aoVarArr = null;
                        }
                        if ((aoVarArr == null || aoVarArr.length == 0) && selectionEnd < 52) {
                            czbVar.s = true;
                            czbVar.b();
                            czbVar.c0 = null;
                            String substring2 = fieldText.toString().substring(0, selectionEnd);
                            String str2 = czbVar.N;
                            if (str2 != null && czbVar.M == 1 && str2.equals(substring2) && !czbVar.y && (arrayList = czbVar.x) != null && !arrayList.isEmpty()) {
                                czbVar.w = false;
                                czbVar.b();
                                czbVar.d.setVisibility(0);
                                czbVar.d0 = an.M(10.0f);
                                czbVar.d.invalidate();
                            } else {
                                int i6 = czbVar.O + 1;
                                czbVar.O = i6;
                                long currentTimeMillis = System.currentTimeMillis();
                                if (czbVar.P != null && Math.abs(currentTimeMillis - czbVar.R) <= 360) {
                                    czbVar.R = currentTimeMillis;
                                    H0 = czbVar.P;
                                } else {
                                    czbVar.R = currentTimeMillis;
                                    H0 = an.H0();
                                }
                                String[] strArr = H0;
                                String[] strArr2 = czbVar.P;
                                if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                    q57.e0(i4).P(strArr, false);
                                }
                                czbVar.P = strArr;
                                Runnable runnable2 = czbVar.Q;
                                if (runnable2 != null) {
                                    an.r(runnable2);
                                    czbVar.Q = null;
                                }
                                czbVar.Q = new ixa(czbVar, strArr, substring2, i6, (byte) 10);
                                ArrayList arrayList4 = czbVar.x;
                                if (arrayList4 != null && !arrayList4.isEmpty()) {
                                    czbVar.Q.run();
                                } else {
                                    an.i3(czbVar.Q, 600L);
                                }
                            }
                            asb asbVar5 = czbVar.d;
                            if (asbVar5 != null) {
                                asbVar5.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                    Runnable runnable3 = czbVar.Q;
                    if (runnable3 != null) {
                        an.r(runnable3);
                        czbVar.Q = null;
                    }
                    czbVar.s = false;
                    asb asbVar6 = czbVar.d;
                    if (asbVar6 != null) {
                        asbVar6.invalidate();
                        return;
                    }
                    return;
                }
                czbVar.s = false;
                czbVar.w = true;
                asb asbVar7 = czbVar.d;
                if (asbVar7 != null) {
                    asbVar7.invalidate();
                    return;
                }
                return;
            case 6:
                o0c o0cVar = (o0c) this.b;
                o0cVar.O = null;
                o0cVar.b();
                return;
            case 7:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) this.b);
                return;
            case 8:
                ild ildVar = (ild) this.b;
                k3b k3bVar = ildVar.Y;
                if (k3bVar != null && ildVar.e0 != -1) {
                    k3bVar.a();
                    return;
                }
                return;
            case 9:
                qnd qndVar = (qnd) this.b;
                ta7 ta7Var = qndVar.b;
                int i7 = mfe.w0;
                qndVar.c = i7;
                qndVar.d = an.e1(kq7.w1(i7).c4, "auto_lastSelectedDialog", 0L);
                qndVar.e = false;
                qndVar.f = false;
                qndVar.g.clear();
                qndVar.h.b();
                qndVar.i.b();
                qndVar.j.b();
                qndVar.k.b();
                qndVar.l.b();
                try {
                    ta7Var.v0(null);
                    ((ga7) ta7Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 10:
                e38.f(((pnd) this.b).g.c).k(153, 0);
                return;
            case 11:
                an.J3(((hpd) this.b).v0);
                return;
            case 12:
                cqd cqdVar = (cqd) this.b;
                cqdVar.C.invalidate();
                cqdVar.R();
                return;
            case 13:
                ((cqd) ((l04) this.b).c).R();
                return;
            case 14:
                ((eqd) this.b).a();
                return;
            case 15:
                qqd qqdVar = (qqd) this.b;
                qqdVar.S = true;
                qqdVar.P.onFirstFrameRendered();
                return;
            case 16:
                ArrayList arrayList5 = ((uqd) this.b).a;
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    ((View) arrayList5.get(i8)).setVisibility(8);
                    if (arrayList5.get(i8) instanceof wf2) {
                        ((wf2) arrayList5.get(i8)).z3(false, false);
                        ((wf2) arrayList5.get(i8)).B3(false, false, false);
                    }
                }
                return;
            case 17:
                Drawable drawable = (Drawable) this.b;
                ord.d = null;
                ord.M();
                if (!ord.b) {
                    ord.i(drawable);
                    ord.g(drawable);
                }
                e38.e().k(286, new Object[0]);
                return;
            case 18:
                oud oudVar = (oud) this.b;
                oudVar.H = -1;
                while (true) {
                    wf2[] wf2VarArr = oudVar.r;
                    if (i3 < wf2VarArr.length) {
                        wf2 wf2Var = wf2VarArr[i3];
                        if (wf2Var != null) {
                            wf2Var.invalidate();
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
            case 19:
                wud wudVar = (wud) this.b;
                wudVar.N = null;
                wudVar.L.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(d93.f).start();
                return;
            case 20:
                ((cwd) this.b).b();
                return;
            case 21:
                gwd gwdVar = (gwd) this.b;
                try {
                    int round = Math.round((((float) (gwdVar.h * gwdVar.g.getInteger("sample-rate"))) / gwdVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(gwdVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(gwdVar.g, (Surface) null, (MediaCrypto) null, 0);
                        createDecoderByType.start();
                        createDecoderByType.getInputBuffers();
                        createDecoderByType.getOutputBuffers();
                        short[] sArr = new short[32];
                        boolean z2 = false;
                        int i9 = 0;
                        int i10 = 0;
                        int i11 = 0;
                        short s2 = 0;
                        int i12 = -1;
                        while (true) {
                            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                            int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(2500L);
                            if (dequeueInputBuffer >= 0) {
                                int readSampleData = gwdVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                                if (readSampleData < 0) {
                                    j = 2500;
                                    i2 = 8;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                    bufferInfo = bufferInfo2;
                                    z2 = true;
                                } else {
                                    j = 2500;
                                    i2 = 8;
                                    bufferInfo = bufferInfo2;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, gwdVar.f.getSampleTime(), 0);
                                    gwdVar.f.advance();
                                }
                            } else {
                                j = 2500;
                                bufferInfo = bufferInfo2;
                                i2 = 8;
                            }
                            if (i12 >= 0) {
                                createDecoderByType.getOutputBuffer(i12).position(0);
                            }
                            i12 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                            while (true) {
                                if (i12 != -1 && !z2) {
                                    if (i12 >= 0) {
                                        ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(i12);
                                        if (outputBuffer != null && bufferInfo.size > 0) {
                                            int i13 = i11;
                                            while (outputBuffer.remaining() > 0) {
                                                short s3 = (short) (((outputBuffer.get() & 255) << 8) | (outputBuffer.get() & 255));
                                                if (i13 >= round) {
                                                    sArr[i9 - i10] = s2;
                                                    int i14 = i9 + 1;
                                                    int i15 = i14 - i10;
                                                    if (i15 >= sArr.length || i14 >= gwdVar.b) {
                                                        an.h3(new uud(gwdVar, sArr, i15, (byte) 1));
                                                        i10 = i14;
                                                        sArr = new short[sArr.length];
                                                    }
                                                    if (i14 >= gwdVar.d.length) {
                                                        i11 = 0;
                                                        s2 = 0;
                                                        i9 = i14;
                                                    } else {
                                                        s = 0;
                                                        i9 = i14;
                                                        i13 = 0;
                                                    }
                                                } else {
                                                    s = s2;
                                                }
                                                if (s < s3) {
                                                    s2 = s3;
                                                } else {
                                                    s2 = s;
                                                }
                                                i13++;
                                                int i16 = i2;
                                                if (outputBuffer.remaining() >= i16) {
                                                    outputBuffer.position(outputBuffer.position() + i16);
                                                    i2 = 8;
                                                } else {
                                                    i11 = i13;
                                                }
                                            }
                                            i11 = i13;
                                        }
                                        createDecoderByType.releaseOutputBuffer(i12, false);
                                        if ((bufferInfo.flags & 4) != 0) {
                                            z2 = true;
                                        }
                                    } else if (i12 == -3) {
                                        createDecoderByType.getOutputBuffers();
                                    }
                                    i12 = createDecoderByType.dequeueOutputBuffer(bufferInfo, 2500L);
                                    i2 = 8;
                                }
                            }
                            int i17 = i9;
                            synchronized (gwdVar.i) {
                                if (!gwdVar.j) {
                                    if (!z2 && i17 < gwdVar.b) {
                                        i9 = i17;
                                    }
                                }
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        gwdVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 22:
                iwd iwdVar = (iwd) this.b;
                mwd mwdVar = iwdVar.c;
                if (mwdVar != null) {
                    long j2 = mwdVar.a;
                    if (j2 > 0) {
                        iwdVar.e = j2;
                        iwdVar.l.w();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                n1e n1eVar = (n1e) this.b;
                ViewPropertyAnimator duration = n1eVar.animate().alpha(0.0f).setListener(new wcb(n1eVar, (byte) 16)).setDuration(300L);
                n1eVar.b = duration;
                duration.start();
                return;
            case 24:
                e2e e2eVar = (e2e) this.b;
                qhe qheVar = e2eVar.b;
                if (qheVar != null) {
                    qheVar.a(Long.valueOf(e2eVar.a.u));
                    return;
                }
                return;
            case 25:
                ((y2e) this.b).J.r.f();
                return;
            case 26:
                ((g3e) this.b).b.L0();
                return;
            case 27:
                m5e m5eVar = (m5e) ((sza) this.b).c;
                if (m5eVar.i()) {
                    m5eVar.j();
                    return;
                }
                return;
            case 28:
                ((m6e) this.b).i();
                return;
            default:
                ((HandlerThread) this.b).quitSafely();
                return;
        }
    }
}
