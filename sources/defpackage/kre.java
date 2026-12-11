package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class kre extends fte {
    public final ezd a;
    public final int b;

    public kre(ezd ezdVar) {
        ezdVar.getClass();
        this.a = ezdVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            ezd ezdVar2 = this.a;
            if (i >= ezdVar2.s) {
                break;
            }
            int a = ((fte) ezdVar2.get(i)).a();
            if (i2 < a) {
                i2 = a;
            }
            i++;
        }
        int i3 = i2 + 1;
        this.b = i3;
        if (i3 <= 8) {
            return;
        }
        throw new IOException("Exceeded cutoff limit for max depth of cbor value");
    }

    @Override
    public final int a() {
        return this.b;
    }

    @Override
    public final int compareTo(Object obj) {
        ezd ezdVar = this.a;
        int i = ezdVar.s;
        fte fteVar = (fte) obj;
        int zza = fteVar.zza();
        int c = fte.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - fteVar.zza();
        }
        ezd ezdVar2 = ((kre) fteVar).a;
        int i2 = ezdVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((fte) ezdVar.get(i3)).compareTo((fte) ezdVar2.get(i3));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kre.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((kre) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(fte.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        ezd ezdVar = this.a;
        if (ezdVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = ezdVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((fte) ezdVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(zpd.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(zpd.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            k47.b(e);
            return null;
        }
    }
}
