package defpackage;
public abstract class vmf {
    public static String a(q71 q71Var) {
        StringBuilder sb = new StringBuilder(q71Var.size());
        for (int i = 0; i < q71Var.size(); i++) {
            byte f = q71Var.f(i);
            if (f != 34) {
                if (f != 39) {
                    if (f != 92) {
                        switch (f) {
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
                                if (f >= 32 && f <= 126) {
                                    sb.append((char) f);
                                    continue;
                                } else {
                                    sb.append('\\');
                                    sb.append((char) (((f >>> 6) & 3) + 48));
                                    sb.append((char) (((f >>> 3) & 7) + 48));
                                    sb.append((char) ((f & 7) + 48));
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
