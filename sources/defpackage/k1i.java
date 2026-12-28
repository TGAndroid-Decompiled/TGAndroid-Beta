package defpackage;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedList;
import java.util.List;
public class k1i implements gz2, Continuation, dye, e1g, f71, d78, ao5, oya, r50, y33, dt6 {
    public static k1i b;
    public final byte a;
    public static final k1i c = new k1i((byte) 1);
    public static final k1i d = new k1i((byte) 2);
    public static final k1i e = new k1i((byte) 3);
    public static final k1i f = new k1i((byte) 4);
    public static final k1i h = new k1i((byte) 5);
    public static final k1i n = new k1i((byte) 6);
    public static final k1i r = new k1i((byte) 7);
    public static final k1i s = new k1i((byte) 8);
    public static final k1i w = new k1i((byte) 9);
    public static final k1i x = new k1i((byte) 10);
    public static final k1i y = new k1i((byte) 11);
    public static final k1i H = new k1i((byte) 12);
    public static final k1i I = new k1i((byte) 13);

    public k1i(byte b2) {
        this.a = b2;
    }

    public static MediaCodec g(qq qqVar) {
        String str = ((it6) qqVar.a).a;
        Trace.beginSection("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        Trace.endSection();
        return createByCodecName;
    }

    public static synchronized void l() {
        synchronized (k1i.class) {
            if (b == null) {
                b = new k1i((byte) 0);
            }
        }
    }

    @Override
    public final StackTraceElement[] D(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }

    @Override
    public final ol0 L0(String str, ah0 ah0Var, EnumMap enumMap) {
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
        int i8;
        nl0 nl0Var;
        boolean z2;
        int i9;
        nl0 b2;
        int i10;
        int i11;
        int i12;
        int i13;
        byte b3;
        int i14;
        boolean z3;
        int length;
        iua iuaVar;
        n64 n64Var = n64.b;
        ol0 ol0Var = null;
        if (enumMap.containsKey(n64Var)) {
            charset = Charset.forName(enumMap.get(n64Var).toString());
        } else {
            charset = null;
        }
        n64 n64Var2 = n64.a;
        if (enumMap.containsKey(n64Var2)) {
            i = Integer.parseInt(enumMap.get(n64Var2).toString());
        } else {
            i = 33;
        }
        n64 n64Var3 = n64.n;
        byte b4 = 0;
        if (enumMap.containsKey(n64Var3)) {
            i2 = Integer.parseInt(enumMap.get(n64Var3).toString());
        } else {
            i2 = 0;
        }
        if (ah0Var == ah0.a) {
            if (charset != null) {
                charset2 = charset;
            } else {
                charset2 = StandardCharsets.ISO_8859_1;
            }
            byte[] bytes = str.getBytes(charset2);
            m8b m8bVar = m8b.f;
            int i15 = 4;
            int i16 = 2;
            byte b5 = 46;
            int i17 = 3;
            if (charset != null) {
                yl1 a = yl1.a(charset);
                if (a != null) {
                    int i18 = a.a[0];
                    bpe bpeVar = m8bVar.e(4, 0).b;
                    if (i18 < 0) {
                        bpeVar.getClass();
                        iuaVar = new iua(bpeVar, 0, 3);
                        length = 3;
                    } else if (i18 <= 999999) {
                        byte[] bytes2 = Integer.toString(i18).getBytes(StandardCharsets.ISO_8859_1);
                        int length2 = bytes2.length;
                        bpeVar.getClass();
                        iua iuaVar2 = new iua(bpeVar, length2, 3);
                        int length3 = bytes2.length;
                        int i19 = 0;
                        while (i19 < length3) {
                            i19++;
                            iuaVar2 = new iua(iuaVar2, bytes2[i19] - 46, 4);
                        }
                        length = (bytes2.length << 2) + 3;
                        iuaVar = iuaVar2;
                    } else {
                        ji6.l("ECI code must be between 0 and 999999");
                        return null;
                    }
                    m8bVar = new m8b(iuaVar, m8bVar.a, 0, m8bVar.d + length);
                } else {
                    ji6.j(charset, "No ECI code for character set ");
                    return null;
                }
            }
            List<m8b> singletonList = Collections.singletonList(m8bVar);
            int i20 = 0;
            while (true) {
                boolean z4 = true;
                i3 = 32;
                if (i20 >= bytes.length) {
                    break;
                }
                int i21 = i20 + 1;
                ol0 ol0Var2 = ol0Var;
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
                    for (m8b m8bVar2 : singletonList) {
                        m8b b7 = m8bVar2.b(i20);
                        linkedList.add(b7.d(i15, i14));
                        if (m8bVar2.a != i15) {
                            linkedList.add(b7.e(i15, i14));
                        }
                        if (i14 == 3 || i14 == i15) {
                            linkedList.add(b7.d(i16, 16 - i14).d(i16, 1));
                        }
                        if (m8bVar2.c > 0) {
                            linkedList.add(m8bVar2.a(i20).a(i21));
                        }
                    }
                    singletonList = om5.a(linkedList);
                    i20 = i21;
                } else {
                    LinkedList linkedList2 = new LinkedList();
                    for (m8b m8bVar3 : singletonList) {
                        char c2 = (char) (bytes[i20] & 255);
                        int[][] iArr = om5.c;
                        int i22 = m8bVar3.a;
                        if (iArr[i22][c2] > 0) {
                            z3 = z4;
                        } else {
                            z3 = false;
                        }
                        ol0 ol0Var3 = ol0Var2;
                        int i23 = 0;
                        while (i23 <= i15) {
                            boolean z5 = z4;
                            int i24 = iArr[i23][c2];
                            m8b m8bVar4 = ol0Var3;
                            if (i24 > 0) {
                                if (ol0Var3 == null) {
                                    m8bVar4 = m8bVar3.b(i20);
                                }
                                m8b m8bVar5 = m8bVar4;
                                if (!z3 || i23 == i22 || i23 == i16) {
                                    linkedList2.add(m8bVar5.d(i23, i24));
                                }
                                if (!z3 && om5.d[i22][i23] >= 0) {
                                    linkedList2.add(m8bVar5.e(i23, i24));
                                }
                                ol0Var3 = m8bVar5;
                            }
                            i23++;
                            z4 = z5;
                            i15 = 4;
                            i16 = 2;
                            ol0Var3 = ol0Var3;
                        }
                        boolean z6 = z4;
                        if (m8bVar3.c > 0 || iArr[i22][c2] == 0) {
                            linkedList2.add(m8bVar3.a(i20));
                        }
                        z4 = z6;
                        i15 = 4;
                        i16 = 2;
                    }
                    singletonList = om5.a(linkedList2);
                }
                i20++;
                i15 = 4;
                b4 = 0;
                i16 = 2;
                b5 = 46;
                ol0Var = ol0Var2;
            }
            ol0 ol0Var4 = ol0Var;
            m8b m8bVar6 = (m8b) Collections.min(singletonList, new u07((byte) 9));
            m8bVar6.getClass();
            ArrayList arrayList = new ArrayList();
            for (bpe bpeVar2 = m8bVar6.b(bytes.length).b; bpeVar2 != null; bpeVar2 = bpeVar2.a) {
                arrayList.add(bpeVar2);
            }
            nl0 nl0Var2 = new nl0();
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((bpe) arrayList.get(size)).a(nl0Var2, bytes);
            }
            int i25 = nl0Var2.b;
            int i26 = 11;
            int g = g59.g(i25, i, 100, 11);
            int i27 = i25 + g;
            int[] iArr2 = ibg.a;
            if (i2 != 0) {
                if (i2 < 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i9 = Math.abs(i2);
                if (z2) {
                    i3 = 4;
                }
                if (i9 <= i3) {
                    if (z2) {
                        i13 = 88;
                    } else {
                        i13 = 112;
                    }
                    i6 = (i13 + (i9 << 4)) * i9;
                    i8 = iArr2[i9];
                    int i28 = i6 - (i6 % i8);
                    nl0Var = ibg.c(nl0Var2, i8);
                    int i29 = nl0Var.b;
                    if (g + i29 <= i28) {
                        if (z2 && i29 > (i8 << 6)) {
                            ji6.l("Data to large for user specified layer");
                            return ol0Var4;
                        }
                    } else {
                        ji6.l("Data to large for user specified layer");
                        return ol0Var4;
                    }
                } else {
                    ji6.l(rh4.p(i2, "Illegal value ", " for layers"));
                    return ol0Var4;
                }
            } else {
                nl0 nl0Var3 = ol0Var4;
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
                    i6 = (i5 + (i4 << 4)) * i4;
                    if (i27 > i6) {
                        i7 = i31;
                    } else {
                        if (nl0Var3 != 0 && i31 == iArr2[i4]) {
                            i7 = i31;
                            nl0Var3 = nl0Var3;
                        } else {
                            i7 = iArr2[i4];
                            nl0Var3 = ibg.c(nl0Var2, i7);
                        }
                        int i32 = i6 - (i6 % i7);
                        if ((!z || nl0Var3.b <= (i7 << 6)) && nl0Var3.b + g <= i32) {
                            i8 = i7;
                            nl0Var = nl0Var3;
                            z2 = z;
                            i9 = i4;
                        }
                    }
                    i30++;
                    i31 = i7;
                    i17 = 3;
                    nl0Var3 = nl0Var3;
                }
                ji6.l("Data too large for an Aztec code");
                return ol0Var4;
            }
            nl0 b8 = ibg.b(nl0Var, i6, i8);
            int i33 = nl0Var.b / i8;
            nl0 nl0Var4 = new nl0();
            if (z2) {
                nl0Var4.b(i9 - 1, 2);
                nl0Var4.b(i33 - 1, 6);
                b2 = ibg.b(nl0Var4, 28, 4);
            } else {
                nl0Var4.b(i9 - 1, 5);
                nl0Var4.b(i33 - 1, 11);
                b2 = ibg.b(nl0Var4, 40, 4);
                i26 = 14;
            }
            int i34 = i26 + (i9 << 2);
            int[] iArr3 = new int[i34];
            if (z2) {
                for (int i35 = 0; i35 < i34; i35++) {
                    iArr3[i35] = i35;
                }
                i10 = i34;
            } else {
                int i36 = i34 / 2;
                i10 = i34 + 1 + (((i36 - 1) / 15) << 1);
                int i37 = i10 / 2;
                for (int i38 = 0; i38 < i36; i38++) {
                    iArr3[(i36 - i38) - 1] = (i37 - i11) - 1;
                    iArr3[i36 + i38] = (i38 / 15) + i38 + i37 + 1;
                }
            }
            ol0 ol0Var5 = new ol0(i10, i10);
            int i39 = 0;
            for (int i40 = 0; i40 < i9; i40++) {
                int i41 = 2;
                int i42 = (i9 - i40) << 2;
                if (z2) {
                    i12 = 9;
                } else {
                    i12 = 12;
                }
                int i43 = i42 + i12;
                int i44 = 0;
                while (i44 < i43) {
                    int i45 = i44 << 1;
                    int i46 = 0;
                    while (i46 < i41) {
                        if (b8.d(i39 + i45 + i46)) {
                            int i47 = i40 << 1;
                            ol0Var5.d(iArr3[i47 + i46], iArr3[i47 + i44]);
                        }
                        if (b8.d((i43 << 1) + i39 + i45 + i46)) {
                            int i48 = i40 << 1;
                            ol0Var5.d(iArr3[i48 + i44], iArr3[((i34 - 1) - i48) - i46]);
                        }
                        if (b8.d((i43 << 2) + i39 + i45 + i46)) {
                            int i49 = (i34 - 1) - (i40 << 1);
                            ol0Var5.d(iArr3[i49 - i46], iArr3[i49 - i44]);
                        }
                        if (b8.d((i43 * 6) + i39 + i45 + i46)) {
                            int i50 = i40 << 1;
                            ol0Var5.d(iArr3[((i34 - 1) - i50) - i44], iArr3[i50 + i46]);
                        }
                        i46++;
                        i41 = 2;
                    }
                    i44++;
                    i41 = 2;
                }
                i39 += i43 << 3;
            }
            int i51 = i10 / 2;
            int i52 = 0;
            if (z2) {
                while (i52 < 7) {
                    int i53 = (i51 - 3) + i52;
                    if (b2.d(i52)) {
                        ol0Var5.d(i53, i51 - 5);
                    }
                    if (b2.d(i52 + 7)) {
                        ol0Var5.d(i51 + 5, i53);
                    }
                    if (b2.d(20 - i52)) {
                        ol0Var5.d(i53, i51 + 5);
                    }
                    if (b2.d(27 - i52)) {
                        ol0Var5.d(i51 - 5, i53);
                    }
                    i52++;
                }
            } else {
                while (i52 < 10) {
                    int i54 = (i52 / 5) + (i51 - 5) + i52;
                    if (b2.d(i52)) {
                        ol0Var5.d(i54, i51 - 7);
                    }
                    if (b2.d(i52 + 10)) {
                        ol0Var5.d(i51 + 7, i54);
                    }
                    if (b2.d(29 - i52)) {
                        ol0Var5.d(i54, i51 + 7);
                    }
                    if (b2.d(39 - i52)) {
                        ol0Var5.d(i51 - 7, i54);
                    }
                    i52++;
                }
            }
            if (z2) {
                ibg.a(ol0Var5, i51, 5);
            } else {
                ibg.a(ol0Var5, i51, 7);
                int i55 = 0;
                int i56 = 0;
                while (i55 < i34 / 2) {
                    for (int i57 = i51 & 1; i57 < i10; i57 += 2) {
                        int i58 = i51 - i56;
                        ol0Var5.d(i58, i57);
                        int i59 = i51 + i56;
                        ol0Var5.d(i59, i57);
                        ol0Var5.d(i57, i58);
                        ol0Var5.d(i57, i59);
                    }
                    i55 += 15;
                    i56 += 16;
                }
            }
            int i60 = ol0Var5.a;
            int i61 = ol0Var5.b;
            int max = Math.max(0, i60);
            int max2 = Math.max(0, i61);
            int min = Math.min(max / i60, max2 / i61);
            int i62 = (max - (i60 * min)) / 2;
            int i63 = (max2 - (i61 * min)) / 2;
            ol0 ol0Var6 = new ol0(max, max2);
            int i64 = 0;
            while (i64 < i61) {
                int i65 = i62;
                int i66 = 0;
                while (i66 < i60) {
                    if (ol0Var5.b(i66, i64)) {
                        ol0Var6.e(i65, i63, min, min);
                    }
                    i66++;
                    i65 += min;
                }
                i64++;
                i63 += min;
            }
            return ol0Var6;
        }
        ji6.j(ah0Var, "Can only encode AZTEC, but got ");
        return null;
    }

    @Override
    public final d78 a(wn5 wn5Var, sn5 sn5Var) {
        return new zn5(wn5Var, sn5Var);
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
    public final et6 b(qq qqVar) {
        int i;
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = g(qqVar);
            Trace.beginSection("configureCodec");
            Surface surface = (Surface) qqVar.d;
            if (surface == null && ((it6) qqVar.a).h && Build.VERSION.SDK_INT >= 35) {
                i = 8;
            } else {
                i = 0;
            }
            mediaCodec.configure((MediaFormat) qqVar.b, surface, (MediaCrypto) qqVar.e, i);
            Trace.endSection();
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            return new zob(mediaCodec, (dp6) qqVar.f);
        } catch (IOException | RuntimeException e2) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e2;
        }
    }

    @Override
    public final d78 c() {
        return new zn5(wn5.o, null);
    }

    @Override
    public final byte[] d(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final void e(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i == i2) {
            shortBuffer2.put(shortBuffer);
        } else {
            ji6.l("Illegal use of PassThroughAudioResampler");
        }
    }

    public final boolean f(int i) {
        if (4 > i && !Log.isLoggable("FirebaseCrashlytics", i)) {
            return false;
        }
        return true;
    }

    public final void h(String str) {
        if (f(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public boolean i(CharSequence charSequence) {
        return false;
    }

    public final void j(String str) {
        if (f(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public final void k(String str, Exception exc) {
        if (f(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override
    public final Object q(Uri uri, l93 l93Var) {
        return Long.valueOf(t7f.a0(new BufferedReader(new InputStreamReader(l93Var)).readLine()));
    }

    @Override
    public final Object then(Task task) {
        mp mpVar = hf4.r;
        return null;
    }
}
