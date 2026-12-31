package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
public enum gl1 {
    Cp437(new int[]{2, 0}, (Charset) null, "IBM437"),
    ISO8859_1(new int[]{1, 3}, StandardCharsets.ISO_8859_1, "ISO-8859-1"),
    ISO8859_2(4, "ISO-8859-2"),
    ISO8859_3(5, "ISO-8859-3"),
    ISO8859_4(6, "ISO-8859-4"),
    ISO8859_5(7, "ISO-8859-5"),
    ISO8859_6(8, "ISO-8859-6"),
    ISO8859_7(9, "ISO-8859-7"),
    ISO8859_8(10, "ISO-8859-8"),
    ISO8859_9(11, "ISO-8859-9"),
    ISO8859_10(12, "ISO-8859-10"),
    ISO8859_11(13, "ISO-8859-11", "x-iso-8859-11"),
    ISO8859_13(15, "ISO-8859-13"),
    ISO8859_14(16, "ISO-8859-14"),
    ISO8859_15(17, "ISO-8859-15"),
    ISO8859_16(18, "ISO-8859-16"),
    SJIS(20, "Shift_JIS"),
    Cp1250(21, "windows-1250"),
    Cp1251(22, "windows-1251"),
    Cp1252(23, "windows-1252"),
    Cp1256(24, "windows-1256"),
    UnicodeBigUnmarked(25, StandardCharsets.UTF_16BE, "UTF-16BE", "UnicodeBig"),
    UTF8(26, StandardCharsets.UTF_8, "UTF-8"),
    ASCII(new int[]{27, 170}, StandardCharsets.US_ASCII, "US-ASCII"),
    Big5(new int[]{28}, (Charset) null, new String[0]),
    GB18030(29, "GB2312", "EUC_CN", "GBK"),
    EUC_KR(30, "EUC-KR");
    
    public static final HashMap d = new HashMap();
    public static final HashMap e = new HashMap();
    public final int[] a;
    public final Charset b;
    public final String[] c;

    static {
        gl1[] values;
        for (gl1 gl1Var : values()) {
            for (int i : gl1Var.a) {
                d.put(Integer.valueOf(i), gl1Var);
            }
            e.put(gl1Var.name(), gl1Var);
            for (String str : gl1Var.c) {
                e.put(str, gl1Var);
            }
        }
    }

    gl1(int i, String... strArr) {
        this(new int[]{i}, (Charset) null, strArr);
    }

    public static gl1 a(Charset charset) {
        gl1 gl1Var = (gl1) e.get(charset.name());
        if (gl1Var != null && gl1Var.b == null && !Charset.isSupported(gl1Var.name())) {
            return null;
        }
        return gl1Var;
    }

    gl1(int i, Charset charset, String... strArr) {
        this(new int[]{i}, charset, strArr);
    }

    gl1(int[] iArr, Charset charset, String... strArr) {
        this.a = iArr;
        this.b = charset;
        this.c = strArr;
    }
}
