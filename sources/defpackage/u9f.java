package defpackage;
public abstract class u9f {
    public static String a(die dieVar) {
        StringBuilder sb = new StringBuilder(dieVar.k());
        for (int i = 0; i < dieVar.k(); i++) {
            byte h = dieVar.h(i);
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
}
