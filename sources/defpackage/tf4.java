package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Map;
public final class tf4 extends y26 implements nu4 {
    public static final tf4 c = new tf4(1, (byte) 0);
    public static final tf4 d = new tf4(1, (byte) 1);
    public static final tf4 e = new tf4(1, (byte) 2);
    public final byte b;

    public tf4(int i, byte b) {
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
                return new asa(absolutePath);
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
                return x07.o(((fp8) entry.getKey()).a, " = ", valueOf, new StringBuilder("  "));
            default:
                ArrayList arrayList = ((nbd) obj).a;
                ArrayList arrayList2 = new ArrayList(mn2.c(arrayList, 10));
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    jbd jbdVar = (jbd) obj2;
                    int i4 = jbdVar.c;
                    if (i4 != 0) {
                        if (i4 != 1) {
                            i = 2;
                            if (i4 != 2) {
                                i = 3;
                                if (i4 != 3) {
                                    i = 4;
                                    if (i4 != 4) {
                                        h7d.g(jbdVar.c, "Unknown capability status: ");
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
                    arrayList2.add(new wjc(jbdVar.a, i, jbdVar.b));
                }
                return arrayList2;
        }
    }
}
