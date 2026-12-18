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
import java.util.Set;
import org.telegram.tgnet.TLParseException;
public final class stb implements Runnable {
    public final byte a;
    public final Object b;

    public stb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        j14[] j14VarArr;
        cn[] cnVarArr;
        String[] G0;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        long j;
        MediaCodec.BufferInfo bufferInfo;
        short s;
        boolean z3;
        int i3 = -1;
        int i4 = 8;
        boolean z4 = true;
        int i5 = 0;
        switch (this.a) {
            case 0:
                kub kubVar = ((ttb) this.b).b;
                try {
                    ytb ytbVar = kubVar.s;
                    if (ytbVar != null) {
                        if (kubVar.b) {
                            cm.E2(ytbVar);
                        } else {
                            kubVar.n.removeView(ytbVar);
                        }
                        kubVar.s = null;
                        kubVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                ((ytb) this.b).m0.O(true);
                return;
            case 2:
                gxb gxbVar = (gxb) this.b;
                int i6 = gxbVar.a;
                gxbVar.L = null;
                exb exbVar = gxbVar.c;
                if (exbVar != null && exbVar.getEditField() != null && gxbVar.c.getFieldText() != null) {
                    if (gxbVar.c.a()) {
                        gxbVar.s = false;
                        ylb ylbVar = gxbVar.d;
                        if (ylbVar != null) {
                            ylbVar.invalidate();
                            return;
                        }
                        return;
                    }
                    int selectionStart = gxbVar.c.getEditField().getSelectionStart();
                    int selectionEnd = gxbVar.c.getEditField().getSelectionEnd();
                    if (selectionStart != selectionEnd) {
                        gxbVar.s = false;
                        ylb ylbVar2 = gxbVar.d;
                        if (ylbVar2 != null) {
                            ylbVar2.invalidate();
                            return;
                        }
                        return;
                    }
                    CharSequence fieldText = gxbVar.c.getFieldText();
                    boolean z5 = fieldText instanceof Spanned;
                    if (z5) {
                        j14VarArr = (j14[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, j14.class);
                    } else {
                        j14VarArr = null;
                    }
                    if (j14VarArr != null && j14VarArr.length > 0 && hwa.E && ztc.h(i6).p()) {
                        j14 j14Var = j14VarArr[j14VarArr.length - 1];
                        if (j14Var != null) {
                            Spanned spanned = (Spanned) fieldText;
                            int spanStart = spanned.getSpanStart(j14Var);
                            int spanEnd = spanned.getSpanEnd(j14Var);
                            if (selectionStart == spanEnd) {
                                String substring = fieldText.toString().substring(spanStart, spanEnd);
                                gxbVar.s = true;
                                gxbVar.b();
                                gxbVar.c0 = j14Var;
                                gxbVar.f0 = null;
                                gxbVar.e0 = null;
                                String str = gxbVar.N;
                                if (str != null && gxbVar.M == 2 && str.equals(substring) && !gxbVar.y && (arrayList2 = gxbVar.x) != null && !arrayList2.isEmpty()) {
                                    gxbVar.w = false;
                                    gxbVar.b();
                                    ylb ylbVar3 = gxbVar.d;
                                    if (ylbVar3 != null) {
                                        ylbVar3.setVisibility(0);
                                        gxbVar.d.invalidate();
                                    }
                                } else {
                                    int i7 = gxbVar.O + 1;
                                    gxbVar.O = i7;
                                    Runnable runnable = gxbVar.Q;
                                    if (runnable != null) {
                                        cm.r(runnable);
                                    }
                                    gxbVar.Q = new e59(gxbVar, substring, i7, (byte) 26);
                                    ArrayList arrayList3 = gxbVar.x;
                                    if (arrayList3 != null && !arrayList3.isEmpty()) {
                                        gxbVar.Q.run();
                                    } else {
                                        cm.g3(gxbVar.Q, 600L);
                                    }
                                }
                                ylb ylbVar4 = gxbVar.d;
                                if (ylbVar4 != null) {
                                    ylbVar4.invalidate();
                                    return;
                                }
                                return;
                            }
                        }
                    } else {
                        if (z5) {
                            cnVarArr = (cn[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, cn.class);
                        } else {
                            cnVarArr = null;
                        }
                        if ((cnVarArr == null || cnVarArr.length == 0) && selectionEnd < 52) {
                            gxbVar.s = true;
                            gxbVar.b();
                            gxbVar.c0 = null;
                            String substring2 = fieldText.toString().substring(0, selectionEnd);
                            String str2 = gxbVar.N;
                            if (str2 != null && gxbVar.M == 1 && str2.equals(substring2) && !gxbVar.y && (arrayList = gxbVar.x) != null && !arrayList.isEmpty()) {
                                gxbVar.w = false;
                                gxbVar.b();
                                gxbVar.d.setVisibility(0);
                                gxbVar.d0 = cm.M(10.0f);
                                gxbVar.d.invalidate();
                            } else {
                                int i8 = gxbVar.O + 1;
                                gxbVar.O = i8;
                                long currentTimeMillis = System.currentTimeMillis();
                                if (gxbVar.P != null && Math.abs(currentTimeMillis - gxbVar.R) <= 360) {
                                    gxbVar.R = currentTimeMillis;
                                    G0 = gxbVar.P;
                                } else {
                                    gxbVar.R = currentTimeMillis;
                                    G0 = cm.G0();
                                }
                                String[] strArr = gxbVar.P;
                                if (strArr == null || !Arrays.equals(G0, strArr)) {
                                    l47.d0(i6).O(G0, false);
                                }
                                gxbVar.P = G0;
                                Runnable runnable2 = gxbVar.Q;
                                if (runnable2 != null) {
                                    cm.r(runnable2);
                                    gxbVar.Q = null;
                                }
                                gxbVar.Q = new qta(gxbVar, G0, substring2, i8, (byte) 11);
                                ArrayList arrayList4 = gxbVar.x;
                                if (arrayList4 != null && !arrayList4.isEmpty()) {
                                    gxbVar.Q.run();
                                } else {
                                    cm.g3(gxbVar.Q, 600L);
                                }
                            }
                            ylb ylbVar5 = gxbVar.d;
                            if (ylbVar5 != null) {
                                ylbVar5.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                    Runnable runnable3 = gxbVar.Q;
                    if (runnable3 != null) {
                        cm.r(runnable3);
                        gxbVar.Q = null;
                    }
                    gxbVar.s = false;
                    ylb ylbVar6 = gxbVar.d;
                    if (ylbVar6 != null) {
                        ylbVar6.invalidate();
                        return;
                    }
                    return;
                }
                gxbVar.s = false;
                gxbVar.w = true;
                ylb ylbVar7 = gxbVar.d;
                if (ylbVar7 != null) {
                    ylbVar7.invalidate();
                    return;
                }
                return;
            case 3:
                tyb tybVar = (tyb) this.b;
                tybVar.O = null;
                tybVar.b();
                return;
            case 4:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) this.b);
                return;
            case 5:
                c0c c0cVar = (c0c) this.b;
                e2b e2bVar = c0cVar.Y;
                if (e2bVar != null && c0cVar.e0 != -1) {
                    e2bVar.a();
                    return;
                }
                return;
            case 6:
                k2c k2cVar = (k2c) this.b;
                p97 p97Var = k2cVar.b;
                int i9 = ztc.w0;
                k2cVar.c = i9;
                k2cVar.d = cm.d1(ep7.s1(i9).c4, "auto_lastSelectedDialog", 0L);
                k2cVar.e = false;
                k2cVar.f = false;
                k2cVar.g.clear();
                k2cVar.h.b();
                k2cVar.i.b();
                k2cVar.j.b();
                k2cVar.k.b();
                k2cVar.l.b();
                try {
                    p97Var.v0(null);
                    ((c97) p97Var.b).a.setQueueTitle(null);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 7:
                v18.f(((j2c) this.b).g.c).k(153, 0);
                return;
            case 8:
                cm.H3(((b4c) this.b).v0);
                return;
            case 9:
                w4c w4cVar = (w4c) this.b;
                w4cVar.C.invalidate();
                w4cVar.R();
                return;
            case 10:
                ((w4c) ((iz3) this.b).c).R();
                return;
            case 11:
                ((y4c) this.b).a();
                return;
            case 12:
                k5c k5cVar = (k5c) this.b;
                k5cVar.S = true;
                k5cVar.P.onFirstFrameRendered();
                return;
            case 13:
                ArrayList arrayList5 = ((o5c) this.b).a;
                for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                    ((View) arrayList5.get(i10)).setVisibility(8);
                    if (arrayList5.get(i10) instanceof bf2) {
                        ((bf2) arrayList5.get(i10)).q3(false, false);
                        ((bf2) arrayList5.get(i10)).s3(false, false, false);
                    }
                }
                return;
            case 14:
                Drawable drawable = (Drawable) this.b;
                j6c.d = null;
                j6c.L();
                if (!j6c.b) {
                    j6c.i(drawable);
                    j6c.g(drawable);
                }
                v18.e().k(282, new Object[0]);
                return;
            case 15:
                k9c k9cVar = (k9c) this.b;
                k9cVar.H = -1;
                while (true) {
                    bf2[] bf2VarArr = k9cVar.r;
                    if (i5 < bf2VarArr.length) {
                        bf2 bf2Var = bf2VarArr[i5];
                        if (bf2Var != null) {
                            bf2Var.invalidate();
                        }
                        i5++;
                    } else {
                        return;
                    }
                }
            case 16:
                q9c q9cVar = (q9c) this.b;
                q9cVar.N = null;
                q9cVar.L.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).setInterpolator(i83.f).start();
                return;
            case 17:
                yac yacVar = (yac) this.b;
                try {
                    int round = Math.round((((float) (yacVar.h * yacVar.g.getInteger("sample-rate"))) / yacVar.b) / 5.0f);
                    MediaCodec createDecoderByType = MediaCodec.createDecoderByType(yacVar.g.getString("mime"));
                    if (createDecoderByType != null) {
                        createDecoderByType.configure(yacVar.g, (Surface) null, (MediaCrypto) null, 0);
                        createDecoderByType.start();
                        createDecoderByType.getInputBuffers();
                        createDecoderByType.getOutputBuffers();
                        short[] sArr = new short[32];
                        int i11 = -1;
                        boolean z6 = false;
                        int i12 = 0;
                        int i13 = 0;
                        int i14 = 0;
                        short s2 = 0;
                        while (true) {
                            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                            int dequeueInputBuffer = createDecoderByType.dequeueInputBuffer(2500L);
                            if (dequeueInputBuffer >= 0) {
                                int readSampleData = yacVar.f.readSampleData(createDecoderByType.getInputBuffer(dequeueInputBuffer), 0);
                                if (readSampleData < 0) {
                                    i = i4;
                                    i2 = i12;
                                    j = 2500;
                                    try {
                                        createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
                                        z = z4;
                                        bufferInfo = bufferInfo2;
                                        z6 = z;
                                    } catch (Exception e) {
                                        e = e;
                                        z2 = z4;
                                        pj4.g(e, z2);
                                        return;
                                    }
                                } else {
                                    i = i4;
                                    i2 = i12;
                                    j = 2500;
                                    z = z4;
                                    bufferInfo = bufferInfo2;
                                    createDecoderByType.queueInputBuffer(dequeueInputBuffer, 0, readSampleData, yacVar.f.getSampleTime(), 0);
                                    yacVar.f.advance();
                                }
                            } else {
                                i = i4;
                                i2 = i12;
                                z = z4;
                                j = 2500;
                                bufferInfo = bufferInfo2;
                            }
                            if (i11 >= 0) {
                                try {
                                    createDecoderByType.getOutputBuffer(i11).position(0);
                                } catch (Exception e2) {
                                    e = e2;
                                    z2 = z;
                                    pj4.g(e, z2);
                                    return;
                                }
                            }
                            i11 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                            int i15 = i2;
                            while (true) {
                                if (i11 != i3 && !z6) {
                                    if (i11 >= 0) {
                                        ByteBuffer outputBuffer = createDecoderByType.getOutputBuffer(i11);
                                        if (outputBuffer != null && bufferInfo.size > 0) {
                                            int i16 = i14;
                                            while (outputBuffer.remaining() > 0) {
                                                short s3 = (short) (((outputBuffer.get() & 255) << 8) | (outputBuffer.get() & 255));
                                                if (i16 >= round) {
                                                    sArr[i15 - i13] = s2;
                                                    i15++;
                                                    int i17 = i15 - i13;
                                                    if (i17 >= sArr.length || i15 >= yacVar.b) {
                                                        cm.f3(new xac(yacVar, sArr, i17, (byte) 0));
                                                        i13 = i15;
                                                        sArr = new short[sArr.length];
                                                    }
                                                    if (i15 >= yacVar.d.length) {
                                                        i14 = 0;
                                                        s2 = 0;
                                                    } else {
                                                        s = 0;
                                                        i16 = 0;
                                                    }
                                                } else {
                                                    s = s2;
                                                }
                                                if (s < s3) {
                                                    s2 = s3;
                                                } else {
                                                    s2 = s;
                                                }
                                                i16++;
                                                int i18 = i;
                                                if (outputBuffer.remaining() >= i18) {
                                                    outputBuffer.position(outputBuffer.position() + i18);
                                                    i = 8;
                                                } else {
                                                    i14 = i16;
                                                }
                                            }
                                            i14 = i16;
                                        }
                                        createDecoderByType.releaseOutputBuffer(i11, false);
                                        if ((bufferInfo.flags & 4) != 0) {
                                            z6 = z;
                                        }
                                    } else if (i11 == -3) {
                                        createDecoderByType.getOutputBuffers();
                                    }
                                    i11 = createDecoderByType.dequeueOutputBuffer(bufferInfo, j);
                                    i3 = -1;
                                    i = 8;
                                }
                            }
                            i12 = i15;
                            synchronized (yacVar.i) {
                                if (!yacVar.j) {
                                    if (!z6 && i12 < yacVar.b) {
                                        z4 = z;
                                        i3 = -1;
                                        i4 = 8;
                                    }
                                }
                            }
                        }
                        createDecoderByType.stop();
                        createDecoderByType.release();
                        yacVar.f.release();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = z4;
                }
                break;
            case 18:
                abc abcVar = (abc) this.b;
                dbc dbcVar = abcVar.c;
                if (dbcVar != null) {
                    long j2 = dbcVar.a;
                    if (j2 > 0) {
                        abcVar.e = j2;
                        abcVar.l.q();
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ((dbc) this.b).c();
                return;
            case 20:
                egc egcVar = (egc) this.b;
                ViewPropertyAnimator duration = egcVar.animate().alpha(0.0f).setListener(new ckb(egcVar, (byte) 13)).setDuration(300L);
                egcVar.b = duration;
                duration.start();
                return;
            case 21:
                ugc ugcVar = (ugc) this.b;
                yvc yvcVar = ugcVar.b;
                if (yvcVar != null) {
                    yvcVar.a(Long.valueOf(ugcVar.a.u));
                    return;
                }
                return;
            case 22:
                ((phc) this.b).J.r.f();
                return;
            case 23:
                ((xhc) this.b).b.L0();
                return;
            case 24:
                ekc ekcVar = (ekc) ((tsa) this.b).c;
                if (ekcVar.i()) {
                    ekcVar.j();
                    return;
                }
                return;
            case 25:
                ((elc) this.b).i();
                return;
            case 26:
                ((HandlerThread) this.b).quitSafely();
                return;
            case 27:
                ((anc) this.b).c.setVisibility(8);
                return;
            case 28:
                ((au1) this.b).c.presentFragment(new au9());
                return;
            default:
                boc bocVar = (boc) this.b;
                ep7 ep7Var = bocVar.n;
                String string = ep7Var.d4.getString("translating_dialog_languages2", null);
                if (string != null) {
                    for (String str3 : string.split(";")) {
                        String[] split = str3.split("=");
                        if (split.length >= 2) {
                            long parseLong = Long.parseLong(split[0]);
                            String[] split2 = split[1].split(">");
                            if (split2.length == 2) {
                                String str4 = split2[0];
                                String str5 = split2[1];
                                if (str5.length() > 0 && str5.charAt(str5.length() - 1) == '!') {
                                    str5 = xv2.n(1, 0, str5);
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if ("null".equals(str4)) {
                                    str4 = null;
                                }
                                if ("null".equals(str5)) {
                                    str5 = null;
                                }
                                if (str4 != null) {
                                    bocVar.e.put(Long.valueOf(parseLong), str4);
                                    if (!bocVar.w(str4)) {
                                        bocVar.a.put(parseLong, Boolean.valueOf(!z3));
                                        bocVar.b.add(Long.valueOf(parseLong));
                                    }
                                    if (str5 != null) {
                                        bocVar.d.put(Long.valueOf(parseLong), str5);
                                    }
                                }
                            }
                        }
                    }
                    Set<String> stringSet = ep7Var.d4.getStringSet("hidden_translation_at", null);
                    if (stringSet != null) {
                        for (String str6 : stringSet) {
                            try {
                                bocVar.h.add(Long.valueOf(Long.parseLong(str6)));
                            } catch (Exception e4) {
                                pj4.g(e4, true);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
