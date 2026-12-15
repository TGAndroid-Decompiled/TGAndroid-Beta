package defpackage;
public final class bed {
    public static final bed a;
    public static final bed b;
    public static final bed c;
    public static final bed d;
    public static final bed e;
    public static final bed f;
    public static final bed h;
    public static final bed n;
    public static final bed r;
    public static final bed[] s;

    static {
        ?? r0 = new Enum("INT", 0);
        a = r0;
        ?? r1 = new Enum("LONG", 1);
        b = r1;
        ?? r3 = new Enum("FLOAT", 2);
        c = r3;
        ?? r5 = new Enum("DOUBLE", 3);
        d = r5;
        ?? r7 = new Enum("BOOLEAN", 4);
        e = r7;
        ?? r9 = new Enum("STRING", 5);
        f = r9;
        z61 z61Var = z61.c;
        ?? r11 = new Enum("BYTE_STRING", 6);
        h = r11;
        ?? r13 = new Enum("ENUM", 7);
        n = r13;
        ?? r15 = new Enum("MESSAGE", 8);
        r = r15;
        s = new bed[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
    }

    public static bed valueOf(String str) {
        return (bed) Enum.valueOf(bed.class, str);
    }

    public static bed[] values() {
        return (bed[]) s.clone();
    }
}
