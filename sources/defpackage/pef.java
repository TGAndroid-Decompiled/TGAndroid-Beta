package defpackage;
public abstract class pef {
    public static String a(w61 w61Var) {
        StringBuilder sb = new StringBuilder(w61Var.size());
        for (int i = 0; i < w61Var.size(); i++) {
            byte c = w61Var.c(i);
            if (c != 34) {
                if (c != 39) {
                    if (c != 92) {
                        switch (c) {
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
                                if (c >= 32 && c <= 126) {
                                    sb.append((char) c);
                                    continue;
                                } else {
                                    sb.append('\\');
                                    sb.append((char) (((c >>> 6) & 3) + 48));
                                    sb.append((char) (((c >>> 3) & 7) + 48));
                                    sb.append((char) ((c & 7) + 48));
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
