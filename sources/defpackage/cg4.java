package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Map;
public final class cg4 extends h36 implements vu4 {
    public static final cg4 c = new cg4(1, (byte) 0);
    public static final cg4 d = new cg4(1, (byte) 1);
    public static final cg4 e = new cg4(1, (byte) 2);
    public final byte b;

    public cg4(int i, byte b) {
        super(i);
        this.b = b;
    }

    @Override
    public final Object invoke(Object obj) {
        String valueOf;
        byte[] bArr;
        int i;
        switch (this.b) {
            case 0:
                File file = (File) obj;
                file.getClass();
                String absolutePath = file.getCanonicalFile().getAbsolutePath();
                absolutePath.getClass();
                return new mta(absolutePath);
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object value = entry.getValue();
                if (value instanceof byte[]) {
                    StringBuilder sb = new StringBuilder();
                    sb.append((CharSequence) "[");
                    int i2 = 0;
                    for (byte b : (byte[]) value) {
                        i2++;
                        if (i2 > 1) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append((CharSequence) String.valueOf((int) b));
                    }
                    sb.append((CharSequence) "]");
                    valueOf = sb.toString();
                } else {
                    valueOf = String.valueOf(entry.getValue());
                }
                return wx6.p(((oq8) entry.getKey()).a, " = ", valueOf, new StringBuilder("  "));
            default:
                ArrayList arrayList = ((cdd) obj).a;
                ArrayList arrayList2 = new ArrayList(ln2.c(arrayList, 10));
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ycd ycdVar = (ycd) obj2;
                    int i4 = ycdVar.c;
                    if (i4 != 0) {
                        if (i4 != 1) {
                            i = 2;
                            if (i4 != 2) {
                                i = 3;
                                if (i4 != 3) {
                                    i = 4;
                                    if (i4 != 4) {
                                        b8d.g(ycdVar.c, "Unknown capability status: ");
                                        return null;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            i = 1;
                        }
                    } else {
                        i = 0;
                    }
                    arrayList2.add(new llc(ycdVar.a, i, ycdVar.b));
                }
                return arrayList2;
        }
    }
}
