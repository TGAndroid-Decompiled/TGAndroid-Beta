package defpackage;

import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.text.Spanned;
import android.view.Surface;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;
public final class ghb implements Runnable {
    public final byte a;
    public final Object b;

    public ghb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        int i;
        kz3[] kz3VarArr;
        nn[] nnVarArr;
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
                v61 v61Var = (v61) this.b;
                if (v61Var != null) {
                    v61Var.setLoading(false);
                    return;
                }
                return;
            case 1:
                ((zhb) ((dba) this.b).n).fullScroll(130);
                return;
            case 2:
                wjb wjbVar = (wjb) this.b;
                wjbVar.b0.onTouchEvent(nm.S());
                wjbVar.a0.x0(nm.S());
                return;
            case 3:
                xjb xjbVar = (xjb) ((jz4) this.b).r0;
                xjbVar.u(true);
                xjbVar.E0.setCameraThumb(xjbVar.z());
                return;
            case 4:
                cjb cjbVar = (cjb) this.b;
                xjb xjbVar2 = cjbVar.f0;
                if (!xjbVar2.U1 && !xjbVar2.T1 && xjbVar2.F0 != null && xjbVar2.j0 == 0 && xjbVar2.q1 != null) {
                    if (cjbVar.isFrontface()) {
                        i = 2131744163;
                    } else {
                        i = 2131744162;
                    }
                    String M0 = ki6.M0(i, null);
                    ym5 ym5Var = xjbVar2.q1;
                    ym5Var.h = ym5.a(M0, ym5Var.getTextPaint());
                    xjbVar2.q1.v(M0);
                    xjbVar2.q1.y();
                    gj7.g1().edit().putInt("storysvddualhint", gj7.g1().getInt("storysvddualhint", 0) + 1).apply();
                    return;
                }
                return;
            case 5:
                ((cg0) this.b).setVisibility(8);
                return;
            case 6:
                qkb qkbVar = ((zjb) this.b).b;
                try {
                    ekb ekbVar = qkbVar.s;
                    if (ekbVar != null) {
                        if (qkbVar.b) {
                            nm.F2(ekbVar);
                        } else {
                            qkbVar.n.removeView(ekbVar);
                        }
                        qkbVar.s = null;
                        qkbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                ((ekb) this.b).m0.O(true);
                return;
            case 8:
                enb enbVar = (enb) this.b;
                int i4 = enbVar.a;
                enbVar.L = null;
                cnb cnbVar = enbVar.c;
                if (cnbVar != null && cnbVar.getEditField() != null && enbVar.c.getFieldText() != null) {
                    if (enbVar.c.a()) {
                        enbVar.s = false;
                        j1b j1bVar = enbVar.d;
                        if (j1bVar != null) {
                            j1bVar.invalidate();
                            return;
                        }
                        return;
                    }
                    int selectionStart = enbVar.c.getEditField().getSelectionStart();
                    int selectionEnd = enbVar.c.getEditField().getSelectionEnd();
                    if (selectionStart != selectionEnd) {
                        enbVar.s = false;
                        j1b j1bVar2 = enbVar.d;
                        if (j1bVar2 != null) {
                            j1bVar2.invalidate();
                            return;
                        }
                        return;
                    }
                    CharSequence fieldText = enbVar.c.getFieldText();
                    boolean z = fieldText instanceof Spanned;
                    if (z) {
                        kz3VarArr = (kz3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, kz3.class);
                    } else {
                        kz3VarArr = null;
                    }
                    if (kz3VarArr != null && kz3VarArr.length > 0 && fna.D && b6f.h(i4).p()) {
                        kz3 kz3Var = kz3VarArr[kz3VarArr.length - 1];
                        if (kz3Var != null) {
                            Spanned spanned = (Spanned) fieldText;
                            int spanStart = spanned.getSpanStart(kz3Var);
                            int spanEnd = spanned.getSpanEnd(kz3Var);
                            if (selectionStart == spanEnd) {
                                String substring = fieldText.toString().substring(spanStart, spanEnd);
                                enbVar.s = true;
                                enbVar.b();
                                enbVar.c0 = kz3Var;
                                enbVar.f0 = null;
                                enbVar.e0 = null;
                                String str = enbVar.N;
                                if (str != null && enbVar.M == 2 && str.equals(substring) && !enbVar.y && (arrayList2 = enbVar.x) != null && !arrayList2.isEmpty()) {
                                    enbVar.w = false;
                                    enbVar.b();
                                    j1b j1bVar3 = enbVar.d;
                                    if (j1bVar3 != null) {
                                        j1bVar3.setVisibility(0);
                                        enbVar.d.invalidate();
                                    }
                                } else {
                                    int i5 = enbVar.O + 1;
                                    enbVar.O = i5;
                                    Runnable runnable = enbVar.Q;
                                    if (runnable != null) {
                                        nm.r(runnable);
                                    }
                                    enbVar.Q = new wz8(enbVar, substring, i5, (byte) 27);
                                    ArrayList arrayList3 = enbVar.x;
                                    if (arrayList3 != null && !arrayList3.isEmpty()) {
                                        enbVar.Q.run();
                                    } else {
                                        nm.i3(enbVar.Q, 600L);
                                    }
                                }
                                j1b j1bVar4 = enbVar.d;
                                if (j1bVar4 != null) {
                                    j1bVar4.invalidate();
                                    return;
                                }
                                return;
                            }
                        }
                    } else {
                        if (z) {
                            nnVarArr = (nn[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, nn.class);
                        } else {
                            nnVarArr = null;
                        }
                        if ((nnVarArr == null || nnVarArr.length == 0) && selectionEnd < 52) {
                            enbVar.s = true;
                            enbVar.b();
                            enbVar.c0 = null;
                            String substring2 = fieldText.toString().substring(0, selectionEnd);
                            String str2 = enbVar.N;
                            if (str2 != null && enbVar.M == 1 && str2.equals(substring2) && !enbVar.y && (arrayList = enbVar.x) != null && !arrayList.isEmpty()) {
                                enbVar.w = false;
                                enbVar.b();
                                enbVar.d.setVisibility(0);
                                enbVar.d0 = nm.M(10.0f);
                                enbVar.d.invalidate();
                            } else {
                                int i6 = enbVar.O + 1;
                                enbVar.O = i6;
                                long currentTimeMillis = System.currentTimeMillis();
                                if (enbVar.P != null && Math.abs(currentTimeMillis - enbVar.R) <= 360) {
                                    enbVar.R = currentTimeMillis;
                                    H0 = enbVar.P;
                                } else {
                                    enbVar.R = currentTimeMillis;
                                    H0 = nm.H0();
                                }
                                String[] strArr = H0;
                                String[] strArr2 = enbVar.P;
                                if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                    sy6.e0(i4).P(strArr, false);
                                }
                                enbVar.P = strArr;
                                Runnable runnable2 = enbVar.Q;
                                if (runnable2 != null) {
                                    nm.r(runnable2);
                                    enbVar.Q = null;
                                }
                                enbVar.Q = new yma(enbVar, strArr, substring2, i6, (byte) 10);
                                ArrayList arrayList4 = enbVar.x;
                                if (arrayList4 != null && !arrayList4.isEmpty()) {
                                    enbVar.Q.run();
                                } else {
                                    nm.i3(enbVar.Q, 600L);
                                }
                            }
                            j1b j1bVar5 = enbVar.d;
                            if (j1bVar5 != null) {
                                j1bVar5.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                    Runnable runnable3 = enbVar.Q;
                    if (runnable3 != null) {
                        nm.r(runnable3);
                        enbVar.Q = null;
                    }
                    enbVar.s = false;
                    j1b j1bVar6 = enbVar.d;
                    if (j1bVar6 != null) {
                        j1bVar6.invalidate();
                        return;
                    }
                    return;
                }
                enbVar.s = false;
                enbVar.w = true;
                j1b j1bVar7 = enbVar.d;
                if (j1bVar7 != null) {
                    j1bVar7.invalidate();
                    return;
                }
                return;
            case 9:
                qob qobVar = (qob) this.b;
                qobVar.O = null;
                qobVar.b();
                return;
            case 10:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) this.b);
                return;
            case 11:
                ade adeVar = (ade) this.b;
                msa msaVar = adeVar.Y;
                if (msaVar != null && adeVar.e0 != -1) {
                    msaVar.a();
                    return;
                }
                return;
            case 12:
                dfe dfeVar = (dfe) this.b;
                w37 w37Var = dfeVar.b;
                int i7 = b6f.w0;
                dfeVar.c = i7;
                dfeVar.d = nm.e1(gj7.w1(i7).c4, "auto_lastSelectedDialog", 0L);
                dfeVar.e = false;
                dfeVar.f = false;
                dfeVar.g.clear();
                dfeVar.h.b();
                dfeVar.i.b();
                dfeVar.j.b();
                dfeVar.k.b();
                dfeVar.l.b();
                try {
                    w37Var.l0(null);
                    ((j37) w37Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 13:
                yv7.f(((dfe) ((eq7) this.b).h).c).k(153, 0);
                return;
            case 14:
                nm.J3(((tge) this.b).v0);
                return;
            case 15:
                ohe oheVar = (ohe) this.b;
                oheVar.C.invalidate();
                oheVar.R();
                return;
            case 16:
                ((ohe) ((kx3) this.b).c).R();
                return;
            case 17:
                ((qhe) this.b).a();
                return;
            case 18:
                cie cieVar = (cie) this.b;
                cieVar.S = true;
                cieVar.P.onFirstFrameRendered();
                return;
            case 19:
                ArrayList arrayList5 = ((gie) this.b).a;
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    ((View) arrayList5.get(i8)).setVisibility(8);
                    if (arrayList5.get(i8) instanceof od2) {
                        ((od2) arrayList5.get(i8)).z3(false, false);
                        ((od2) arrayList5.get(i8)).B3(false, false, false);
                    }
                }
                return;
            case 20:
                Drawable drawable = (Drawable) this.b;
                aje.d = null;
                aje.M();
                if (!aje.b) {
                    aje.i(drawable);
                    aje.g(drawable);
                }
                yv7.e().k(286, new Object[0]);
                return;
            case 21:
                ule uleVar = (ule) this.b;
                uleVar.H = -1;
                while (true) {
                    od2[] od2VarArr = uleVar.r;
                    if (i3 < od2VarArr.length) {
                        od2 od2Var = od2VarArr[i3];
                        if (od2Var != null) {
                            od2Var.invalidate();
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
            case 22:
                bme bmeVar = (bme) this.b;
                bmeVar.N = null;
                bmeVar.L.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(h63.f).start();
                return;
            case 23:
                ((ene) this.b).b();
                return;
            case 24:
                ine ineVar = (ine) this.b;
                try {
                    int round = Math.round((((float) (ineVar.h * ineVar.g.getInteger("sample-rate"))) / ineVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(ineVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(ineVar.g, (Surface) null, (MediaCrypto) null, 0);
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
                                int readSampleData = ineVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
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
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, ineVar.f.getSampleTime(), 0);
                                    ineVar.f.advance();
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
                                                    if (i15 >= sArr.length || i14 >= ineVar.b) {
                                                        nm.h3(new ame(ineVar, sArr, i15, (byte) 1));
                                                        i10 = i14;
                                                        sArr = new short[sArr.length];
                                                    }
                                                    if (i14 >= ineVar.d.length) {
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
                            synchronized (ineVar.i) {
                                if (!ineVar.j) {
                                    if (!z2 && i17 < ineVar.b) {
                                        i9 = i17;
                                    }
                                }
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        ineVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 25:
                kne kneVar = (kne) this.b;
                one oneVar = kneVar.c;
                if (oneVar != null) {
                    long j2 = oneVar.a;
                    if (j2 > 0) {
                        kneVar.e = j2;
                        kneVar.l.w();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                nse nseVar = (nse) this.b;
                ViewPropertyAnimator duration = nseVar.animate().alpha(0.0f).setListener(new jxa(nseVar, (byte) 17)).setDuration(300L);
                nseVar.b = duration;
                duration.start();
                return;
            case 27:
                dte dteVar = (dte) this.b;
                d8f d8fVar = dteVar.b;
                if (d8fVar != null) {
                    d8fVar.a(Long.valueOf(dteVar.a.u));
                    return;
                }
                return;
            case 28:
                ((yte) this.b).J.r.f();
                return;
            default:
                ((gue) this.b).b.L0();
                return;
        }
    }
}
