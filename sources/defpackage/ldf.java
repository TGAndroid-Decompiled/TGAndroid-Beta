package defpackage;
public abstract class ldf {
    public static x6f a;

    public static String a(wlf wlfVar) {
        StringBuilder sb = new StringBuilder(wlfVar.j());
        for (int i = 0; i < wlfVar.j(); i++) {
            byte h = wlfVar.h(i);
            if (h != 34) {
                if (h != 39) {
                    if (h != 92) {
                        switch (h) {
                            case 7:
                                sb.append("\\a");
                                continue;
                            case 8:
                                sb.append("\\b");
                                continue;
                            case 9:
                                sb.append("\\t");
                                continue;
                            case 10:
                                sb.append("\\n");
                                continue;
                            case 11:
                                sb.append("\\v");
                                continue;
                            case 12:
                                sb.append("\\f");
                                continue;
                            case 13:
                                sb.append("\\r");
                                continue;
                            default:
                                if (h >= 32 && h <= 126) {
                                    sb.append((char) h);
                                    continue;
                                } else {
                                    sb.append('\\');
                                    sb.append((char) (((h >>> 6) & 3) + 48));
                                    sb.append((char) (((h >>> 3) & 7) + 48));
                                    sb.append((char) ((h & 7) + 48));
                                    break;
                                }
                                break;
                        }
                    } else {
                        sb.append("\\\\");
                    }
                } else {
                    sb.append("\\'");
                }
            } else {
                sb.append("\\\"");
            }
        }
        return sb.toString();
    }

    public static synchronized zbf b(hbf hbfVar) {
        zbf zbfVar;
        synchronized (ldf.class) {
            x6f x6fVar = a;
            if (x6fVar == null) {
                x6fVar = new x6f((byte) 2);
                a = x6fVar;
            }
            zbfVar = (zbf) x6fVar.c(hbfVar);
        }
        return zbfVar;
    }

    public static synchronized zbf c() {
        zbf b;
        synchronized (ldf.class) {
            b = b(new Object());
        }
        return b;
    }
}
