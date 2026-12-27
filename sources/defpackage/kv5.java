package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.EOFException;
import java.util.logging.Level;
import java.util.logging.Logger;
public final class kv5 extends w20 {
    public static final Logger s = Logger.getLogger(kv5.class.getName());
    public byte r;

    public static boolean b(cw6 cw6Var) {
        boolean z;
        cw6Var.mark(3);
        try {
            if (cw6Var.read() == 73 && cw6Var.read() == 68) {
                if (cw6Var.read() == 51) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            cw6Var.reset();
        }
    }

    public static j5 c(iv5 iv5Var) {
        fv5 b = iv5Var.b();
        iv5Var.c(3, fv5.ISO_8859_1);
        return new j5(iv5Var.d(200, b), iv5Var.c((int) iv5Var.a.f(), b), false);
    }

    public static String e(iv5 iv5Var) {
        return iv5Var.c((int) iv5Var.a.f(), iv5Var.b());
    }

    public final void d(iv5 iv5Var) {
        int i;
        jv5 jv5Var = iv5Var.c;
        Level level = Level.FINEST;
        Logger logger = s;
        if (logger.isLoggable(level)) {
            logger.log(level, "Parsing frame: " + jv5Var.a);
        }
        String str = jv5Var.a;
        str.getClass();
        int i2 = 0;
        char c = 65535;
        switch (str.hashCode()) {
            case 66913:
                if (str.equals("COM")) {
                    c = 0;
                    break;
                }
                break;
            case 79210:
                if (str.equals("PIC")) {
                    c = 1;
                    break;
                }
                break;
            case 82815:
                if (str.equals("TAL")) {
                    c = 2;
                    break;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c = 3;
                    break;
                }
                break;
            case 82880:
                if (str.equals("TCO")) {
                    c = 4;
                    break;
                }
                break;
            case 82881:
                if (str.equals("TCP")) {
                    c = 5;
                    break;
                }
                break;
            case 82883:
                if (str.equals("TCR")) {
                    c = 6;
                    break;
                }
                break;
            case 83149:
                if (str.equals("TLE")) {
                    c = 7;
                    break;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c = '\b';
                    break;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c = '\t';
                    break;
                }
                break;
            case 83269:
                if (str.equals("TPA")) {
                    c = '\n';
                    break;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c = 11;
                    break;
                }
                break;
            case 83377:
                if (str.equals("TT1")) {
                    c = '\f';
                    break;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c = '\r';
                    break;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c = 14;
                    break;
                }
                break;
            case 84125:
                if (str.equals("ULT")) {
                    c = 15;
                    break;
                }
                break;
            case 2015625:
                if (str.equals("APIC")) {
                    c = 16;
                    break;
                }
                break;
            case 2074380:
                if (str.equals("COMM")) {
                    c = 17;
                    break;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c = 18;
                    break;
                }
                break;
            case 2569298:
                if (str.equals("TCMP")) {
                    c = 19;
                    break;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c = 20;
                    break;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    c = 21;
                    break;
                }
                break;
            case 2569360:
                if (str.equals("TCOP")) {
                    c = 22;
                    break;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c = 23;
                    break;
                }
                break;
            case 2575250:
                if (str.equals("TIT1")) {
                    c = 24;
                    break;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c = 25;
                    break;
                }
                break;
            case 2577697:
                if (str.equals("TLEN")) {
                    c = 26;
                    break;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c = 27;
                    break;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c = 28;
                    break;
                }
                break;
            case 2581856:
                if (str.equals("TPOS")) {
                    c = 29;
                    break;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c = 30;
                    break;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c = 31;
                    break;
                }
                break;
            case 2614438:
                if (str.equals("USLT")) {
                    c = ' ';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 17:
                j5 c2 = c(iv5Var);
                if (this.i != null && !"".equals(c2.a)) {
                    return;
                }
                this.i = c2.b;
                return;
            case 1:
            case 16:
                if (this.o == null || this.r != 3) {
                    fv5 b = iv5Var.b();
                    hk3 hk3Var = iv5Var.d;
                    if (iv5Var.b.a == 2) {
                        iv5Var.c(3, fv5.ISO_8859_1).toUpperCase().getClass();
                    } else {
                        iv5Var.d(20, fv5.ISO_8859_1);
                    }
                    byte R = hk3Var.R();
                    iv5Var.d(200, b);
                    int f = (int) iv5Var.a.f();
                    byte[] bArr = new byte[f];
                    int i3 = 0;
                    while (i3 < f) {
                        int read = ((f81) hk3Var.b).read(bArr, i3, f - i3);
                        if (read > 0) {
                            i3 += read;
                        } else {
                            throw new EOFException();
                        }
                    }
                    if (this.o == null || R == 3 || R == 0) {
                        try {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            options.inSampleSize = 1;
                            BitmapFactory.decodeByteArray(bArr, 0, f, options);
                            int i4 = options.outWidth;
                            if (i4 > 800 || options.outHeight > 800) {
                                for (int max = Math.max(i4, options.outHeight); max > 800; max /= 2) {
                                    options.inSampleSize <<= 1;
                                }
                            }
                            options.inJustDecodeBounds = false;
                            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, f, options);
                            this.o = decodeByteArray;
                            if (decodeByteArray != null) {
                                float max2 = Math.max(decodeByteArray.getWidth(), this.o.getHeight()) / 120.0f;
                                int i5 = (max2 > 0.0f ? 1 : (max2 == 0.0f ? 0 : -1));
                                Bitmap bitmap = this.o;
                                if (i5 > 0) {
                                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() / max2), (int) (this.o.getHeight() / max2), true);
                                    this.p = bitmap;
                                } else {
                                    this.p = bitmap;
                                }
                                if (bitmap == null) {
                                    this.p = this.o;
                                }
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        this.r = R;
                        return;
                    }
                    return;
                }
                return;
            case 2:
            case 18:
                this.f = e(iv5Var);
                return;
            case 3:
            case 20:
                this.m = e(iv5Var);
                return;
            case 4:
            case 21:
                String e = e(iv5Var);
                if (e.length() > 0) {
                    this.h = e;
                    try {
                        if (e.charAt(0) == '(') {
                            int indexOf = e.indexOf(41);
                            if (indexOf > 1 && (i2 = kl4.d(Integer.parseInt(e.substring(1, indexOf)))) == 0 && e.length() > (i = indexOf + 1)) {
                                this.h = e.substring(i);
                            }
                        } else {
                            i2 = kl4.d(Integer.parseInt(e));
                        }
                        if (i2 != 0) {
                            this.h = kl4.g(i2);
                            return;
                        }
                        return;
                    } catch (NumberFormatException unused) {
                        return;
                    }
                }
                return;
            case 5:
            case 19:
                "1".equals(e(iv5Var));
                return;
            case 6:
            case 22:
                this.l = e(iv5Var);
                return;
            case 7:
            case 26:
                String e2 = e(iv5Var);
                try {
                    this.b = Long.valueOf(e2).longValue();
                    return;
                } catch (NumberFormatException unused2) {
                    if (logger.isLoggable(level)) {
                        logger.log(level, "Could not parse track duration: ".concat(e2));
                        return;
                    }
                    return;
                }
            case '\b':
            case 27:
                this.d = e(iv5Var);
                return;
            case '\t':
            case 28:
                this.e = e(iv5Var);
                return;
            case '\n':
            case 29:
                String e3 = e(iv5Var);
                if (e3.length() > 0) {
                    int indexOf2 = e3.indexOf(47);
                    if (indexOf2 < 0) {
                        try {
                            this.k = Short.valueOf(e3).shortValue();
                            return;
                        } catch (NumberFormatException unused3) {
                            if (logger.isLoggable(level)) {
                                logger.log(level, "Could not parse disc number: ".concat(e3));
                                return;
                            }
                            return;
                        }
                    }
                    try {
                        this.k = Short.valueOf(e3.substring(0, indexOf2)).shortValue();
                    } catch (NumberFormatException unused4) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse disc number: ".concat(e3));
                        }
                    }
                    try {
                        Short.valueOf(e3.substring(indexOf2 + 1));
                        return;
                    } catch (NumberFormatException unused5) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse number of discs: ".concat(e3));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 11:
            case 30:
                String e4 = e(iv5Var);
                if (e4.length() > 0) {
                    int indexOf3 = e4.indexOf(47);
                    if (indexOf3 < 0) {
                        try {
                            this.j = Short.valueOf(e4).shortValue();
                            return;
                        } catch (NumberFormatException unused6) {
                            if (logger.isLoggable(level)) {
                                logger.log(level, "Could not parse track number: ".concat(e4));
                                return;
                            }
                            return;
                        }
                    }
                    try {
                        this.j = Short.valueOf(e4.substring(0, indexOf3)).shortValue();
                    } catch (NumberFormatException unused7) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse track number: ".concat(e4));
                        }
                    }
                    try {
                        Short.valueOf(e4.substring(indexOf3 + 1));
                        return;
                    } catch (NumberFormatException unused8) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse number of tracks: ".concat(e4));
                            return;
                        }
                        return;
                    }
                }
                return;
            case '\f':
            case 24:
                e(iv5Var);
                return;
            case '\r':
            case 25:
                this.c = e(iv5Var);
                return;
            case 14:
            case 31:
                String e5 = e(iv5Var);
                if (e5.length() > 0) {
                    try {
                        this.g = Short.valueOf(e5).shortValue();
                        return;
                    } catch (NumberFormatException unused9) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse year: ".concat(e5));
                            return;
                        }
                        return;
                    }
                }
                return;
            case 15:
            case ' ':
                if (this.n == null) {
                    this.n = c(iv5Var).b;
                    return;
                }
                return;
            case 23:
                String e6 = e(iv5Var);
                if (e6.length() >= 4) {
                    try {
                        this.g = Short.valueOf(e6.substring(0, 4)).shortValue();
                        return;
                    } catch (NumberFormatException unused10) {
                        if (logger.isLoggable(level)) {
                            logger.log(level, "Could not parse year from: ".concat(e6));
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                return;
        }
    }
}
