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
public class um7 implements sz2, Continuation, kbc, rcd, im0, SuccessContinuation, wya, x40, l43, es6 {
    public final byte a;
    public static final um7 b = new um7((byte) 1);
    public static final um7 c = new um7((byte) 2);
    public static final um7 d = new um7((byte) 3);
    public static final um7 e = new um7((byte) 4);
    public static final um7 f = new um7((byte) 5);
    public static final um7 h = new um7((byte) 6);
    public static final um7 n = new um7((byte) 7);
    public static final um7 r = new um7((byte) 8);
    public static final um7 s = new um7((byte) 9);
    public static final um7 w = new um7((byte) 10);
    public static final um7 x = new um7((byte) 11);
    public static final um7 y = new um7((byte) 12);
    public static final um7 E = new um7((byte) 13);

    public um7(byte b2) {
        this.a = b2;
    }

    public static MediaCodec a(dq dqVar) {
        String str = ((js6) dqVar.a).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    @Override
    public final int C0() {
        return 0;
    }

    @Override
    public final int E1() {
        return 0;
    }

    @Override
    public final float G0() {
        return -1.0f;
    }

    @Override
    public final float I0() {
        return -1.0f;
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final int Z1() {
        return 0;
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
    public final fs6 b(dq dqVar) {
        int i;
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = a(dqVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) dqVar.d;
            if (surface == null && ((js6) dqVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i = 8;
            } else {
                i = 0;
            }
            mediaCodec.configure((MediaFormat) dqVar.b, surface, (MediaCrypto) dqVar.e, i);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new hpb(mediaCodec, (co6) dqVar.f);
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
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override
    public final int p0() {
        return 0;
    }

    @Override
    public final float q1() {
        return 0.0f;
    }

    @Override
    public final void r(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            jh6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final int r1() {
        return 0;
    }

    @Override
    public final al0 s(String str, jg0 jg0Var, EnumMap enumMap) {
        Charset charset;
        int i;
        int i2;
        Charset charset2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        zk0 zk0Var;
        int i9;
        int i10;
        int i11;
        int i12;
        zk0 b2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        byte b3;
        int i18;
        boolean z;
        int length;
        rua ruaVar;
        u54 u54Var = u54.b;
        al0 al0Var = null;
        if (enumMap.containsKey(u54Var)) {
            charset = Charset.forName(enumMap.get(u54Var).toString());
        } else {
            charset = null;
        }
        u54 u54Var2 = u54.a;
        if (enumMap.containsKey(u54Var2)) {
            i = Integer.parseInt(enumMap.get(u54Var2).toString());
        } else {
            i = 33;
        }
        u54 u54Var3 = u54.n;
        byte b4 = 0;
        if (enumMap.containsKey(u54Var3)) {
            i2 = Integer.parseInt(enumMap.get(u54Var3).toString());
        } else {
            i2 = 0;
        }
        if (jg0Var == jg0.a) {
            if (charset != null) {
                charset2 = charset;
            } else {
                charset2 = StandardCharsets.ISO_8859_1;
            }
            byte[] bytes = str.getBytes(charset2);
            s8b s8bVar = s8b.f;
            int i19 = 4;
            int i20 = 2;
            byte b5 = 46;
            int i21 = 3;
            if (charset != null) {
                vl1 a = vl1.a(charset);
                if (a != null) {
                    int i22 = a.a[0];
                    m2c m2cVar = s8bVar.e(4, 0).b;
                    if (i22 < 0) {
                        m2cVar.getClass();
                        ruaVar = new rua(m2cVar, 0, 3);
                        length = 3;
                    } else if (i22 <= 999999) {
                        byte[] bytes2 = Integer.toString(i22).getBytes(StandardCharsets.ISO_8859_1);
                        int length2 = bytes2.length;
                        m2cVar.getClass();
                        rua ruaVar2 = new rua(m2cVar, length2, 3);
                        int length3 = bytes2.length;
                        int i23 = 0;
                        while (i23 < length3) {
                            i23++;
                            ruaVar2 = new rua(ruaVar2, bytes2[i23] - 46, 4);
                        }
                        length = (bytes2.length << 2) + 3;
                        ruaVar = ruaVar2;
                    } else {
                        jh6.j("ECI code must be between 0 and 999999");
                        return null;
                    }
                    s8bVar = new s8b(ruaVar, s8bVar.a, 0, s8bVar.d + length);
                } else {
                    jh6.i(charset, "No ECI code for character set ");
                    return null;
                }
            }
            List<s8b> singletonList = Collections.singletonList(s8bVar);
            int i24 = 0;
            while (true) {
                boolean z2 = true;
                i3 = 32;
                if (i24 >= bytes.length) {
                    break;
                }
                int i25 = i24 + 1;
                al0 al0Var2 = al0Var;
                if (i25 < bytes.length) {
                    b3 = bytes[i25];
                } else {
                    b3 = b4;
                }
                byte b6 = bytes[i24];
                if (b6 != 13) {
                    if (b6 != 44) {
                        if (b6 != b5) {
                            if (b6 == 58 && b3 == 32) {
                                i18 = 5;
                            }
                            i18 = 0;
                        } else {
                            if (b3 == 32) {
                                i18 = 3;
                            }
                            i18 = 0;
                        }
                    } else {
                        if (b3 == 32) {
                            i18 = i19;
                        }
                        i18 = 0;
                    }
                } else {
                    if (b3 == 10) {
                        i18 = i20;
                    }
                    i18 = 0;
                }
                if (i18 > 0) {
                    LinkedList linkedList = new LinkedList();
                    for (s8b s8bVar2 : singletonList) {
                        s8b b7 = s8bVar2.b(i24);
                        linkedList.add(b7.d(i19, i18));
                        if (s8bVar2.a != i19) {
                            linkedList.add(b7.e(i19, i18));
                        }
                        if (i18 == 3 || i18 == i19) {
                            linkedList.add(b7.d(i20, 16 - i18).d(i20, 1));
                        }
                        if (s8bVar2.c > 0) {
                            linkedList.add(s8bVar2.a(i24).a(i25));
                        }
                    }
                    singletonList = ol5.a(linkedList);
                    i24 = i25;
                } else {
                    LinkedList linkedList2 = new LinkedList();
                    for (s8b s8bVar3 : singletonList) {
                        char c2 = (char) (bytes[i24] & 255);
                        int[][] iArr = ol5.c;
                        int i26 = s8bVar3.a;
                        if (iArr[i26][c2] > 0) {
                            z = z2;
                        } else {
                            z = false;
                        }
                        al0 al0Var3 = al0Var2;
                        int i27 = 0;
                        while (i27 <= i19) {
                            boolean z3 = z2;
                            int i28 = iArr[i27][c2];
                            s8b s8bVar4 = al0Var3;
                            if (i28 > 0) {
                                if (al0Var3 == null) {
                                    s8bVar4 = s8bVar3.b(i24);
                                }
                                s8b s8bVar5 = s8bVar4;
                                if (!z || i27 == i26 || i27 == i20) {
                                    linkedList2.add(s8bVar5.d(i27, i28));
                                }
                                if (!z && ol5.d[i26][i27] >= 0) {
                                    linkedList2.add(s8bVar5.e(i27, i28));
                                }
                                al0Var3 = s8bVar5;
                            }
                            i27++;
                            z2 = z3;
                            i19 = 4;
                            i20 = 2;
                            al0Var3 = al0Var3;
                        }
                        boolean z4 = z2;
                        if (s8bVar3.c > 0 || iArr[i26][c2] == 0) {
                            linkedList2.add(s8bVar3.a(i24));
                        }
                        z2 = z4;
                        i19 = 4;
                        i20 = 2;
                    }
                    singletonList = ol5.a(linkedList2);
                }
                i24++;
                i19 = 4;
                b4 = 0;
                i20 = 2;
                b5 = 46;
                al0Var = al0Var2;
            }
            al0 al0Var4 = al0Var;
            int i29 = 1;
            s8b s8bVar6 = (s8b) Collections.min(singletonList, new g07((byte) 8));
            s8bVar6.getClass();
            ArrayList arrayList = new ArrayList();
            for (m2c m2cVar2 = s8bVar6.b(bytes.length).b; m2cVar2 != null; m2cVar2 = m2cVar2.a) {
                arrayList.add(m2cVar2);
            }
            zk0 zk0Var2 = new zk0();
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((m2c) arrayList.get(size)).a(zk0Var2, bytes);
            }
            int i30 = zk0Var2.b;
            int i31 = 11;
            int y2 = j07.y(i30, i, 100, 11);
            int i32 = i30 + y2;
            int[] iArr2 = vmd.a;
            if (i2 != 0) {
                if (i2 < 0) {
                    i9 = 1;
                } else {
                    i9 = 0;
                }
                i10 = Math.abs(i2);
                if (i9 != 0) {
                    i3 = 4;
                }
                if (i10 <= i3) {
                    if (i9 != 0) {
                        i17 = 88;
                    } else {
                        i17 = 112;
                    }
                    i11 = (i17 + (i10 << 4)) * i10;
                    i8 = iArr2[i10];
                    int i33 = i11 - (i11 % i8);
                    zk0Var = vmd.c(zk0Var2, i8);
                    int i34 = zk0Var.b;
                    if (y2 + i34 <= i33) {
                        if (i9 != 0 && i34 > (i8 << 6)) {
                            jh6.j("Data to large for user specified layer");
                            return al0Var4;
                        }
                    } else {
                        jh6.j("Data to large for user specified layer");
                        return al0Var4;
                    }
                } else {
                    jh6.j(bh4.n(i2, "Illegal value ", " for layers"));
                    return al0Var4;
                }
            } else {
                zk0 zk0Var3 = al0Var4;
                int i35 = 0;
                int i36 = 0;
                while (i35 <= 32) {
                    if (i35 <= i21) {
                        i4 = i29;
                    } else {
                        i4 = 0;
                    }
                    if (i4 != 0) {
                        i5 = i35 + 1;
                        i6 = 88;
                    } else {
                        i5 = i35;
                        i6 = 112;
                    }
                    int i37 = (i6 + (i5 << 4)) * i5;
                    if (i32 > i37) {
                        i12 = i29;
                        i7 = i36;
                    } else {
                        if (zk0Var3 != 0 && i36 == iArr2[i5]) {
                            i7 = i36;
                            zk0Var3 = zk0Var3;
                        } else {
                            i7 = iArr2[i5];
                            zk0Var3 = vmd.c(zk0Var2, i7);
                        }
                        int i38 = i37 - (i37 % i7);
                        if ((i4 == 0 || zk0Var3.b <= (i7 << 6)) && zk0Var3.b + y2 <= i38) {
                            i8 = i7;
                            zk0Var = zk0Var3;
                            i9 = i4;
                            i10 = i5;
                            i11 = i37;
                        } else {
                            i12 = i29;
                        }
                    }
                    i35++;
                    i29 = i12;
                    i21 = 3;
                    i36 = i7;
                    zk0Var3 = zk0Var3;
                }
                jh6.j("Data too large for an Aztec code");
                return al0Var4;
            }
            zk0 b8 = vmd.b(zk0Var, i11, i8);
            int i39 = zk0Var.b / i8;
            zk0 zk0Var4 = new zk0();
            if (i9 != 0) {
                zk0Var4.b(i10 - 1, 2);
                zk0Var4.b(i39 - 1, 6);
                b2 = vmd.b(zk0Var4, 28, 4);
            } else {
                zk0Var4.b(i10 - 1, 5);
                zk0Var4.b(i39 - 1, 11);
                b2 = vmd.b(zk0Var4, 40, 4);
                i31 = 14;
            }
            int i40 = i31 + (i10 << 2);
            int[] iArr3 = new int[i40];
            if (i9 != 0) {
                for (int i41 = 0; i41 < i40; i41++) {
                    iArr3[i41] = i41;
                }
                i13 = i40;
            } else {
                int i42 = i40 / 2;
                i13 = i40 + 1 + (((i42 - 1) / 15) << 1);
                int i43 = i13 / 2;
                for (int i44 = 0; i44 < i42; i44++) {
                    iArr3[(i42 - i44) - 1] = (i43 - i14) - 1;
                    iArr3[i42 + i44] = (i44 / 15) + i44 + i43 + 1;
                }
            }
            al0 al0Var5 = new al0(i13, i13);
            int i45 = 0;
            int i46 = 0;
            while (i45 < i10) {
                int i47 = (i10 - i45) << 2;
                if (i9 != 0) {
                    i15 = 9;
                } else {
                    i15 = 12;
                }
                int i48 = i47 + i15;
                int i49 = 0;
                while (i49 < i48) {
                    int i50 = i49 << 1;
                    int i51 = 0;
                    while (i51 < 2) {
                        if (b8.d(i46 + i50 + i51)) {
                            int i52 = i45 << 1;
                            al0Var5.c(iArr3[i52 + i51], iArr3[i52 + i49]);
                        }
                        if (b8.d((i48 << 1) + i46 + i50 + i51)) {
                            int i53 = i45 << 1;
                            i16 = i9;
                            al0Var5.c(iArr3[i53 + i49], iArr3[bh4.f(i40, i29, i53, i51)]);
                        } else {
                            i16 = i9;
                        }
                        if (b8.d((i48 << 2) + i46 + i50 + i51)) {
                            int i54 = (i40 - 1) - (i45 << 1);
                            al0Var5.c(iArr3[i54 - i51], iArr3[i54 - i49]);
                        }
                        if (b8.d((i48 * 6) + i46 + i50 + i51)) {
                            int i55 = i45 << 1;
                            al0Var5.c(iArr3[((i40 - 1) - i55) - i49], iArr3[i55 + i51]);
                        }
                        i51++;
                        i9 = i16;
                        i29 = 1;
                    }
                    i49++;
                    i29 = 1;
                }
                i46 += i48 << 3;
                i45++;
                i29 = 1;
            }
            int i56 = i9;
            int i57 = i13 / 2;
            int i58 = 0;
            if (i56 != 0) {
                while (i58 < 7) {
                    int i59 = (i57 - 3) + i58;
                    if (b2.d(i58)) {
                        al0Var5.c(i59, i57 - 5);
                    }
                    if (b2.d(i58 + 7)) {
                        al0Var5.c(i57 + 5, i59);
                    }
                    if (b2.d(20 - i58)) {
                        al0Var5.c(i59, i57 + 5);
                    }
                    if (b2.d(27 - i58)) {
                        al0Var5.c(i57 - 5, i59);
                    }
                    i58++;
                }
            } else {
                while (i58 < 10) {
                    int i60 = (i58 / 5) + (i57 - 5) + i58;
                    if (b2.d(i58)) {
                        al0Var5.c(i60, i57 - 7);
                    }
                    if (b2.d(i58 + 10)) {
                        al0Var5.c(i57 + 7, i60);
                    }
                    if (b2.d(29 - i58)) {
                        al0Var5.c(i60, i57 + 7);
                    }
                    if (b2.d(39 - i58)) {
                        al0Var5.c(i57 - 7, i60);
                    }
                    i58++;
                }
            }
            if (i56 != 0) {
                vmd.a(al0Var5, i57, 5);
            } else {
                vmd.a(al0Var5, i57, 7);
                int i61 = 0;
                int i62 = 0;
                while (i61 < (i40 / 2) - 1) {
                    for (int i63 = i57 & 1; i63 < i13; i63 += 2) {
                        int i64 = i57 - i62;
                        al0Var5.c(i64, i63);
                        int i65 = i57 + i62;
                        al0Var5.c(i65, i63);
                        al0Var5.c(i63, i64);
                        al0Var5.c(i63, i65);
                    }
                    i61 += 15;
                    i62 += 16;
                }
            }
            int i66 = al0Var5.a;
            int i67 = al0Var5.b;
            int max = Math.max(0, i66);
            int max2 = Math.max(0, i67);
            int min = Math.min(max / i66, max2 / i67);
            int i68 = (max - (i66 * min)) / 2;
            int i69 = (max2 - (i67 * min)) / 2;
            al0 al0Var6 = new al0(max, max2);
            int i70 = 0;
            while (i70 < i67) {
                int i71 = i68;
                int i72 = 0;
                while (i72 < i66) {
                    if (al0Var5.b(i72, i70)) {
                        al0Var6.d(i71, i69, min, min);
                    }
                    i72++;
                    i71 += min;
                }
                i70++;
                i69 += min;
            }
            return al0Var6;
        }
        jh6.i(jg0Var, "Can only encode AZTEC, but got ");
        return null;
    }

    @Override
    public final Task then(Object obj) {
        Void r1 = (Void) obj;
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override
    public final Object then(Task task) {
        zo zoVar = ae4.r;
        return null;
    }
}
