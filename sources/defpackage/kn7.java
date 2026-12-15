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
public class kn7 implements c03, Continuation, idc, ped, jm0, SuccessContinuation, g0b, y40, w43, dt6 {
    public final byte a;
    public static final kn7 b = new kn7((byte) 1);
    public static final kn7 c = new kn7((byte) 2);
    public static final kn7 d = new kn7((byte) 3);
    public static final kn7 e = new kn7((byte) 4);
    public static final kn7 f = new kn7((byte) 5);
    public static final kn7 h = new kn7((byte) 6);
    public static final kn7 n = new kn7((byte) 7);
    public static final kn7 r = new kn7((byte) 8);
    public static final kn7 s = new kn7((byte) 9);
    public static final kn7 w = new kn7((byte) 10);
    public static final kn7 x = new kn7((byte) 11);
    public static final kn7 y = new kn7((byte) 12);
    public static final kn7 E = new kn7((byte) 13);

    public kn7(byte b2) {
        this.a = b2;
    }

    public static MediaCodec b(eq eqVar) {
        String str = ((it6) eqVar.a).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    @Override
    public final int A0() {
        return 0;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final int K1() {
        return 0;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final et6 a(eq eqVar) {
        int i;
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = b(eqVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) eqVar.d;
            if (surface == null && ((it6) eqVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i = 8;
            } else {
                i = 0;
            }
            mediaCodec.configure((MediaFormat) eqVar.b, surface, (MediaCrypto) eqVar.e, i);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new brb(mediaCodec, (cp6) eqVar.f);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e2;
        }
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

    public boolean c(CharSequence charSequence) {
        return false;
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final int g1() {
        return 0;
    }

    @Override
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            ji6.j("Illegal use of PassThroughAudioResampler");
        }
    }

    @Override
    public final int h1() {
        return 0;
    }

    @Override
    public final bl0 i(String str, kg0 kg0Var, EnumMap enumMap) {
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
        al0 al0Var;
        boolean z2;
        int i8;
        int i9;
        al0 b2;
        int i10;
        int i11;
        int i12;
        int i13;
        byte b3;
        int i14;
        boolean z3;
        int length;
        zva zvaVar;
        j64 j64Var = j64.b;
        bl0 bl0Var = null;
        if (enumMap.containsKey(j64Var)) {
            charset = Charset.forName(enumMap.get(j64Var).toString());
        } else {
            charset = null;
        }
        j64 j64Var2 = j64.a;
        if (enumMap.containsKey(j64Var2)) {
            i = Integer.parseInt(enumMap.get(j64Var2).toString());
        } else {
            i = 33;
        }
        j64 j64Var3 = j64.n;
        byte b4 = 0;
        if (enumMap.containsKey(j64Var3)) {
            i2 = Integer.parseInt(enumMap.get(j64Var3).toString());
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
            gab gabVar = gab.f;
            int i15 = 4;
            int i16 = 2;
            byte b5 = 46;
            int i17 = 3;
            if (charset != null) {
                vl1 a = vl1.a(charset);
                if (a != null) {
                    int i18 = a.a[0];
                    j4c j4cVar = gabVar.e(4, 0).b;
                    if (i18 < 0) {
                        j4cVar.getClass();
                        zvaVar = new zva(j4cVar, 0, 3);
                        length = 3;
                    } else if (i18 <= 999999) {
                        byte[] bytes2 = Integer.toString(i18).getBytes(StandardCharsets.ISO_8859_1);
                        int length2 = bytes2.length;
                        j4cVar.getClass();
                        zva zvaVar2 = new zva(j4cVar, length2, 3);
                        int length3 = bytes2.length;
                        int i19 = 0;
                        while (i19 < length3) {
                            i19++;
                            zvaVar2 = new zva(zvaVar2, bytes2[i19] - 46, 4);
                        }
                        length = (bytes2.length << 2) + 3;
                        zvaVar = zvaVar2;
                    } else {
                        ji6.j("ECI code must be between 0 and 999999");
                        return null;
                    }
                    gabVar = new gab(zvaVar, gabVar.a, 0, gabVar.d + length);
                } else {
                    ji6.i(charset, "No ECI code for character set ");
                    return null;
                }
            }
            List<gab> singletonList = Collections.singletonList(gabVar);
            int i20 = 0;
            while (true) {
                boolean z4 = true;
                i3 = 32;
                if (i20 >= bytes.length) {
                    break;
                }
                int i21 = i20 + 1;
                bl0 bl0Var2 = bl0Var;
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
                    for (gab gabVar2 : singletonList) {
                        gab b7 = gabVar2.b(i20);
                        linkedList.add(b7.d(i15, i14));
                        if (gabVar2.a != i15) {
                            linkedList.add(b7.e(i15, i14));
                        }
                        if (i14 == 3 || i14 == i15) {
                            linkedList.add(b7.d(i16, 16 - i14).d(i16, 1));
                        }
                        if (gabVar2.c > 0) {
                            linkedList.add(gabVar2.a(i20).a(i21));
                        }
                    }
                    singletonList = nm5.a(linkedList);
                    i20 = i21;
                } else {
                    LinkedList linkedList2 = new LinkedList();
                    for (gab gabVar3 : singletonList) {
                        char c2 = (char) (bytes[i20] & 255);
                        int[][] iArr = nm5.c;
                        int i22 = gabVar3.a;
                        if (iArr[i22][c2] > 0) {
                            z3 = z4;
                        } else {
                            z3 = false;
                        }
                        bl0 bl0Var3 = bl0Var2;
                        int i23 = 0;
                        while (i23 <= i15) {
                            boolean z5 = z4;
                            int i24 = iArr[i23][c2];
                            gab gabVar4 = bl0Var3;
                            if (i24 > 0) {
                                if (bl0Var3 == null) {
                                    gabVar4 = gabVar3.b(i20);
                                }
                                gab gabVar5 = gabVar4;
                                if (!z3 || i23 == i22 || i23 == i16) {
                                    linkedList2.add(gabVar5.d(i23, i24));
                                }
                                if (!z3 && nm5.d[i22][i23] >= 0) {
                                    linkedList2.add(gabVar5.e(i23, i24));
                                }
                                bl0Var3 = gabVar5;
                            }
                            i23++;
                            z4 = z5;
                            i15 = 4;
                            i16 = 2;
                            bl0Var3 = bl0Var3;
                        }
                        boolean z6 = z4;
                        if (gabVar3.c > 0 || iArr[i22][c2] == 0) {
                            linkedList2.add(gabVar3.a(i20));
                        }
                        z4 = z6;
                        i15 = 4;
                        i16 = 2;
                    }
                    singletonList = nm5.a(linkedList2);
                }
                i20++;
                i15 = 4;
                b4 = 0;
                i16 = 2;
                b5 = 46;
                bl0Var = bl0Var2;
            }
            bl0 bl0Var4 = bl0Var;
            gab gabVar6 = (gab) Collections.min(singletonList, new v07((byte) 8));
            gabVar6.getClass();
            ArrayList arrayList = new ArrayList();
            for (j4c j4cVar2 = gabVar6.b(bytes.length).b; j4cVar2 != null; j4cVar2 = j4cVar2.a) {
                arrayList.add(j4cVar2);
            }
            al0 al0Var2 = new al0();
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((j4c) arrayList.get(size)).a(al0Var2, bytes);
            }
            int i25 = al0Var2.b;
            int i26 = 11;
            int y2 = g37.y(i25, i, 100, 11);
            int i27 = i25 + y2;
            int[] iArr2 = uod.a;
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
                    al0Var = uod.c(al0Var2, i7);
                    int i29 = al0Var.b;
                    if (y2 + i29 <= i28) {
                        if (z2 && i29 > (i7 << 6)) {
                            ji6.j("Data to large for user specified layer");
                            return bl0Var4;
                        }
                    } else {
                        ji6.j("Data to large for user specified layer");
                        return bl0Var4;
                    }
                } else {
                    ji6.j(jo4.n(i2, "Illegal value ", " for layers"));
                    return bl0Var4;
                }
            } else {
                al0 al0Var3 = bl0Var4;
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
                        if (al0Var3 != 0 && i31 == iArr2[i4]) {
                            i6 = i31;
                            al0Var3 = al0Var3;
                        } else {
                            i6 = iArr2[i4];
                            al0Var3 = uod.c(al0Var2, i6);
                        }
                        int i33 = i32 - (i32 % i6);
                        if ((!z || al0Var3.b <= (i6 << 6)) && al0Var3.b + y2 <= i33) {
                            i7 = i6;
                            al0Var = al0Var3;
                            z2 = z;
                            i8 = i4;
                            i9 = i32;
                        }
                    }
                    i30++;
                    i17 = 3;
                    i31 = i6;
                    al0Var3 = al0Var3;
                }
                ji6.j("Data too large for an Aztec code");
                return bl0Var4;
            }
            al0 b8 = uod.b(al0Var, i9, i7);
            int i34 = al0Var.b / i7;
            al0 al0Var4 = new al0();
            if (z2) {
                al0Var4.b(i8 - 1, 2);
                al0Var4.b(i34 - 1, 6);
                b2 = uod.b(al0Var4, 28, 4);
            } else {
                al0Var4.b(i8 - 1, 5);
                al0Var4.b(i34 - 1, 11);
                b2 = uod.b(al0Var4, 40, 4);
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
            bl0 bl0Var5 = new bl0(i10, i10);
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
                            bl0Var5.c(iArr3[i47 + i46], iArr3[i47 + i44]);
                        }
                        if (b8.d((i43 << 1) + i40 + i45 + i46)) {
                            int i48 = i41 << 1;
                            bl0Var5.c(iArr3[i48 + i44], iArr3[((i35 - 1) - i48) - i46]);
                        }
                        if (b8.d((i43 << 2) + i40 + i45 + i46)) {
                            int i49 = (i35 - 1) - (i41 << 1);
                            bl0Var5.c(iArr3[i49 - i46], iArr3[i49 - i44]);
                        }
                        if (b8.d((i43 * 6) + i40 + i45 + i46)) {
                            int i50 = i41 << 1;
                            bl0Var5.c(iArr3[((i35 - 1) - i50) - i44], iArr3[i50 + i46]);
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
                        bl0Var5.c(i53, i51 - 5);
                    }
                    if (b2.d(i52 + 7)) {
                        bl0Var5.c(i51 + 5, i53);
                    }
                    if (b2.d(20 - i52)) {
                        bl0Var5.c(i53, i51 + 5);
                    }
                    if (b2.d(27 - i52)) {
                        bl0Var5.c(i51 - 5, i53);
                    }
                    i52++;
                }
            } else {
                while (i52 < 10) {
                    int i54 = (i52 / 5) + (i51 - 5) + i52;
                    if (b2.d(i52)) {
                        bl0Var5.c(i54, i51 - 7);
                    }
                    if (b2.d(i52 + 10)) {
                        bl0Var5.c(i51 + 7, i54);
                    }
                    if (b2.d(29 - i52)) {
                        bl0Var5.c(i54, i51 + 7);
                    }
                    if (b2.d(39 - i52)) {
                        bl0Var5.c(i51 - 7, i54);
                    }
                    i52++;
                }
            }
            if (z2) {
                uod.a(bl0Var5, i51, 5);
            } else {
                uod.a(bl0Var5, i51, 7);
                int i55 = 0;
                int i56 = 0;
                while (i55 < (i35 / 2) - 1) {
                    for (int i57 = i51 & 1; i57 < i10; i57 += 2) {
                        int i58 = i51 - i56;
                        bl0Var5.c(i58, i57);
                        int i59 = i51 + i56;
                        bl0Var5.c(i59, i57);
                        bl0Var5.c(i57, i58);
                        bl0Var5.c(i57, i59);
                    }
                    i55 += 15;
                    i56 += 16;
                }
            }
            int i60 = bl0Var5.a;
            int i61 = bl0Var5.b;
            int max = Math.max(0, i60);
            int max2 = Math.max(0, i61);
            int min = Math.min(max / i60, max2 / i61);
            int i62 = (max - (i60 * min)) / 2;
            int i63 = (max2 - (i61 * min)) / 2;
            bl0 bl0Var6 = new bl0(max, max2);
            int i64 = 0;
            while (i64 < i61) {
                int i65 = i62;
                int i66 = 0;
                while (i66 < i60) {
                    if (bl0Var5.b(i66, i64)) {
                        bl0Var6.d(i65, i63, min, min);
                    }
                    i66++;
                    i65 += min;
                }
                i64++;
                i63 += min;
            }
            return bl0Var6;
        }
        ji6.i(kg0Var, "Can only encode AZTEC, but got ");
        return null;
    }

    @Override
    public final int j0() {
        return 0;
    }

    @Override
    public final StackTraceElement[] k(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override
    public final Task then(Object obj) {
        Void r1 = (Void) obj;
        return Tasks.forResult(Boolean.TRUE);
    }

    @Override
    public final Object then(Task task) {
        ap apVar = qe4.r;
        return null;
    }
}
