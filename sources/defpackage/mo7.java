package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Trace;
import android.view.Surface;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedList;
import java.util.List;
public class mo7 implements zz2, Continuation, xfc, zhd, im0, SuccessContinuation, c2b, y40, s43, fu6 {
    public final byte a;
    public static final mo7 b = new mo7((byte) 1);
    public static final mo7 c = new mo7((byte) 2);
    public static final mo7 d = new mo7((byte) 3);
    public static final mo7 e = new mo7((byte) 4);
    public static final mo7 f = new mo7((byte) 5);
    public static final mo7 h = new mo7((byte) 6);
    public static final mo7 n = new mo7((byte) 7);
    public static final mo7 r = new mo7((byte) 8);
    public static final mo7 s = new mo7((byte) 9);
    public static final mo7 w = new mo7((byte) 10);
    public static final mo7 x = new mo7((byte) 11);
    public static final mo7 y = new mo7((byte) 12);
    public static final mo7 E = new mo7((byte) 13);

    public mo7(byte b2) {
        this.a = b2;
    }

    public static MediaCodec a(eq eqVar) {
        String str = ((ku6) eqVar.a).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    @Override
    public final int H0() {
        return 0;
    }

    @Override
    public final int P0() {
        return 0;
    }

    @Override
    public final int P1() {
        return 0;
    }

    @Override
    public final float S0() {
        return -1.0f;
    }

    @Override
    public final float T0() {
        return -1.0f;
    }

    @Override
    public final Object apply(Object obj) {
        switch (this.a) {
            case 11:
                return (byte[]) obj;
            default:
                return (byte[]) obj;
        }
    }

    @Override
    public final gu6 b(eq eqVar) {
        int i;
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = a(eqVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) eqVar.d;
            if (surface == null && ((ku6) eqVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i = 8;
            } else {
                i = 0;
            }
            mediaCodec.configure((MediaFormat) eqVar.b, surface, (MediaCrypto) eqVar.e, i);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new htb(mediaCodec, (qp6) eqVar.f);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e2;
        }
    }

    public boolean c(CharSequence charSequence) {
        return false;
    }

    @Override
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            vi6.i("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final StackTraceElement[] l(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override
    public final al0 p(String str, kg0 kg0Var, EnumMap enumMap) {
        Charset charset;
        int i;
        int i2;
        Charset charset2;
        int i3;
        boolean z;
        int i4;
        int i5;
        int i6;
        int i7;
        zk0 zk0Var;
        boolean z2;
        int i8;
        int i9;
        zk0 b2;
        int i10;
        int i11;
        int i12;
        int i13;
        byte b3;
        int i14;
        boolean z3;
        int length;
        yxa yxaVar;
        h64 h64Var = h64.b;
        al0 al0Var = null;
        if (enumMap.containsKey(h64Var)) {
            charset = Charset.forName(enumMap.get(h64Var).toString());
        } else {
            charset = null;
        }
        h64 h64Var2 = h64.a;
        if (enumMap.containsKey(h64Var2)) {
            i = Integer.parseInt(enumMap.get(h64Var2).toString());
        } else {
            i = 33;
        }
        h64 h64Var3 = h64.n;
        byte b4 = 0;
        if (enumMap.containsKey(h64Var3)) {
            i2 = Integer.parseInt(enumMap.get(h64Var3).toString());
        } else {
            i2 = 0;
        }
        if (kg0Var == kg0.a) {
            if (charset != null) {
                charset2 = charset;
            } else {
                charset2 = StandardCharsets.ISO_8859_1;
            }
            byte[] bytes = str.getBytes(charset2);
            zbb zbbVar = zbb.f;
            int i15 = 4;
            int i16 = 2;
            byte b5 = 46;
            int i17 = 3;
            if (charset != null) {
                sl1 a = sl1.a(charset);
                if (a != null) {
                    int i18 = a.a[0];
                    z6c z6cVar = zbbVar.e(4, 0).b;
                    if (i18 < 0) {
                        z6cVar.getClass();
                        yxaVar = new yxa(z6cVar, 0, 3);
                        length = 3;
                    } else if (i18 <= 999999) {
                        byte[] bytes2 = Integer.toString(i18).getBytes(StandardCharsets.ISO_8859_1);
                        int length2 = bytes2.length;
                        z6cVar.getClass();
                        yxa yxaVar2 = new yxa(z6cVar, length2, 3);
                        int length3 = bytes2.length;
                        int i19 = 0;
                        while (i19 < length3) {
                            i19++;
                            yxaVar2 = new yxa(yxaVar2, bytes2[i19] - 46, 4);
                        }
                        length = (bytes2.length << 2) + 3;
                        yxaVar = yxaVar2;
                    } else {
                        vi6.i("ECI code must be between 0 and 999999");
                        return null;
                    }
                    zbbVar = new zbb(yxaVar, zbbVar.a, 0, zbbVar.d + length);
                } else {
                    vi6.h(charset, "No ECI code for character set ");
                    return null;
                }
            }
            List<zbb> singletonList = Collections.singletonList(zbbVar);
            int i20 = 0;
            while (true) {
                boolean z4 = true;
                i3 = 32;
                if (i20 >= bytes.length) {
                    break;
                }
                int i21 = i20 + 1;
                al0 al0Var2 = al0Var;
                if (i21 < bytes.length) {
                    b3 = bytes[i21];
                } else {
                    b3 = b4;
                }
                byte b6 = bytes[i20];
                if (b6 != 13) {
                    if (b6 != 44) {
                        if (b6 != b5) {
                            if (b6 == 58 && b3 == 32) {
                                i14 = 5;
                            }
                            i14 = 0;
                        } else {
                            if (b3 == 32) {
                                i14 = 3;
                            }
                            i14 = 0;
                        }
                    } else {
                        if (b3 == 32) {
                            i14 = i15;
                        }
                        i14 = 0;
                    }
                } else {
                    if (b3 == 10) {
                        i14 = i16;
                    }
                    i14 = 0;
                }
                if (i14 > 0) {
                    LinkedList linkedList = new LinkedList();
                    for (zbb zbbVar2 : singletonList) {
                        zbb b7 = zbbVar2.b(i20);
                        linkedList.add(b7.d(i15, i14));
                        if (zbbVar2.a != i15) {
                            linkedList.add(b7.e(i15, i14));
                        }
                        if (i14 == 3 || i14 == i15) {
                            linkedList.add(b7.d(i16, 16 - i14).d(i16, 1));
                        }
                        if (zbbVar2.c > 0) {
                            linkedList.add(zbbVar2.a(i20).a(i21));
                        }
                    }
                    singletonList = ym5.a(linkedList);
                    i20 = i21;
                } else {
                    LinkedList linkedList2 = new LinkedList();
                    for (zbb zbbVar3 : singletonList) {
                        char c2 = (char) (bytes[i20] & 255);
                        int[][] iArr = ym5.c;
                        int i22 = zbbVar3.a;
                        if (iArr[i22][c2] > 0) {
                            z3 = z4;
                        } else {
                            z3 = false;
                        }
                        al0 al0Var3 = al0Var2;
                        int i23 = 0;
                        while (i23 <= i15) {
                            boolean z5 = z4;
                            int i24 = iArr[i23][c2];
                            zbb zbbVar4 = al0Var3;
                            if (i24 > 0) {
                                if (al0Var3 == null) {
                                    zbbVar4 = zbbVar3.b(i20);
                                }
                                zbb zbbVar5 = zbbVar4;
                                if (!z3 || i23 == i22 || i23 == i16) {
                                    linkedList2.add(zbbVar5.d(i23, i24));
                                }
                                if (!z3 && ym5.d[i22][i23] >= 0) {
                                    linkedList2.add(zbbVar5.e(i23, i24));
                                }
                                al0Var3 = zbbVar5;
                            }
                            i23++;
                            z4 = z5;
                            i15 = 4;
                            i16 = 2;
                            al0Var3 = al0Var3;
                        }
                        boolean z6 = z4;
                        if (zbbVar3.c > 0 || iArr[i22][c2] == 0) {
                            linkedList2.add(zbbVar3.a(i20));
                        }
                        z4 = z6;
                        i15 = 4;
                        i16 = 2;
                    }
                    singletonList = ym5.a(linkedList2);
                }
                i20++;
                i15 = 4;
                b4 = 0;
                i16 = 2;
                b5 = 46;
                al0Var = al0Var2;
            }
            al0 al0Var4 = al0Var;
            zbb zbbVar6 = (zbb) Collections.min(singletonList, new y17((byte) 8));
            zbbVar6.getClass();
            ArrayList arrayList = new ArrayList();
            for (z6c z6cVar2 = zbbVar6.b(bytes.length).b; z6cVar2 != null; z6cVar2 = z6cVar2.a) {
                arrayList.add(z6cVar2);
            }
            zk0 zk0Var2 = new zk0();
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((z6c) arrayList.get(size)).a(zk0Var2, bytes);
            }
            int i25 = zk0Var2.b;
            int i26 = 11;
            int y2 = j47.y(i25, i, 100, 11);
            int i27 = i25 + y2;
            int[] iArr2 = yrd.a;
            if (i2 != 0) {
                if (i2 < 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i8 = Math.abs(i2);
                if (z2) {
                    i3 = 4;
                }
                if (i8 <= i3) {
                    if (z2) {
                        i13 = 88;
                    } else {
                        i13 = 112;
                    }
                    i9 = (i13 + (i8 << 4)) * i8;
                    i7 = iArr2[i8];
                    int i28 = i9 - (i9 % i7);
                    zk0Var = yrd.c(zk0Var2, i7);
                    int i29 = zk0Var.b;
                    if (y2 + i29 <= i28) {
                        if (z2 && i29 > (i7 << 6)) {
                            vi6.i("Data to large for user specified layer");
                            return al0Var4;
                        }
                    } else {
                        vi6.i("Data to large for user specified layer");
                        return al0Var4;
                    }
                } else {
                    vi6.i(ho4.n(i2, "Illegal value ", " for layers"));
                    return al0Var4;
                }
            } else {
                zk0 zk0Var3 = al0Var4;
                int i30 = 0;
                int i31 = 0;
                while (i30 <= 32) {
                    if (i30 <= i17) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i4 = i30 + 1;
                        i5 = 88;
                    } else {
                        i4 = i30;
                        i5 = 112;
                    }
                    int i32 = (i5 + (i4 << 4)) * i4;
                    if (i27 > i32) {
                        i6 = i31;
                    } else {
                        if (zk0Var3 != 0 && i31 == iArr2[i4]) {
                            i6 = i31;
                            zk0Var3 = zk0Var3;
                        } else {
                            i6 = iArr2[i4];
                            zk0Var3 = yrd.c(zk0Var2, i6);
                        }
                        int i33 = i32 - (i32 % i6);
                        if ((!z || zk0Var3.b <= (i6 << 6)) && zk0Var3.b + y2 <= i33) {
                            i7 = i6;
                            zk0Var = zk0Var3;
                            z2 = z;
                            i8 = i4;
                            i9 = i32;
                        }
                    }
                    i30++;
                    i17 = 3;
                    i31 = i6;
                    zk0Var3 = zk0Var3;
                }
                vi6.i("Data too large for an Aztec code");
                return al0Var4;
            }
            zk0 b8 = yrd.b(zk0Var, i9, i7);
            int i34 = zk0Var.b / i7;
            zk0 zk0Var4 = new zk0();
            if (z2) {
                zk0Var4.b(i8 - 1, 2);
                zk0Var4.b(i34 - 1, 6);
                b2 = yrd.b(zk0Var4, 28, 4);
            } else {
                zk0Var4.b(i8 - 1, 5);
                zk0Var4.b(i34 - 1, 11);
                b2 = yrd.b(zk0Var4, 40, 4);
                i26 = 14;
            }
            int i35 = i26 + (i8 << 2);
            int[] iArr3 = new int[i35];
            if (z2) {
                for (int i36 = 0; i36 < i35; i36++) {
                    iArr3[i36] = i36;
                }
                i10 = i35;
            } else {
                int i37 = i35 / 2;
                i10 = i35 + 1 + (((i37 - 1) / 15) << 1);
                int i38 = i10 / 2;
                for (int i39 = 0; i39 < i37; i39++) {
                    iArr3[(i37 - i39) - 1] = (i38 - i11) - 1;
                    iArr3[i37 + i39] = (i39 / 15) + i39 + i38 + 1;
                }
            }
            al0 al0Var5 = new al0(i10, i10);
            int i40 = 0;
            for (int i41 = 0; i41 < i8; i41++) {
                int i42 = (i8 - i41) << 2;
                if (z2) {
                    i12 = 9;
                } else {
                    i12 = 12;
                }
                int i43 = i42 + i12;
                for (int i44 = 0; i44 < i43; i44++) {
                    int i45 = i44 << 1;
                    for (int i46 = 0; i46 < 2; i46++) {
                        if (b8.d(i40 + i45 + i46)) {
                            int i47 = i41 << 1;
                            al0Var5.c(iArr3[i47 + i46], iArr3[i47 + i44]);
                        }
                        if (b8.d((i43 << 1) + i40 + i45 + i46)) {
                            int i48 = i41 << 1;
                            al0Var5.c(iArr3[i48 + i44], iArr3[((i35 - 1) - i48) - i46]);
                        }
                        if (b8.d((i43 << 2) + i40 + i45 + i46)) {
                            int i49 = (i35 - 1) - (i41 << 1);
                            al0Var5.c(iArr3[i49 - i46], iArr3[i49 - i44]);
                        }
                        if (b8.d((i43 * 6) + i40 + i45 + i46)) {
                            int i50 = i41 << 1;
                            al0Var5.c(iArr3[((i35 - 1) - i50) - i44], iArr3[i50 + i46]);
                        }
                    }
                }
                i40 += i43 << 3;
            }
            int i51 = i10 / 2;
            int i52 = 0;
            if (z2) {
                while (i52 < 7) {
                    int i53 = (i51 - 3) + i52;
                    if (b2.d(i52)) {
                        al0Var5.c(i53, i51 - 5);
                    }
                    if (b2.d(i52 + 7)) {
                        al0Var5.c(i51 + 5, i53);
                    }
                    if (b2.d(20 - i52)) {
                        al0Var5.c(i53, i51 + 5);
                    }
                    if (b2.d(27 - i52)) {
                        al0Var5.c(i51 - 5, i53);
                    }
                    i52++;
                }
            } else {
                while (i52 < 10) {
                    int i54 = (i52 / 5) + (i51 - 5) + i52;
                    if (b2.d(i52)) {
                        al0Var5.c(i54, i51 - 7);
                    }
                    if (b2.d(i52 + 10)) {
                        al0Var5.c(i51 + 7, i54);
                    }
                    if (b2.d(29 - i52)) {
                        al0Var5.c(i54, i51 + 7);
                    }
                    if (b2.d(39 - i52)) {
                        al0Var5.c(i51 - 7, i54);
                    }
                    i52++;
                }
            }
            if (z2) {
                yrd.a(al0Var5, i51, 5);
            } else {
                yrd.a(al0Var5, i51, 7);
                int i55 = 0;
                int i56 = 0;
                while (i55 < (i35 / 2) - 1) {
                    for (int i57 = i51 & 1; i57 < i10; i57 += 2) {
                        int i58 = i51 - i56;
                        al0Var5.c(i58, i57);
                        int i59 = i51 + i56;
                        al0Var5.c(i59, i57);
                        al0Var5.c(i57, i58);
                        al0Var5.c(i57, i59);
                    }
                    i55 += 15;
                    i56 += 16;
                }
            }
            int i60 = al0Var5.a;
            int i61 = al0Var5.b;
            int max = Math.max(0, i60);
            int max2 = Math.max(0, i61);
            int min = Math.min(max / i60, max2 / i61);
            int i62 = (max - (i60 * min)) / 2;
            int i63 = (max2 - (i61 * min)) / 2;
            al0 al0Var6 = new al0(max, max2);
            int i64 = 0;
            while (i64 < i61) {
                int i65 = i62;
                int i66 = 0;
                while (i66 < i60) {
                    if (al0Var5.b(i66, i64)) {
                        al0Var6.d(i65, i63, min, min);
                    }
                    i66++;
                    i65 += min;
                }
                i64++;
                i63 += min;
            }
            return al0Var6;
        }
        vi6.h(kg0Var, "Can only encode AZTEC, but got ");
        return null;
    }

    @Override
    public final int r0() {
        return 0;
    }

    @Override
    public final Task then(Object obj) {
        Void r1 = (Void) obj;
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override
    public final float x1() {
        return 0.0f;
    }

    @Override
    public final int y1() {
        return 0;
    }

    @Override
    public final Object then(Task task) {
        ap apVar = ne4.r;
        return null;
    }
}
